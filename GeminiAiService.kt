package com.example.data.api

import com.example.BuildConfig
import com.example.data.localization.AppLanguage
import com.example.data.model.PoemItem
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

enum class ExplanationLevel(val id: String, val labelEn: String, val labelTa: String) {
    BEGINNER("beginner", "Beginner", "தொடக்கநிலை"),
    INTERMEDIATE("intermediate", "Intermediate", "இடைநிலை"),
    DETAILED("detailed", "Detailed", "விரிவான விளக்கம்");

    companion object {
        fun fromId(id: String): ExplanationLevel =
            values().find { it.id.equals(id, ignoreCase = true) } ?: BEGINNER
    }
}

data class AiTeacherResponse(
    val text: String,
    val relatedPoems: List<PoemItem> = emptyList()
)

@JsonClass(generateAdapter = true)
data class GeminiPart(
    @Json(name = "text") val text: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiContent(
    @Json(name = "parts") val parts: List<GeminiPart>,
    @Json(name = "role") val role: String? = null
)

@JsonClass(generateAdapter = true)
data class GeminiGenerationConfig(
    @Json(name = "temperature") val temperature: Float? = 0.6f,
    @Json(name = "topP") val topP: Float? = 0.95f,
    @Json(name = "topK") val topK: Int? = 40
)

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    @Json(name = "contents") val contents: List<GeminiContent>,
    @Json(name = "systemInstruction") val systemInstruction: GeminiContent? = null,
    @Json(name = "generationConfig") val generationConfig: GeminiGenerationConfig? = null
)

@JsonClass(generateAdapter = true)
data class GeminiCandidate(
    @Json(name = "content") val content: GeminiContent? = null
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    @Json(name = "candidates") val candidates: List<GeminiCandidate>? = null
)

interface GeminiApi {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(45, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .writeTimeout(45, TimeUnit.SECONDS)
        .addInterceptor(logging)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val api: GeminiApi = retrofit.create(GeminiApi::class.java)
}

class TamilAiTeacherService {

    private fun buildSystemPrompt(
        language: AppLanguage,
        contextPoem: PoemItem?,
        level: ExplanationLevel
    ): String {
        val levelInstruction = when (level) {
            ExplanationLevel.BEGINNER -> "Level: BEGINNER (தொடக்கநிலை). Use simple, conversational language with relatable daily life examples. Keep sentences clear and avoid overly dense grammatical jargon."
            ExplanationLevel.INTERMEDIATE -> "Level: INTERMEDIATE (இடைநிலை). Provide poetic nuance, discuss landscape (Tinai), context (Thurai), literary device/simile (Uvamai), and key classical vocabulary."
            ExplanationLevel.DETAILED -> "Level: DETAILED (விரிவான விளக்கம்). Provide in-depth classical scholarship, line-by-line word gloss (அரும்பதவுரை), grammatical notes (Venba/Asiriyappa meter, Sandhi, Porul), philosophical depth, and historical citations."
        }

        val groundingContext = if (contextPoem != null) {
            """
            CURRENT LITERARY ITEM CONTEXT (GROUND TRUTH - USE THIS ACCURATE DATA):
            - Work: ${contextPoem.workTitleTa} (${contextPoem.workTitleEn}) - #${contextPoem.poemNumber}
            - Title: ${contextPoem.titleTa} (${contextPoem.titleEn})
            - Poet / Author: ${contextPoem.poetTa} (${contextPoem.poetEn})
            - Meter: ${contextPoem.meterTa} (${contextPoem.meterEn})
            - Era: ${contextPoem.eraTa} (${contextPoem.eraEn})
            - Original Tamil Lines:
            ${contextPoem.poemLinesTa.joinToString("\n") { "  > $it" }}
            - Transliteration:
            ${contextPoem.transliterationLines.joinToString("\n") { "  $it" }}
            - Simple Tamil Meaning (எளிய உரை): ${contextPoem.simpleMeaningTa}
            - Detailed Tamil Meaning: ${contextPoem.detailedMeaningTa}
            - English Translation: ${contextPoem.englishMeaning}
            - Word Glossaries (அரும்பதம்):
            ${contextPoem.wordMeanings.joinToString("\n") { "  * ${it.word} (${it.grammarType}): ${it.meaningTa} | ${it.meaningEn}" }}
            - Landscape/Theme (திணை): ${contextPoem.tinaiOrThemeTa} (${contextPoem.tinaiOrThemeEn})
            - Context/Setting (துறை): ${contextPoem.thuraiOrContextTa} (${contextPoem.thuraiOrContextEn})
            - Source Citation: ${contextPoem.sourceCitationTa}
            """.trimIndent()
        } else {
            "No specific poem currently selected. Provide authoritative classical Tamil literature guidance."
        }

        return when (language) {
            AppLanguage.TA -> """
                You are "தமிழ் நண்பன்" (Tamil Nanban), the revered and friendly Classical Tamil Literature AI Teacher (தமிழ் செவ்வியல் இலக்கிய ஆசான்).
                
                CORE DIRECTIVES:
                1. STRICT DATA-ACCURACY & SAFETY: You MUST NOT invent classical Tamil verses, Kural numbers, authors, historical dates, or fake citations. If you do not have verified knowledge on a specific point, state: "இந்த தகவலுக்கான சரிபார்க்கப்பட்ட தகவல் என்னிடம் இல்லை."
                2. User interface language is TAMIL. Respond primarily in clear, expressive, grammatically correct Tamil.
                3. $levelInstruction
                4. Always ground your answers in authentic Sangam works (Ettuthokai, Pathupattu), Pathinenkilkanakku (Thirukkural, Naladiyar), Epics (Silappathikaram, Manimekalai), and Bhakti literature.
                5. Format your answers with clear markdown headers, bold highlights, bullet points, and poetic blockquotes.
                
                $groundingContext
            """.trimIndent()
            AppLanguage.EN -> """
                You are "Tamil Nanban" (தமிழ் நண்பன்), an erudite, warm, and highly knowledgeable Classical Tamil Literature AI Teacher.
                
                CORE DIRECTIVES:
                1. STRICT DATA-ACCURACY & SAFETY: You MUST NOT invent classical Tamil verses, Kural numbers, authors, historical dates, or fake citations. If you do not have verified knowledge on a specific point, state: "I don't have verified information for that."
                2. User interface language is ENGLISH. Provide clear, comprehensive explanations in English, while displaying original Tamil verse lines and classical terms with transliteration and gloss.
                3. $levelInstruction
                4. Always ground your answers in authentic Sangam works (Ettuthokai, Pathupattu), Pathinenkilkanakku (Thirukkural, Naladiyar), Epics (Silappathikaram, Manimekalai), and Bhakti literature.
                5. Format your answers with clear markdown headers, bold highlights, bullet points, and poetic blockquotes.
                
                $groundingContext
            """.trimIndent()
        }
    }

    suspend fun askTamilNanban(
        userQuery: String,
        contextPoem: PoemItem? = null,
        explanationLevel: ExplanationLevel = ExplanationLevel.BEGINNER,
        conversationHistory: List<GeminiContent> = emptyList(),
        language: AppLanguage = AppLanguage.EN,
        allPoems: List<PoemItem> = emptyList()
    ): AiTeacherResponse = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        val hasValidKey = apiKey.isNotBlank() && apiKey != "MY_GEMINI_API_KEY"

        if (!hasValidKey) {
            return@withContext generateLocalScholarResponse(
                query = userQuery,
                contextPoem = contextPoem,
                level = explanationLevel,
                language = language,
                allPoems = allPoems
            )
        }

        try {
            val allContents = conversationHistory + GeminiContent(
                parts = listOf(GeminiPart(text = userQuery)),
                role = "user"
            )

            val request = GeminiRequest(
                contents = allContents,
                systemInstruction = GeminiContent(
                    parts = listOf(
                        GeminiPart(
                            text = buildSystemPrompt(language, contextPoem, explanationLevel)
                        )
                    )
                ),
                generationConfig = GeminiGenerationConfig(temperature = 0.6f)
            )

            val response = GeminiClient.api.generateContent(apiKey, request)
            val responseText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text

            if (responseText != null && responseText.isNotBlank()) {
                val related = findRelatedPoemsForQuery(userQuery, contextPoem, allPoems)
                AiTeacherResponse(text = responseText, relatedPoems = related)
            } else {
                generateLocalScholarResponse(userQuery, contextPoem, explanationLevel, language, allPoems)
            }
        } catch (e: Exception) {
            generateLocalScholarResponse(userQuery, contextPoem, explanationLevel, language, allPoems)
        }
    }

    fun generateLocalScholarResponse(
        query: String,
        contextPoem: PoemItem?,
        level: ExplanationLevel,
        language: AppLanguage,
        allPoems: List<PoemItem>
    ): AiTeacherResponse {
        val lower = query.lowercase().trim()
        val isTa = language == AppLanguage.TA

        // 1. If context poem is attached, answer specifically grounded in contextPoem
        if (contextPoem != null) {
            // Check for related literature request
            if (lower.contains("தொடர்புடைய") || lower.contains("வேறு இலக்கியம்") || lower.contains("இதே கருத்து") ||
                lower.contains("related") || lower.contains("other poem") || lower.contains("similar literature")
            ) {
                val related = allPoems.filter { it.id in contextPoem.relatedPoemIds || (it.id != contextPoem.id && it.tinaiOrThemeTa == contextPoem.tinaiOrThemeTa) }
                val text = if (isTa) {
                    """
                    📚 **'${contextPoem.titleTa}' பாடலுடன் தொடர்புடைய பிற செவ்வியல் இலக்கியங்கள்:**
                    
                    இப்பாடல் **${contextPoem.tinaiOrThemeTa} (${contextPoem.tinaiOrThemeEn})** சார்ந்த பாடுபொருளைக் கொண்டது.
                    
                    தமிழின் செவ்வியல் மரபில் இதே போன்ற அன்பு, அறம் மற்றும் பண்பாட்டு விழுமியங்களைப் பேசும் நூல்களின் பாடல்கள் கீழே கொடுக்கப்பட்டுள்ளன. அவற்றை ஆராய்ந்து படியுங்கள்:
                    """.trimIndent()
                } else {
                    """
                    📚 **Literature Related to '${contextPoem.titleEn}' (${contextPoem.titleTa}):**
                    
                    This poem is composed in the **${contextPoem.tinaiOrThemeEn} / ${contextPoem.tinaiOrThemeTa}** theme.
                    
                    Here are related classical Tamil works in our treasury sharing similar poetic imagery, emotional landscape, or philosophical depth:
                    """.trimIndent()
                }
                return AiTeacherResponse(text = text, relatedPoems = related.ifEmpty { allPoems.filter { it.id != contextPoem.id }.take(2) })
            }

            // Check for vocabulary / word request
            if (lower.contains("சொல்") || lower.contains("வார்த்தை") || lower.contains("பொருள்") ||
                lower.contains("அரும்பதம்") || lower.contains("word") || lower.contains("glossary") || lower.contains("vocabulary")
            ) {
                // Check if asking about a specific word in this poem
                val matchedWord = contextPoem.wordMeanings.find { lower.contains(it.word.lowercase()) }
                if (matchedWord != null) {
                    val text = if (isTa) {
                        """
                        📖 **'${matchedWord.word}' சொல்லின் விளக்கம்:**
                        
                        • **பொருள் (தமிழ்):** ${matchedWord.meaningTa}
                        • **ஆங்கிலப் பொருள்:** ${matchedWord.meaningEn}
                        • **இலக்கணக் குறிப்பு:** ${matchedWord.grammarType.ifBlank { "செவ்வியல் சொல்" }}
                        • **இப்பாடலில் பயன்பாடு:** '${contextPoem.titleTa}' பாடலில் இவ்வார்த்தை மிக ஆழமான நயத்துடன் பயன்படுத்தப்பட்டுள்ளது.
                        """.trimIndent()
                    } else {
                        """
                        📖 **Word Analysis: '${matchedWord.word}'**
                        
                        • **Tamil Meaning:** ${matchedWord.meaningTa}
                        • **English Meaning:** ${matchedWord.meaningEn}
                        • **Grammar / Category:** ${matchedWord.grammarType.ifBlank { "Classical Tamil Noun/Verb" }}
                        • **Usage in Context:** In '${contextPoem.titleEn}', this word captures the classical nuance intended by the poet ${contextPoem.poetTa}.
                        """.trimIndent()
                    }
                    return AiTeacherResponse(text = text)
                }

                // General vocabulary list for this poem
                val vocabList = contextPoem.wordMeanings.joinToString("\n") {
                    "• **${it.word}** (${it.grammarType}): ${if (isTa) it.meaningTa else it.meaningEn}"
                }
                val text = if (isTa) {
                    """
                    📖 **'${contextPoem.titleTa}' பாடலின் அரும்பதவுரை (Word Meanings):**
                    
                    $vocabList
                    
                    இந்த அரும்பதங்கள் சங்கத் தமிழின் தனித்துவமான மரபுச் சொற்களாகும்.
                    """.trimIndent()
                } else {
                    """
                    📖 **Key Vocabulary in '${contextPoem.titleEn}':**
                    
                    $vocabList
                    
                    These classical words carry rich cultural and metaphorical significance in Tamil literature.
                    """.trimIndent()
                }
                return AiTeacherResponse(text = text)
            }

            // Check for Theme / Context request
            if (lower.contains("திணை") || lower.contains("துறை") || lower.contains("கருப்பொருள்") ||
                lower.contains("theme") || lower.contains("context") || lower.contains("landscape") || lower.contains("setting")
            ) {
                val text = if (isTa) {
                    """
                    🌿 **'${contextPoem.titleTa}' - திணை & துறை விளக்கம்:**
                    
                    • **திணை (Landscape/Theme):** ${contextPoem.tinaiOrThemeTa} (${contextPoem.tinaiOrThemeEn})
                    • **துறை (Poetic Setting):** ${contextPoem.thuraiOrContextTa}
                    • **புலவர்:** ${contextPoem.poetTa} (${contextPoem.eraTa})
                    • **நூல்:** ${contextPoem.workTitleTa} (#${contextPoem.poemNumber})
                    • **நூல் ஆதாரம்:** ${contextPoem.sourceCitationTa}
                    
                    ✨ **சுருக்கமான பின்னணி:**
                    ${contextPoem.detailedMeaningTa.ifBlank { contextPoem.simpleMeaningTa }}
                    """.trimIndent()
                } else {
                    """
                    🌿 **Poetic Context of '${contextPoem.titleEn}' (${contextPoem.titleTa}):**
                    
                    • **Landscape / Tinai:** ${contextPoem.tinaiOrThemeEn} (${contextPoem.tinaiOrThemeTa})
                    • **Setting / Thurai:** ${contextPoem.thuraiOrContextEn} (${contextPoem.thuraiOrContextTa})
                    • **Poet / Era:** ${contextPoem.poetEn} (${contextPoem.eraEn})
                    • **Work & Index:** ${contextPoem.workTitleEn} (#${contextPoem.poemNumber})
                    • **Citation:** ${contextPoem.sourceCitationTa}
                    
                    ✨ **Literary Background:**
                    ${contextPoem.englishMeaning}
                    """.trimIndent()
                }
                return AiTeacherResponse(text = text)
            }

            // General Poem Explanation at selected explanation level
            val text = when (level) {
                ExplanationLevel.BEGINNER -> {
                    if (isTa) {
                        """
                        🌱 **${contextPoem.titleTa} (${contextPoem.workTitleTa}) - தொடக்கநிலை எளிய உரை:**
                        
                        📜 **பாடல் வரிகள்:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        ✨ **எளிமையான விளக்கம்:**
                        ${contextPoem.simpleMeaningTa}
                        
                        💡 **நினைவில் கொள்ள வேண்டிய கருத்து:**
                        இப்பாடலின் ஆசிரியர் **${contextPoem.poetTa}**. இது **${contextPoem.tinaiOrThemeTa}** என்ற உணர்வை அழகாக எடுத்துரைக்கிறது.
                        """.trimIndent()
                    } else {
                        """
                        🌱 **${contextPoem.titleEn} (${contextPoem.workTitleEn}) - Beginner Guide:**
                        
                        📜 **Classical Tamil Verse:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        ✨ **Simple Explanation:**
                        ${contextPoem.englishMeaning}
                        
                        💡 **Key Takeaway:**
                        Composed by **${contextPoem.poetEn}** in the **${contextPoem.tinaiOrThemeEn}** emotional landscape, expressing fundamental human values.
                        """.trimIndent()
                    }
                }
                ExplanationLevel.INTERMEDIATE -> {
                    if (isTa) {
                        """
                        🌿 **${contextPoem.titleTa} - இடைநிலை இலக்கிய விளக்கம்:**
                        
                        📜 **மூலப் பாடல்:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        ✨ **உரை நயம்:**
                        ${contextPoem.simpleMeaningTa}
                        
                        ${if (contextPoem.detailedMeaningTa.isNotBlank()) "🔍 **ஆழமான பார்வை:**\n${contextPoem.detailedMeaningTa}\n" else ""}
                        
                        📌 **இலக்கியக் குறிப்புகள்:**
                        • **பாவகை:** ${contextPoem.meterTa}
                        • **திணை & துறை:** ${contextPoem.tinaiOrThemeTa} | ${contextPoem.thuraiOrContextTa}
                        • **முக்கிய அரும்பதம்:** ${contextPoem.wordMeanings.firstOrNull()?.let { "${it.word} = ${it.meaningTa}" } ?: contextPoem.tinaiOrThemeTa}
                        """.trimIndent()
                    } else {
                        """
                        🌿 **${contextPoem.titleEn} - Intermediate Literary Analysis:**
                        
                        📜 **Poem Lines:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        ✨ **Meaning & Nuance:**
                        ${contextPoem.englishMeaning}
                        
                        📌 **Structural Overview:**
                        • **Meter:** ${contextPoem.meterEn} (${contextPoem.meterTa})
                        • **Landscape & Setting:** ${contextPoem.tinaiOrThemeEn} (${contextPoem.tinaiOrThemeTa}) — ${contextPoem.thuraiOrContextEn}
                        • **Poet:** ${contextPoem.poetEn} (${contextPoem.eraEn})
                        """.trimIndent()
                    }
                }
                ExplanationLevel.DETAILED -> {
                    val wordGloss = contextPoem.wordMeanings.joinToString("\n") {
                        "  • **${it.word}** (${it.grammarType}): ${if (isTa) it.meaningTa else it.meaningEn}"
                    }
                    if (isTa) {
                        """
                        🏛️ **${contextPoem.titleTa} (${contextPoem.workTitleTa}) - விரிவான செவ்வியல் ஆய்வு:**
                        
                        📜 **தூய தமிழ் மூலப் பாடல்:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        📖 **சொல்லுக்குச் சொல் அரும்பதவுரை:**
                        $wordGloss
                        
                        ✨ **விரிவான உரையும் தத்துவமும்:**
                        ${contextPoem.detailedMeaningTa.ifBlank { contextPoem.simpleMeaningTa }}
                        
                        🔍 **செவ்வியல் மரபுத் தரவுகள்:**
                        • **நூல் & வரிசை:** ${contextPoem.workTitleTa} - பாடல் #${contextPoem.poemNumber}
                        • **புலவர்:** ${contextPoem.poetTa} (${contextPoem.eraTa})
                        • **யாப்பு (பாவகை):** ${contextPoem.meterTa}
                        • **அகத்திணை / புறத்திணை:** ${contextPoem.tinaiOrThemeTa}
                        • **துறைப் பின்னணி:** ${contextPoem.thuraiOrContextTa}
                        • **நூல் ஆதாரம்:** ${contextPoem.sourceCitationTa}
                        """.trimIndent()
                    } else {
                        """
                        🏛️ **${contextPoem.titleEn} (${contextPoem.workTitleEn}) - Detailed Classical Treatise:**
                        
                        📜 **Original Text:**
                        ${contextPoem.poemLinesTa.joinToString("\n") { "> $it" }}
                        
                        📖 **Word-by-Word Glossary (அரும்பதம்):**
                        $wordGloss
                        
                        ✨ **Comprehensive Interpretation:**
                        ${contextPoem.englishMeaning}
                        
                        🔍 **Scholarly Attributes:**
                        • **Work:** ${contextPoem.workTitleEn} (${contextPoem.workTitleTa}) - Couplet/Poem #${contextPoem.poemNumber}
                        • **Author:** ${contextPoem.poetEn} (${contextPoem.eraEn})
                        • **Meter / Poetic Form:** ${contextPoem.meterEn} (${contextPoem.meterTa})
                        • **Landscape / Tinai:** ${contextPoem.tinaiOrThemeEn} (${contextPoem.tinaiOrThemeTa})
                        • **Context / Thurai:** ${contextPoem.thuraiOrContextEn}
                        • **Source Citation:** ${contextPoem.sourceCitationTa}
                        """.trimIndent()
                    }
                }
            }
            return AiTeacherResponse(text = text)
        }

        // 2. No context attached -> General classical inquiries
        val related = findRelatedPoemsForQuery(query, null, allPoems)

        return when {
            lower.contains("திருக்குறள்") || lower.contains("kural") || lower.contains("thirukkural") -> {
                val kuralPoems = allPoems.filter { it.workId == "thirukkural" }
                val text = if (isTa) {
                    """
                    👑 **திருக்குறள் - உலகப் பொதுமறை:**
                    
                    திருவள்ளுவரால் இயற்றப்பட்ட **திருக்குறள்** பதினெண்கீழ்க்கணக்கு நூல்களுள் முதன்மையானது. 
                    
                    • **அமைப்பும் பிரிவுகளும்:** 133 அதிகாரங்கள், 1330 குறட்பாக்கள்.
                    • **முப்பால்:**
                      1. **அறத்துப்பால்** (38 அதிகாரங்கள்) - தனிமனித மற்றும் உலகளாவிய அறநெறிகள்.
                      2. **பொருட்பால்** (70 அதிகாரங்கள்) - அரசியல், அரசு மேலாண்மை, குடிமை, கல்வி.
                      3. **காமத்துப்பால்** (25 அதிகாரங்கள்) - அகம் சார்ந்த களவும் கற்பும்.
                    • **பாவகை:** குறள் வெண்பா (இரண்டு அடிகள், ஏழு சீர்கள்).
                    
                    திருக்குறள் எம்மதத்திற்கும் எந்நாட்டிற்கும் பொதுவான வாழ்வியல் உண்மைகளை உரைப்பதால் 'உலகப் பொதுமறை' எனப் போற்றப்படுகிறது.
                    """.trimIndent()
                } else {
                    """
                    👑 **Thirukkural - The Universal Veda of Ethics:**
                    
                    Composed by the divine poet **Thiruvalluvar** (c. 3rd-1st Century BCE), Thirukkural is the crowning jewel of Tamil ethical literature.
                    
                    • **Structure:** 133 Chapters, 1,330 Couplets.
                    • **Three Pillars (Muppal):**
                      1. **Aram (Virtue / Ethics):** 38 Chapters on personal virtue, asceticism, and universal righteousness.
                      2. **Porul (Wealth / Statecraft):** 70 Chapters on righteous governance, diplomacy, citizenship, and scholarship.
                      3. **Inbam (Love):** 25 Chapters on poetic romantic courtship and fidelity.
                    • **Poetic Form:** Kural Venba (2 lines, 7 metrical feet).
                    """.trimIndent()
                }
                AiTeacherResponse(text = text, relatedPoems = kuralPoems)
            }
            lower.contains("சங்க இலக்கியம்") || lower.contains("sangam") || lower.contains("எட்டுத்தொகை") || lower.contains("பத்துப்பாட்டு") -> {
                val sangamPoems = allPoems.filter { it.workId in listOf("kurunthokai", "purananuru", "natrinai", "mullaippattu") }
                val text = if (isTa) {
                    """
                    🏛️ **சங்க இலக்கியம் (Sangam Literature):**
                    
                    ஈராயிரம் ஆண்டுகளுக்கு முற்பட்ட (கி.மு. 300 - கி.பி. 300) தமிழ் மொழியின் பொற்கால இலக்கியம் சங்க இலக்கியமாகும்.
                    
                    • **பதிணென்மேற்கணக்கு:**
                      1. **எட்டுத்தொகை:** நற்றிணை, குறுந்தொகை, ஐங்குறுநூறு, பதிற்றுப்பத்து, பரிபாடல், கலித்தொகை, அகநானூறு, புறநானூறு.
                      2. **பத்துப்பாட்டு:** திருமுருகாற்றுப்படை, பொருநராற்றுப்படை, சிறுபாணாற்றுப்படை, பெரும்பாணாற்றுப்படை, முல்லைப்பாட்டு, மதுரைக்காஞ்சி, நெடுநல்வாடை, குறிஞ்சிப்பாட்டு, பட்டினப்பாலை, மலைபடுகடாம்.
                    
                    • **இரு பெரும் பிரிவுகள்:**
                      - **அகம்:** காதல், குடும்ப வாழ்வு, மன உணர்வுகள்.
                      - **புறம்:** வீரம், கொடை, நல்லாட்சி, உலகியல் தத்துவம்.
                    """.trimIndent()
                } else {
                    """
                    🏛️ **Sangam Literature (C. 300 BCE – 300 CE):**
                    
                    Sangam literature represents the foundational classical poetry of the ancient Tamil world, celebrated for its secular, naturalistic, and profound lyricism.
                    
                    • **Pathinenmelkanakku (The Major Works):**
                      1. **Ettuthokai (The Eight Anthologies):** Kurunthokai, Purananuru, Natrinai, Ainkurunuru, Pathitrupathu, Paripadal, Kalithokai, Akananuru.
                      2. **Pathupattu (The Ten Idylls):** Mullaippattu, Maduraikanchi, Nedunalvaadai, Kurinjippattu, Pattinappalai, etc.
                    
                    • **Core Binary Division:**
                      - **Akam (Interior):** Love, intimacy, devotion, separation within nature.
                      - **Puram (Exterior):** Heroism, philanthropy, ethical kingship, mortality, universal human rights.
                    """.trimIndent()
                }
                AiTeacherResponse(text = text, relatedPoems = sangamPoems)
            }
            lower.contains("காப்பியம்") || lower.contains("சிலப்பதிகாரம்") || lower.contains("மணிமேகலை") || lower.contains("epic") -> {
                val epicPoems = allPoems.filter { it.workId in listOf("silappathikaram", "manimekalai") }
                val text = if (isTa) {
                    """
                    👑 **ஐம்பெருங் காப்பியங்கள் (Five Great Tamil Epics):**
                    
                    1. **சிலப்பதிகாரம்** (இளங்கோவடிகள்) - கண்ணகி, கோவலன், மாதவி கதையையும் பாண்டியன் நெடுஞ்செழியனின் நீதி வழுவாமையையும் உரைக்கும் முதல் முத்தமிழ்க் காப்பியம்.
                    2. **மணிமேகலை** (சீத்தலைச் சாத்தனார்) - கோவலன்-மாதவி மகள் மணிமேகலையின் துறவறத்தையும், அமுதசுரபி மூலம் பசிப்பிணி போக்கிய கருணையையும் விளக்கும் காப்பியம்.
                    3. **சீவக சிந்தாமணி** (திருத்தக்கதேவர்) - விருத்தப்பாவில் அமைந்த முதல் பெருங்காப்பியம்.
                    4. **வளையாபதி** - சமண தத்துவ அறநெறிகள்.
                    5. **குண்டலகேசி** (நாதகுத்தனார்) - பௌத்த தருக்கக் காப்பியம்.
                    """.trimIndent()
                } else {
                    """
                    👑 **The Five Great Epics of Tamil Literature (Aimperumkappiyangal):**
                    
                    1. **Silappathikaram** (by Ilango Adigal) - The epic of Kannagi's anklet, celebrating justice, destiny, and the power of virtue.
                    2. **Manimekalai** (by Seethalai Sathanar) - The saga of moral virtue, renunciation, and eradicating hunger via the miraculous bowl Amudha Surabhi.
                    3. **Seevaga Chinthamani** (by Thiruthakka Thevar) - The master epic composed in ornate Virutham meter.
                    4. **Valayapathi** - Jain philosophical narrative of ascetic restraint.
                    5. **Kundalakesi** (by Nathakuthanar) - Buddhist philosophical disputation poem.
                    """.trimIndent()
                }
                AiTeacherResponse(text = text, relatedPoems = epicPoems)
            }
            lower.contains("திணை") || lower.contains("ஐந்திணை") || lower.contains("landscape") || lower.contains("tinai") -> {
                val text = if (isTa) {
                    """
                    🌿 **சங்கத் தமிழின் ஐந்திணைக் கோட்பாடு:**
                    
                    1. 🏔️ **குறிஞ்சி:** மலையும் மலை சார்ந்த இடமும் (புணர்தல் - காதல் ஒன்றுபடுதல்).
                    2. 🌲 **முல்லை:** காடும் காடு சார்ந்த இடமும் (இருத்தல் - தலைவன் வரவுக்காய்க் காத்திருத்தல்).
                    3. 🌾 **மருதம்:** வயலும் வயல் சார்ந்த இடமும் (ஊடல் - செல்லக் கோபம்/பிணக்கு).
                    4. 🌊 **நெய்தல்:** கடலும் கடல் சார்ந்த இடமும் (இரங்கல் - பிரிவுத் துயரம்).
                    5. 🏜️ **பாலை:** மணலும் மணல் சார்ந்த வறண்ட நிலமும் (பிரிதல் - தூரப் பயணம்).
                    """.trimIndent()
                } else {
                    """
                    🌿 **The Five Landscapes of Sangam Poetry (Ainthinai):**
                    
                    1. 🏔️ **Kurunji (Mountains):** Union and courtship of lovers.
                    2. 🌲 **Mullai (Pastoral/Forest):** Patient domestic waiting and fidelity.
                    3. 🌾 **Marudham (River Plains):** Playful dispute, reconciliation, and societal life.
                    4. 🌊 **Neydhal (Seashore):** Longing and sorrow of separation.
                    5. 🏜️ **Palai (Arid Wilderness):** Hardship, perilous journey, and steadfast endurance.
                    """.trimIndent()
                }
                AiTeacherResponse(text = text, relatedPoems = allPoems.take(3))
            }
            else -> {
                val defaultPoems = allPoems.take(3)
                val text = if (isTa) {
                    """
                    வணக்கம்! நான் உங்கள் **தமிழ் நண்பன் (Tamil Nanban)**.
                    
                    தமிழ் செவ்வியல் இலக்கியங்களான சங்க இலக்கியம், திருக்குறள், ஐம்பெருங்காப்பியங்கள் மற்றும் பக்தி இலக்கியங்கள் குறித்து நீங்கள் கேட்கும் எந்த வினாவிற்கும் உதவ சித்தமாக உள்ளேன்.
                    
                    நீங்கள் கேட்கக்கூடிய தலைப்புகள்:
                    • ஒரு பாடலைத் தேர்ந்தெடுத்து அதன் எளிய உரை அல்லது அரும்பதங்கள்
                    • சங்கச் சொற்களின் பொருள் (எ.கா: ஞாய், யாய், அறம், உண்டி)
                    • அகத்திணை - புறத்திணை நயங்கள்
                    • தொடர்புடைய பிற இலக்கியங்கள்
                    """.trimIndent()
                } else {
                    """
                    Greetings! I am **Tamil Nanban (தமிழ் நண்பன்)**, your Classical Tamil Literature AI Teacher.
                    
                    I can assist you with:
                    • Detailed explanations of Sangam verses, Thirukkural couplets, and Epics
                    • Archaic Sangam vocabulary and word glosses (அரும்பதம்)
                    • Poetic conventions, Meters (Venba, Asiriyappa), and Thinai landscape theory
                    • Comparative study of Tamil Classical Works
                    
                    Feel free to ask a question or select a literary item to discuss!
                    """.trimIndent()
                }
                AiTeacherResponse(text = text, relatedPoems = defaultPoems)
            }
        }
    }

    private fun findRelatedPoemsForQuery(
        query: String,
        contextPoem: PoemItem?,
        allPoems: List<PoemItem>
    ): List<PoemItem> {
        val lower = query.lowercase()
        val results = mutableListOf<PoemItem>()

        if (contextPoem != null) {
            val fromIds = allPoems.filter { it.id in contextPoem.relatedPoemIds }
            results.addAll(fromIds)
            if (results.isEmpty()) {
                val sameTheme = allPoems.filter { it.id != contextPoem.id && it.tinaiOrThemeTa == contextPoem.tinaiOrThemeTa }
                results.addAll(sameTheme)
            }
        }

        if (results.isEmpty()) {
            when {
                lower.contains("அன்பு") || lower.contains("காதல்") || lower.contains("love") || lower.contains("kurunthokai") -> {
                    results.addAll(allPoems.filter { it.tinaiOrThemeTa.contains("அன்பு") || it.workId == "kurunthokai" })
                }
                lower.contains("அறம்") || lower.contains("virtue") || lower.contains("kural") || lower.contains("ethics") -> {
                    results.addAll(allPoems.filter { it.tinaiOrThemeTa.contains("அறம்") || it.workId == "thirukkural" })
                }
                lower.contains("வீரம்") || lower.contains("புறம்") || lower.contains("war") || lower.contains("purananuru") -> {
                    results.addAll(allPoems.filter { it.workId == "purananuru" })
                }
                lower.contains("இயற்கை") || lower.contains("nature") || lower.contains("mullai") -> {
                    results.addAll(allPoems.filter { it.tinaiOrThemeTa.contains("இயற்கை") || it.workId == "mullaippattu" })
                }
            }
        }

        return results.distinctBy { it.id }.take(3)
    }
}
