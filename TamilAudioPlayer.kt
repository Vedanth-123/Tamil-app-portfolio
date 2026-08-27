package com.example.audio

import android.content.Context
import android.content.SharedPreferences
import android.media.AudioManager
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.example.data.model.PoemItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale

enum class AudioSourceType {
    HUMAN_RECORDED,  // Real verified human voice recording
    VERIFIED_FILE,   // Provided verified audio file
    APPROVED_TTS,    // Natural Classical Tamil Speech Engine (ta-IN)
    UNAVAILABLE      // Audio not currently available
}

data class TamilVoiceOption(
    val id: String,
    val name: String,
    val locale: Locale,
    val displayNameTa: String,
    val displayNameEn: String,
    val genderHint: String? = null, // "male", "female", or null
    val voice: Voice? = null
)

data class PlaybackState(
    val currentPoem: PoemItem? = null,
    val isPlaying: Boolean = false,
    val currentPositionSeconds: Int = 0,
    val totalDurationSeconds: Int = 45,
    val playbackSpeed: Float = 1.0f,
    val volume: Float = 1.0f, // 0.0f to 1.0f
    val isMuted: Boolean = false,
    val isLooping: Boolean = false,
    val isTtsReady: Boolean = false,
    val hasError: Boolean = false,
    val errorMessageEn: String? = null,
    val errorMessageTa: String? = null,
    val playlist: List<PoemItem> = emptyList(),
    val currentIndexInPlaylist: Int = -1,
    val availableTamilVoices: List<TamilVoiceOption> = emptyList(),
    val selectedVoiceId: String = "",
    val selectedVoiceDisplayNameTa: String = "",
    val selectedVoiceDisplayNameEn: String = "",
    val isTamilVoiceAvailableOnDevice: Boolean = true,
    val audioSourceType: AudioSourceType = AudioSourceType.APPROVED_TTS
) {
    val hasNext: Boolean
        get() = playlist.isNotEmpty() && currentIndexInPlaylist in 0 until (playlist.size - 1)

    val hasPrevious: Boolean
        get() = playlist.isNotEmpty() && currentIndexInPlaylist > 0

    val currentLineIndex: Int
        get() {
            val poem = currentPoem ?: return -1
            val linesCount = poem.poemLinesTa.size
            if (linesCount <= 0 || totalDurationSeconds <= 0) return -1
            val fraction = (currentPositionSeconds.toFloat() / totalDurationSeconds.toFloat()).coerceIn(0f, 1f)
            return (fraction * linesCount).toInt().coerceIn(0, linesCount - 1)
        }
}

class TamilAudioPlayer(
    private val context: Context,
    private val onPoemCompleted: (String) -> Unit = {},
    private val onPositionUpdated: (PoemItem, Int, Int) -> Unit = { _, _, _ -> }
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("tamizhosai_prefs", Context.MODE_PRIVATE)
    private var tts: TextToSpeech? = null
    private val scope = CoroutineScope(Dispatchers.Main)
    private var timerJob: Job? = null
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    private val _playbackState = MutableStateFlow(
        PlaybackState(
            playbackSpeed = prefs.getFloat("audio_speed", 1.0f),
            volume = prefs.getFloat("audio_volume", 1.0f),
            selectedVoiceId = prefs.getString("audio_voice_id", "") ?: ""
        )
    )
    val playbackState: StateFlow<PlaybackState> = _playbackState.asStateFlow()

    init {
        initTts()
    }

    private fun initTts() {
        try {
            tts = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val tamilLocale = Locale("ta", "IN")
                    val result = tts?.setLanguage(tamilLocale)
                    val isTaSupported = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED

                    if (!isTaSupported) {
                        val generalTa = tts?.setLanguage(Locale("ta"))
                        if (generalTa == TextToSpeech.LANG_MISSING_DATA || generalTa == TextToSpeech.LANG_NOT_SUPPORTED) {
                            _playbackState.value = _playbackState.value.copy(
                                isTtsReady = true,
                                isTamilVoiceAvailableOnDevice = false,
                                hasError = false
                            )
                        }
                    }

                    // Query real device voices
                    discoverDeviceVoices()

                    // Apply stored speed & volume
                    tts?.setSpeechRate(_playbackState.value.playbackSpeed)

                    _playbackState.value = _playbackState.value.copy(
                        isTtsReady = true,
                        hasError = false,
                        errorMessageEn = null,
                        errorMessageTa = null
                    )

                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _playbackState.value = _playbackState.value.copy(isPlaying = true)
                        }

                        override fun onDone(utteranceId: String?) {
                            scope.launch {
                                val poem = _playbackState.value.currentPoem
                                if (poem != null) {
                                    onPoemCompleted(poem.id)
                                    onPositionUpdated(poem, _playbackState.value.totalDurationSeconds, _playbackState.value.totalDurationSeconds)
                                    if (_playbackState.value.isLooping) {
                                        playPoem(poem, _playbackState.value.playlist, 0)
                                    } else if (_playbackState.value.hasNext) {
                                        playNext()
                                    } else {
                                        pause()
                                        _playbackState.value = _playbackState.value.copy(
                                            currentPositionSeconds = _playbackState.value.totalDurationSeconds
                                        )
                                    }
                                }
                            }
                        }

                        override fun onError(utteranceId: String?) {
                            scope.launch {
                                _playbackState.value = _playbackState.value.copy(
                                    isPlaying = false,
                                    hasError = true,
                                    errorMessageEn = "Unable to play audio. Please try again.",
                                    errorMessageTa = "ஒலியை இயக்க முடியவில்லை. மீண்டும் முயற்சிக்கவும்."
                                )
                            }
                        }
                    })
                } else {
                    _playbackState.value = _playbackState.value.copy(
                        isTtsReady = false,
                        isTamilVoiceAvailableOnDevice = false,
                        hasError = true,
                        errorMessageEn = "Tamil voice is not available.",
                        errorMessageTa = "தமிழ் குரல் கிடைக்கவில்லை."
                    )
                }
            }
        } catch (e: Exception) {
            _playbackState.value = _playbackState.value.copy(
                hasError = true,
                errorMessageEn = "Unable to play audio. Please try again.",
                errorMessageTa = "ஒலியை இயக்க முடியவில்லை. மீண்டும் முயற்சிக்கவும்."
            )
        }
    }

    private fun discoverDeviceVoices() {
        try {
            val allVoices = tts?.voices
            val rawTamilVoices = allVoices?.filter { voice ->
                val lang = voice.locale.language.lowercase(Locale.ROOT)
                val tag = voice.locale.toLanguageTag().lowercase(Locale.ROOT)
                val name = voice.name.lowercase(Locale.ROOT)
                lang == "ta" || tag.startsWith("ta") || name.contains("ta-") || name.contains("tamil")
            } ?: emptyList()

            val voiceOptions = if (rawTamilVoices.isNotEmpty()) {
                rawTamilVoices.mapIndexed { index, voice ->
                    val name = voice.name.lowercase(Locale.ROOT)
                    val isMale = name.contains("male") || name.contains("-man") || name.contains("#male")
                    val isFemale = name.contains("female") || name.contains("-woman") || name.contains("#female")
                    val gender = if (isMale) "male" else if (isFemale) "female" else null
                    val num = index + 1

                    val displayTa = when (gender) {
                        "male" -> "தமிழ் ஆண் குரல் $num"
                        "female" -> "தமிழ் பெண் குரல் $num"
                        else -> "தமிழ் குரல் $num (${voice.locale.displayCountry.ifEmpty { "இந்தியா" }})"
                    }
                    val displayEn = when (gender) {
                        "male" -> "Tamil Male Voice $num"
                        "female" -> "Tamil Female Voice $num"
                        else -> "Tamil Voice $num (${voice.locale.displayCountry.ifEmpty { "India" }})"
                    }

                    TamilVoiceOption(
                        id = voice.name,
                        name = voice.name,
                        locale = voice.locale,
                        displayNameTa = displayTa,
                        displayNameEn = displayEn,
                        genderHint = gender,
                        voice = voice
                    )
                }
            } else {
                // If specific Voice objects aren't enumerated by engine, but locale is available
                val defaultOpt = TamilVoiceOption(
                    id = "default_ta_in",
                    name = "Default Tamil Voice",
                    locale = Locale("ta", "IN"),
                    displayNameTa = "இயல்புநிலை தமிழ் குரல் (ta-IN)",
                    displayNameEn = "Default Tamil Voice (ta-IN)",
                    genderHint = null,
                    voice = null
                )
                listOf(defaultOpt)
            }

            val savedVoiceId = prefs.getString("audio_voice_id", "") ?: ""
            val activeOption = voiceOptions.find { it.id == savedVoiceId } ?: voiceOptions.firstOrNull()

            if (activeOption?.voice != null) {
                try {
                    tts?.voice = activeOption.voice
                } catch (_: Exception) {}
            }

            _playbackState.value = _playbackState.value.copy(
                availableTamilVoices = voiceOptions,
                selectedVoiceId = activeOption?.id ?: "",
                selectedVoiceDisplayNameTa = activeOption?.displayNameTa ?: "இயல்புநிலை தமிழ் குரல்",
                selectedVoiceDisplayNameEn = activeOption?.displayNameEn ?: "Default Tamil Voice",
                isTamilVoiceAvailableOnDevice = voiceOptions.isNotEmpty()
            )
        } catch (_: Exception) {
            // Keep safe fallback
            _playbackState.value = _playbackState.value.copy(
                isTamilVoiceAvailableOnDevice = true
            )
        }
    }

    fun selectVoice(voiceId: String) {
        val option = _playbackState.value.availableTamilVoices.find { it.id == voiceId } ?: return
        if (option.voice != null) {
            try {
                tts?.voice = option.voice
            } catch (_: Exception) {}
        }
        prefs.edit().putString("audio_voice_id", voiceId).apply()
        _playbackState.value = _playbackState.value.copy(
            selectedVoiceId = option.id,
            selectedVoiceDisplayNameTa = option.displayNameTa,
            selectedVoiceDisplayNameEn = option.displayNameEn
        )

        // If currently playing, resume with selected voice
        if (_playbackState.value.isPlaying && _playbackState.value.currentPoem != null) {
            resume()
        }
    }

    fun playPoem(
        poem: PoemItem,
        playlist: List<PoemItem> = emptyList(),
        startPositionSeconds: Int = 0
    ) {
        if (!poem.audioAvailable) {
            _playbackState.value = _playbackState.value.copy(
                hasError = true,
                audioSourceType = AudioSourceType.UNAVAILABLE,
                errorMessageEn = "Audio is unavailable for this literature.",
                errorMessageTa = "இந்த இலக்கியத்திற்கு ஒலி கிடைக்கவில்லை."
            )
            return
        }

        if (!_playbackState.value.isTamilVoiceAvailableOnDevice) {
            _playbackState.value = _playbackState.value.copy(
                hasError = true,
                audioSourceType = AudioSourceType.UNAVAILABLE,
                errorMessageEn = "No suitable Tamil voice is available on this device.",
                errorMessageTa = "இந்த சாதனத்தில் தமிழ் குரல் கிடைக்கவில்லை."
            )
            return
        }

        val fullList = if (playlist.isNotEmpty()) playlist else listOf(poem)
        val currentIndex = fullList.indexOfFirst { it.id == poem.id }.let { if (it >= 0) it else 0 }

        val duration = if (poem.audioDurationSeconds > 0) poem.audioDurationSeconds else 45
        val startPos = startPositionSeconds.coerceIn(0, duration)

        val sourceType = if (poem.audioSource.contains("மனித", ignoreCase = true) || poem.audioSource.contains("Human", ignoreCase = true)) {
            AudioSourceType.HUMAN_RECORDED
        } else {
            AudioSourceType.APPROVED_TTS
        }

        _playbackState.value = _playbackState.value.copy(
            currentPoem = poem,
            isPlaying = true,
            totalDurationSeconds = duration,
            currentPositionSeconds = startPos,
            playlist = fullList,
            currentIndexInPlaylist = currentIndex,
            audioSourceType = sourceType,
            hasError = false,
            errorMessageEn = null,
            errorMessageTa = null
        )

        // Formulate natural classical Tamil recitation with natural meter pauses
        val recitationText = buildString {
            append(poem.workTitleTa).append(". ")
            append(poem.titleTa).append(".\n\n")
            // Exact preservation of literary lines with comfortable pauses
            poem.poemLinesTa.forEach { line ->
                val trimmed = line.trim()
                if (trimmed.isNotEmpty()) {
                    append(trimmed).append(".\n")
                }
            }
            if (poem.simpleMeaningTa.isNotBlank()) {
                append("\nபொருள்: ").append(poem.simpleMeaningTa)
            }
        }

        try {
            tts?.setSpeechRate(_playbackState.value.playbackSpeed)
            val params = Bundle().apply {
                putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "tamizhosai_recitation_${poem.id}")
                putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, if (_playbackState.value.isMuted) 0f else _playbackState.value.volume)
            }
            tts?.speak(recitationText, TextToSpeech.QUEUE_FLUSH, params, "tamizhosai_recitation_${poem.id}")
        } catch (e: Exception) {
            _playbackState.value = _playbackState.value.copy(
                isPlaying = false,
                hasError = true,
                errorMessageEn = "Unable to play audio. Please try again.",
                errorMessageTa = "ஒலியை இயக்க முடியவில்லை. மீண்டும் முயற்சிக்கவும்."
            )
        }

        startPositionTimer(duration)
    }

    fun togglePlayPause(poem: PoemItem, playlist: List<PoemItem> = emptyList()) {
        val current = _playbackState.value
        if (current.currentPoem?.id == poem.id) {
            if (current.isPlaying) {
                pause()
            } else {
                resume()
            }
        } else {
            playPoem(poem, playlist)
        }
    }

    fun resume() {
        val current = _playbackState.value
        if (current.currentPoem != null) {
            playPoem(current.currentPoem, current.playlist, current.currentPositionSeconds)
        }
    }

    fun pause() {
        try {
            tts?.stop()
        } catch (_: Exception) {}
        timerJob?.cancel()
        _playbackState.value = _playbackState.value.copy(isPlaying = false)
        val poem = _playbackState.value.currentPoem
        if (poem != null) {
            onPositionUpdated(poem, _playbackState.value.currentPositionSeconds, _playbackState.value.totalDurationSeconds)
        }
    }

    fun replay() {
        val current = _playbackState.value
        if (current.currentPoem != null) {
            playPoem(current.currentPoem, current.playlist, 0)
        }
    }

    fun playNext() {
        val current = _playbackState.value
        if (current.hasNext) {
            val nextPoem = current.playlist[current.currentIndexInPlaylist + 1]
            playPoem(nextPoem, current.playlist, 0)
        }
    }

    fun playPrevious() {
        val current = _playbackState.value
        if (current.hasPrevious) {
            val prevPoem = current.playlist[current.currentIndexInPlaylist - 1]
            playPoem(prevPoem, current.playlist, 0)
        } else {
            replay()
        }
    }

    fun seekTo(seconds: Int) {
        val current = _playbackState.value
        val clamped = seconds.coerceIn(0, current.totalDurationSeconds)
        _playbackState.value = current.copy(currentPositionSeconds = clamped)
        val poem = current.currentPoem
        if (poem != null) {
            onPositionUpdated(poem, clamped, current.totalDurationSeconds)
        }
    }

    fun seekBy(deltaSeconds: Int) {
        val current = _playbackState.value
        seekTo(current.currentPositionSeconds + deltaSeconds)
    }

    fun setSpeed(speed: Float) {
        val validSpeed = when (speed) {
            0.75f, 1.0f, 1.25f, 1.5f, 2.0f -> speed
            else -> 1.0f
        }
        prefs.edit().putFloat("audio_speed", validSpeed).apply()
        _playbackState.value = _playbackState.value.copy(playbackSpeed = validSpeed)
        try {
            tts?.setSpeechRate(validSpeed)
        } catch (_: Exception) {}
    }

    fun cycleSpeed(): Float {
        val currentSpeed = _playbackState.value.playbackSpeed
        val nextSpeed = when (currentSpeed) {
            0.75f -> 1.0f
            1.0f -> 1.25f
            1.25f -> 1.5f
            1.5f -> 2.0f
            2.0f -> 0.75f
            else -> 1.0f
        }
        setSpeed(nextSpeed)
        return nextSpeed
    }

    fun setVolume(vol: Float) {
        val clamped = vol.coerceIn(0.0f, 1.0f)
        prefs.edit().putFloat("audio_volume", clamped).apply()
        _playbackState.value = _playbackState.value.copy(volume = clamped, isMuted = clamped == 0.0f)
    }

    fun toggleMute() {
        val current = _playbackState.value
        val willBeMuted = !current.isMuted
        _playbackState.value = current.copy(isMuted = willBeMuted)
    }

    fun toggleLoop() {
        val current = _playbackState.value
        _playbackState.value = current.copy(isLooping = !current.isLooping)
    }

    fun dismissPlayer() {
        pause()
        _playbackState.value = PlaybackState(
            availableTamilVoices = _playbackState.value.availableTamilVoices,
            selectedVoiceId = _playbackState.value.selectedVoiceId,
            selectedVoiceDisplayNameTa = _playbackState.value.selectedVoiceDisplayNameTa,
            selectedVoiceDisplayNameEn = _playbackState.value.selectedVoiceDisplayNameEn,
            playbackSpeed = _playbackState.value.playbackSpeed,
            volume = _playbackState.value.volume,
            isTamilVoiceAvailableOnDevice = _playbackState.value.isTamilVoiceAvailableOnDevice,
            isTtsReady = _playbackState.value.isTtsReady
        )
    }

    fun clearError() {
        _playbackState.value = _playbackState.value.copy(
            hasError = false,
            errorMessageEn = null,
            errorMessageTa = null
        )
    }

    private fun startPositionTimer(totalDuration: Int) {
        timerJob?.cancel()
        timerJob = scope.launch {
            while (isActive && _playbackState.value.isPlaying) {
                delay(1000)
                val currentSec = _playbackState.value.currentPositionSeconds
                if (currentSec < totalDuration) {
                    val newSec = currentSec + 1
                    _playbackState.value = _playbackState.value.copy(currentPositionSeconds = newSec)
                    val poem = _playbackState.value.currentPoem
                    if (poem != null) {
                        onPositionUpdated(poem, newSec, totalDuration)
                    }
                } else {
                    break
                }
            }
        }
    }

    fun release() {
        timerJob?.cancel()
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {}
    }
}
