package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeMute
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.audio.AudioSourceType
import com.example.audio.PlaybackState
import com.example.audio.TamilVoiceOption
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.PoemItem
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSand
import com.example.ui.theme.PolishSlate100
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishUmber

// ========================================================
// 1. WAVEFORM VISUALIZER COMPONENT
// ========================================================
@Composable
fun WaveformVisualizer(
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    barCount: Int = 10,
    color: Color = PolishCrimson
) {
    val infiniteTransition = rememberInfiniteTransition(label = "waveform")
    val animProgress by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wave_anim"
    )

    Canvas(
        modifier = modifier
            .height(24.dp)
            .width((barCount * 6).dp)
    ) {
        val width = size.width
        val height = size.height
        val barWidth = 3.dp.toPx()
        val spacing = if (barCount > 1) (width - (barCount * barWidth)) / (barCount - 1) else 0f

        for (i in 0 until barCount) {
            val factor = if (isPlaying) {
                val offset = (i % 4) * 0.22f
                ((animProgress + offset) % 1f).coerceIn(0.18f, 1f)
            } else {
                0.2f
            }
            val barHeight = height * factor
            val x = i * (barWidth + spacing)
            val y = (height - barHeight) / 2

            drawRoundRect(
                color = color,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(4f, 4f)
            )
        }
    }
}

// ========================================================
// 2. REUSABLE AUDIO PLAYER COMPONENT (FULL VIEW)
// ========================================================
@Composable
fun AudioPlayerComponent(
    poem: PoemItem,
    playbackState: PlaybackState,
    onTogglePlayPause: (PoemItem) -> Unit,
    onSeekAudio: (Int) -> Unit,
    onSetSpeed: (Float) -> Unit,
    onToggleLoop: () -> Unit,
    onReplay: () -> Unit,
    onPlayNext: () -> Unit,
    onPlayPrevious: () -> Unit,
    onSetVolume: (Float) -> Unit,
    onToggleMute: () -> Unit,
    onSelectVoice: ((String) -> Unit)? = null,
    savedPositionSeconds: Int = 0,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA
    val isCurrentPoem = playbackState.currentPoem?.id == poem.id
    val isPlaying = isCurrentPoem && playbackState.isPlaying

    val currentPos = if (isCurrentPoem) playbackState.currentPositionSeconds else savedPositionSeconds
    val totalDuration = if (isCurrentPoem) playbackState.totalDurationSeconds else (if (poem.audioDurationSeconds > 0) poem.audioDurationSeconds else 45)

    var showVolumeControl by remember { mutableStateOf(false) }
    var showVoiceSettingsDialog by remember { mutableStateOf(false) }

    if (!poem.audioAvailable) {
        // Locked / Coming Soon Card
        AudioComingSoonCard(poem = poem, language = language, modifier = modifier)
        return
    }

    if (showVoiceSettingsDialog) {
        VoiceSettingsDialog(
            playbackState = playbackState,
            language = language,
            onDismiss = { showVoiceSettingsDialog = false },
            onSelectVoice = { voiceId ->
                onSelectVoice?.invoke(voiceId)
                showVoiceSettingsDialog = false
            },
            onSetSpeed = onSetSpeed,
            onSetVolume = onSetVolume
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("reusable_audio_player"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, PolishOutline),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Top Status Header: 🎧 Listening ("கேட்டுக்கொண்டிருக்கிறது" / "Now Listening")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(PolishCrimsonContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Headphones,
                            contentDescription = AppStrings.tr(language, "now_listening"),
                            tint = PolishCrimson,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isPlaying) AppStrings.tr(language, "now_listening") else AppStrings.tr(language, "audio_player_title"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isPlaying) PolishCrimson else PolishSlate900
                            )
                            if (isPlaying) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = PolishCrimson.copy(alpha = 0.1f)
                                ) {
                                    Text(
                                        text = "LIVE",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishCrimson,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }

                        // Literary work & source info
                        Text(
                            text = "${if (isTa) poem.workTitleTa else poem.workTitleEn} • ${poem.titleTa}",
                            style = MaterialTheme.typography.labelSmall,
                            color = PolishSlate500,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    WaveformVisualizer(
                        isPlaying = isPlaying,
                        color = PolishCrimson,
                        barCount = 7
                    )

                    // Audio & Voice Settings Button
                    IconButton(
                        onClick = { showVoiceSettingsDialog = true },
                        modifier = Modifier.size(34.dp).testTag("audio_voice_settings_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = AppStrings.tr(language, "voice_settings"),
                            tint = PolishSlate700,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Source & Voice indicator pill
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = PolishCreamCard,
                border = BorderStroke(1.dp, PolishCreamBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = when (playbackState.audioSourceType) {
                                AudioSourceType.HUMAN_RECORDED -> Icons.Default.Mic
                                AudioSourceType.VERIFIED_FILE -> Icons.Default.GraphicEq
                                else -> Icons.Default.RecordVoiceOver
                            },
                            contentDescription = null,
                            tint = PolishCrimson,
                            modifier = Modifier.size(14.dp)
                        )
                        val sourceText = when (playbackState.audioSourceType) {
                            AudioSourceType.HUMAN_RECORDED -> AppStrings.tr(language, "source_human_recorded")
                            AudioSourceType.VERIFIED_FILE -> AppStrings.tr(language, "source_verified_file")
                            AudioSourceType.APPROVED_TTS -> AppStrings.tr(language, "source_approved_tts")
                            AudioSourceType.UNAVAILABLE -> AppStrings.tr(language, "source_unavailable")
                        }
                        Text(
                            text = sourceText,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishMaroon
                        )
                    }

                    // Voice / Speed Badge
                    val voiceLabel = if (isTa) playbackState.selectedVoiceDisplayNameTa.ifEmpty { "தமிழ் குரல்" }
                    else playbackState.selectedVoiceDisplayNameEn.ifEmpty { "Tamil Voice" }
                    Text(
                        text = "$voiceLabel • ${playbackState.playbackSpeed}x",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = PolishSlate500
                    )
                }
            }

            // Saved progress banner (if resuming)
            if (!isCurrentPoem && savedPositionSeconds > 2 && savedPositionSeconds < totalDuration - 2) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = PolishCreamCard,
                    border = BorderStroke(1.dp, PolishCreamBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${AppStrings.tr(language, "continue_from")} ${formatTime(savedPositionSeconds)}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishUmber
                        )
                        Text(
                            text = "${((savedPositionSeconds.toFloat() / totalDuration.toFloat()) * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishCrimson
                        )
                    }
                }
            }

            // Error notice banner
            if (isCurrentPoem && playbackState.hasError) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFFFEBEE),
                    border = BorderStroke(1.dp, Color(0xFFFFCDD2)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isTa) (playbackState.errorMessageTa ?: AppStrings.tr(language, "unable_to_play_audio"))
                        else (playbackState.errorMessageEn ?: AppStrings.tr(language, "unable_to_play_audio")),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFC62828),
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Progress Slider
            Slider(
                value = currentPos.toFloat(),
                onValueChange = { onSeekAudio(it.toInt()) },
                valueRange = 0f..totalDuration.toFloat().coerceAtLeast(1f),
                colors = SliderDefaults.colors(
                    thumbColor = PolishCrimson,
                    activeTrackColor = PolishCrimson,
                    inactiveTrackColor = PolishOutline
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("audio_seek_slider")
            )

            // Current Time & Total Duration display
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = formatTime(currentPos),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate700
                )
                Text(
                    text = formatTime(totalDuration),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = PolishSlate400
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Primary Controls Row (Prev, Rewind, Play/Pause, Forward, Next)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Replay Button
                IconButton(
                    onClick = onReplay,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Replay,
                        contentDescription = AppStrings.tr(language, "replay"),
                        tint = PolishSlate700,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Previous track or Rewind 10s
                IconButton(
                    onClick = {
                        if (playbackState.hasPrevious) onPlayPrevious()
                        else onSeekAudio((currentPos - 10).coerceAtLeast(0))
                    },
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = if (playbackState.hasPrevious) Icons.Default.SkipPrevious else Icons.Default.Replay10,
                        contentDescription = if (playbackState.hasPrevious) AppStrings.tr(language, "prev_track") else "Rewind 10s",
                        tint = PolishSlate700,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Main Play / Pause Button
                FilledIconButton(
                    onClick = { onTogglePlayPause(poem) },
                    modifier = Modifier
                        .size(58.dp)
                        .testTag("audio_player_play_pause_button"),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = PolishCrimson
                    )
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (isPlaying) AppStrings.tr(language, "pause") else AppStrings.tr(language, "play"),
                        modifier = Modifier.size(32.dp),
                        tint = Color.White
                    )
                }

                // Next track or Forward 10s
                IconButton(
                    onClick = {
                        if (playbackState.hasNext) onPlayNext()
                        else onSeekAudio((currentPos + 10).coerceAtMost(totalDuration))
                    },
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = if (playbackState.hasNext) Icons.Default.SkipNext else Icons.Default.Forward10,
                        contentDescription = if (playbackState.hasNext) AppStrings.tr(language, "next_track") else "Forward 10s",
                        tint = PolishSlate700,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Loop Toggle Button
                IconButton(
                    onClick = onToggleLoop,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Repeat,
                        contentDescription = AppStrings.tr(language, "loop_track"),
                        tint = if (playbackState.isLooping) PolishCrimson else PolishSlate400,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Secondary Controls: Playback Speeds Row & Volume Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Playback Speed Chips (0.75x, 1x, 1.25x, 1.5x, 2x)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
                    speeds.forEach { spd ->
                        val isSelected = playbackState.playbackSpeed == spd
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) PolishCrimson else PolishSlate100,
                            modifier = Modifier
                                .clickable { onSetSpeed(spd) }
                                .testTag("speed_chip_${spd}x")
                        ) {
                            Text(
                                text = "${spd}x",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else PolishSlate700,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Volume icon toggle
                IconButton(
                    onClick = { showVolumeControl = !showVolumeControl },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = if (playbackState.isMuted) Icons.Default.VolumeMute else Icons.Default.VolumeUp,
                        contentDescription = AppStrings.tr(language, "volume"),
                        tint = if (playbackState.isMuted) PolishSlate400 else PolishCrimson,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Expandable Volume Slider
            AnimatedVisibility(visible = showVolumeControl) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = onToggleMute,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (playbackState.isMuted) Icons.Default.VolumeMute else Icons.Default.VolumeUp,
                                contentDescription = if (playbackState.isMuted) AppStrings.tr(language, "unmute") else AppStrings.tr(language, "mute"),
                                tint = PolishSlate700,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Slider(
                            value = if (playbackState.isMuted) 0f else playbackState.volume,
                            onValueChange = { onSetVolume(it) },
                            valueRange = 0f..1f,
                            colors = SliderDefaults.colors(
                                thumbColor = PolishCrimson,
                                activeTrackColor = PolishCrimson,
                                inactiveTrackColor = PolishOutline
                            ),
                            modifier = Modifier.weight(1f).testTag("audio_volume_slider")
                        )

                        Text(
                            text = "${((if (playbackState.isMuted) 0f else playbackState.volume) * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = PolishSlate500,
                            modifier = Modifier.width(36.dp)
                        )
                    }
                }
            }
        }
    }
}

// ========================================================
// 3. VOICE & AUDIO SETTINGS DIALOG
// ========================================================
@Composable
fun VoiceSettingsDialog(
    playbackState: PlaybackState,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSelectVoice: (String) -> Unit,
    onSetSpeed: (Float) -> Unit,
    onSetVolume: (Float) -> Unit
) {
    val isTa = language == AppLanguage.TA

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            border = BorderStroke(1.dp, PolishCreamBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(PolishCrimsonContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = null,
                                tint = PolishCrimson,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = AppStrings.tr(language, "voice_settings"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                    }

                    IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = PolishSlate500)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Section 1: Voice Selection
                Text(
                    text = AppStrings.tr(language, "voice_selection"),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (!playbackState.isTamilVoiceAvailableOnDevice) {
                    // No Tamil voice warning
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFFF3E0),
                        border = BorderStroke(1.dp, Color(0xFFFFE0B2)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = AppStrings.tr(language, "no_tamil_voice_device"),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFE65100),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else if (playbackState.availableTamilVoices.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = PolishSlate100,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = AppStrings.tr(language, "default_tamil_voice"),
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishSlate700,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        playbackState.availableTamilVoices.forEach { voiceOpt ->
                            val isSelected = voiceOpt.id == playbackState.selectedVoiceId || (playbackState.selectedVoiceId.isEmpty() && voiceOpt == playbackState.availableTamilVoices.firstOrNull())
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) PolishCrimsonContainer else PolishCreamCard,
                                border = BorderStroke(1.dp, if (isSelected) PolishCrimson else PolishCreamBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectVoice(voiceOpt.id) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            imageVector = when (voiceOpt.genderHint) {
                                                "male" -> Icons.Default.Person
                                                "female" -> Icons.Default.Person
                                                else -> Icons.Default.RecordVoiceOver
                                            },
                                            contentDescription = null,
                                            tint = if (isSelected) PolishCrimson else PolishSlate500,
                                            modifier = Modifier.size(18.dp)
                                        )

                                        Column {
                                            Text(
                                                text = if (isTa) voiceOpt.displayNameTa else voiceOpt.displayNameEn,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                color = if (isSelected) PolishCrimson else PolishSlate900
                                            )
                                            if (voiceOpt.genderHint != null) {
                                                Text(
                                                    text = if (voiceOpt.genderHint == "male") AppStrings.tr(language, "voice_male") else AppStrings.tr(language, "voice_female"),
                                                    fontSize = 10.sp,
                                                    color = PolishSlate500
                                                )
                                            }
                                        }
                                    }

                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { onSelectVoice(voiceOpt.id) },
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = PolishCrimson,
                                            unselectedColor = PolishSlate400
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Section 2: Speed Settings
                Text(
                    text = AppStrings.tr(language, "speed"),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
                    speeds.forEach { spd ->
                        val isSelected = playbackState.playbackSpeed == spd
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) PolishCrimson else PolishSlate100,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 2.dp)
                                .clickable { onSetSpeed(spd) }
                        ) {
                            Box(
                                modifier = Modifier.padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${spd}x",
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color.White else PolishSlate700
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Section 3: Volume
                Text(
                    text = AppStrings.tr(language, "volume"),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (playbackState.isMuted) Icons.Default.VolumeMute else Icons.Default.VolumeUp,
                        contentDescription = null,
                        tint = PolishCrimson,
                        modifier = Modifier.size(20.dp)
                    )

                    Slider(
                        value = if (playbackState.isMuted) 0f else playbackState.volume,
                        onValueChange = { onSetVolume(it) },
                        valueRange = 0f..1f,
                        colors = SliderDefaults.colors(
                            thumbColor = PolishCrimson,
                            activeTrackColor = PolishCrimson,
                            inactiveTrackColor = PolishOutline
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = "${((if (playbackState.isMuted) 0f else playbackState.volume) * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = PolishSlate700
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, PolishCrimson)
                ) {
                    Text(
                        text = AppStrings.tr(language, "confirm_btn"),
                        color = PolishCrimson,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ========================================================
// 4. AUDIO COMING SOON / LOCKED CARD
// ========================================================
@Composable
fun AudioComingSoonCard(
    poem: PoemItem,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("audio_coming_soon_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PolishSlate100),
        border = BorderStroke(1.dp, PolishOutline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Audio Coming Soon",
                    tint = PolishSlate400,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = AppStrings.tr(language, "audio_coming_soon"),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate700
                )
                Text(
                    text = AppStrings.tr(language, "audio_coming_soon_desc"),
                    style = MaterialTheme.typography.bodySmall,
                    color = PolishSlate500
                )
            }
        }
    }
}

// ========================================================
// 5. PERSISTENT MINI-PLAYER (ACROSS ALL SCREENS)
// ========================================================
@Composable
fun PersistentMiniPlayer(
    playbackState: PlaybackState,
    onTogglePlayPause: (PoemItem) -> Unit,
    onPlayNext: () -> Unit,
    onExpandClick: (String) -> Unit,
    onDismiss: () -> Unit,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    val poem = playbackState.currentPoem ?: return
    val isTa = language == AppLanguage.TA

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .testTag("persistent_mini_player"),
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 8.dp,
        color = Color.White,
        border = BorderStroke(1.dp, PolishOutline),
        tonalElevation = 3.dp
    ) {
        Column {
            val progress = if (playbackState.totalDurationSeconds > 0) {
                (playbackState.currentPositionSeconds.toFloat() / playbackState.totalDurationSeconds.toFloat()).coerceIn(0f, 1f)
            } else 0f

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp),
                color = PolishCrimson,
                trackColor = PolishSlate100
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onExpandClick(poem.id) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(PolishCrimsonContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Headphones,
                        contentDescription = "Playing",
                        tint = PolishCrimson,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isTa) poem.titleTa else "${poem.titleTa} (${poem.titleEn})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${if (isTa) poem.workTitleTa else poem.workTitleEn} • ",
                            style = MaterialTheme.typography.labelSmall,
                            color = PolishSlate500,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${formatTime(playbackState.currentPositionSeconds)} / ${formatTime(playbackState.totalDurationSeconds)}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishCrimson
                        )
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                WaveformVisualizer(
                    isPlaying = playbackState.isPlaying,
                    color = PolishCrimson,
                    barCount = 5,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                // Play / Pause Button
                FilledIconButton(
                    onClick = { onTogglePlayPause(poem) },
                    modifier = Modifier
                        .size(38.dp)
                        .testTag("mini_player_play_pause"),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = PolishCrimson
                    )
                ) {
                    Icon(
                        imageVector = if (playbackState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (playbackState.isPlaying) "Pause" else "Play",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Next Button (if available)
                if (playbackState.hasNext) {
                    IconButton(
                        onClick = onPlayNext,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SkipNext,
                            contentDescription = "Next Track",
                            tint = PolishSlate700,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Dismiss Button
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Dismiss",
                        tint = PolishSlate400,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

// Backward compatibility alias
@Composable
fun FloatingAudioPlayerBar(
    playbackState: PlaybackState,
    onTogglePlayPause: (PoemItem) -> Unit,
    onExpandClick: (String) -> Unit,
    onCloseClick: () -> Unit,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    PersistentMiniPlayer(
        playbackState = playbackState,
        onTogglePlayPause = onTogglePlayPause,
        onPlayNext = {},
        onExpandClick = onExpandClick,
        onDismiss = onCloseClick,
        language = language,
        modifier = modifier
    )
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format("%02d:%02d", mins, secs)
}
