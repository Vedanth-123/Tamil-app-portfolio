package com.example.data.repository

import com.example.data.model.LiteraryCategory
import com.example.data.model.LiteraryWork
import com.example.data.model.LiteratureTreeNode
import com.example.data.model.PoemItem
import com.example.data.model.PoemQuizQuestion
import com.example.data.model.WordMeaning
import com.example.data.repository.literature.EpicsAndClassicalData
import com.example.data.repository.literature.PathinenkilkanakkuData
import com.example.data.repository.literature.SangamEttuthokaiData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class TamilLiteratureRepository {

    val categories: List<LiteraryCategory> = listOf(
        LiteraryCategory(
            id = "sangam",
            titleTa = "சங்க இலக்கியம்",
            titleEn = "Sangam Literature",
            descriptionTa = "ஈராயிரம் ஆண்டுகளுக்கு முற்பட்ட செம்மொழித் தமிழ் பொக்கிஷம்.",
            descriptionEn = "Over 2000 years of classical Tamil poetic heritage.",
            iconName = "auto_stories",
            colorHex = 0xFF8B1E2B,
            worksCount = 18,
            poemsCount = 2381
        ),
        LiteraryCategory(
            id = "ettuthokai",
            titleTa = "எட்டுத்தொகை",
            titleEn = "Ettuthokai (Eight Anthologies)",
            descriptionTa = "நற்றிணை, குறுந்தொகை, ஐங்குறுநூறு, பதிற்றுப்பத்து, பரிபாடல், கலித்தொகை, அகநானூறு, புறநானூறு.",
            descriptionEn = "The eight major poetic anthologies of Akam and Puram.",
            iconName = "menu_book",
            colorHex = 0xFFB83244,
            worksCount = 8,
            poemsCount = 2371
        ),
        LiteraryCategory(
            id = "pathupattu",
            titleTa = "பத்துப்பாட்டு",
            titleEn = "Pathupattu (Ten Idylls)",
            descriptionTa = "முல்லைப்பாட்டு, மதுரைக்காஞ்சி, நெடுநல்வாடை உள்ளிட்ட நீண்ட சங்க அகவல் பாடல்கள்.",
            descriptionEn = "Ten long poetic masterworks depicting Tamil life and nature.",
            iconName = "library_books",
            colorHex = 0xFF9E471C,
            worksCount = 10,
            poemsCount = 10
        ),
        LiteraryCategory(
            id = "pathinenkilkanakku",
            titleTa = "பதினெண்கீழ்க்கணக்கு",
            titleEn = "Pathinenkilkanakku (18 Ethical Works)",
            descriptionTa = "திருக்குறள், நாலடியார், நான்மணிக்கடிகை உள்ளிட்ட அறநெறி நூல்கள்.",
            descriptionEn = "18 didactic works expounding virtue, wealth, and living.",
            iconName = "balance",
            colorHex = 0xFF235C45,
            worksCount = 18,
            poemsCount = 3250
        ),
        LiteraryCategory(
            id = "epics",
            titleTa = "ஐம்பெருங்காப்பியங்கள்",
            titleEn = "Five Great Epics",
            descriptionTa = "சிலப்பதிகாரம், மணிமேகலை, சீவக சிந்தாமணி, வளையாபதி, குண்டலகேசி.",
            descriptionEn = "Grand classical narrative epics of Tamil civilization.",
            iconName = "account_balance",
            colorHex = 0xFFB37D14,
            worksCount = 5,
            poemsCount = 5
        ),
        LiteraryCategory(
            id = "devotional",
            titleTa = "பக்தி / செவ்வியல் இலக்கியம்",
            titleEn = "Devotional & Classical Works",
            descriptionTa = "தேவாரம், திருவாசகம், நாலாயிர திவ்வியப் பிரபந்தம், அபிராமி அந்தாதி.",
            descriptionEn = "Sacred devotional poetry blending deep philosophy and sublime lyrical beauty.",
            iconName = "temple_hindu",
            colorHex = 0xFF6B2D8C,
            worksCount = 12,
            poemsCount = 1500
        ),
        LiteraryCategory(
            id = "ethics",
            titleTa = "அறம் / வாழ்வியல்",
            titleEn = "Ethics & Philosophy",
            descriptionTa = "மனித நல்வாழ்விற்கான வழிகாட்டும் அறநெறிக் கோட்பாடுகள்.",
            descriptionEn = "Universal moral frameworks and virtuous living.",
            iconName = "verified",
            colorHex = 0xFF1C6758,
            worksCount = 14,
            poemsCount = 1800
        ),
        LiteraryCategory(
            id = "akam",
            titleTa = "அகம் / காதல் நெறி",
            titleEn = "Akam / Love & Emotion",
            descriptionTa = "அகத்திணை சார்ந்த உள்ளத்து உணர்வுகள், காதலின் மென்மை.",
            descriptionEn = "Sublime poetry of interior feelings, romance, and longing.",
            iconName = "favorite",
            colorHex = 0xFFC2185B,
            worksCount = 10,
            poemsCount = 1862
        ),
        LiteraryCategory(
            id = "puram",
            titleTa = "புறம் / வீரம் & கொடை",
            titleEn = "Puram / Valour & Ethics",
            descriptionTa = "வீரம், ஈகை, ஆட்சிமுறை மற்றும் மன்னர்களின் நற்பண்புகள்.",
            descriptionEn = "Heroic poetry of valour, philanthropy, kingship, and justice.",
            iconName = "shield",
            colorHex = 0xFFD32F2F,
            worksCount = 4,
            poemsCount = 500
        ),
        LiteraryCategory(
            id = "nature",
            titleTa = "இயற்கை / ஐந்திணை",
            titleEn = "Nature & Five Landscapes",
            descriptionTa = "குறிஞ்சி, முல்லை, மருதம், நெய்தல், பாலை நிலங்களின் எழில்.",
            descriptionEn = "The ecological harmony of Tamil fivefold landscapes.",
            iconName = "park",
            colorHex = 0xFF2E7D32,
            worksCount = 8,
            poemsCount = 1200
        ),
        LiteraryCategory(
            id = "philosophy",
            titleTa = "மெய்யியல் / தத்துவம்",
            titleEn = "Philosophy & Metaphysics",
            descriptionTa = "வாழ்வின் நிலையாமை, பேரண்ட இயல்பு மற்றும் ஆன்ம தத்துவம்.",
            descriptionEn = "Timeless contemplations on cosmos, impermanence, and the self.",
            iconName = "psychology",
            colorHex = 0xFF455A64,
            worksCount = 6,
            poemsCount = 600
        )
    )

    val literaryWorks: List<LiteraryWork> get() = CentralLiteratureRegistry.getAllWorks()

    // Aggregated list of all structured classical literary items from Central Literature Registry
    val poems: List<PoemItem> get() = CentralLiteratureRegistry.getAllItems()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    fun getTaxonomyTree(): LiteratureTreeNode {
        return TamilClassicalTaxonomy.buildTaxonomyTree()
    }

    fun getTodaySelection(): PoemItem {
        return CentralLiteratureRegistry.getTodaySelection()
    }

    fun getPoemById(id: String): PoemItem? {
        return CentralLiteratureRegistry.getItemById(id) ?: poems.firstOrNull()
    }

    fun getPoemsForWork(workId: String, verifiedOnly: Boolean = false): List<PoemItem> {
        return CentralLiteratureRegistry.getItemsForWork(workId, verifiedOnly)
    }

    fun getWorksForCategory(categoryId: String): List<LiteraryWork> {
        return CentralLiteratureRegistry.getWorksForCategory(categoryId)
    }

    fun getVerifiedWorks(): List<LiteraryWork> {
        return CentralLiteratureRegistry.getVerifiedWorks()
    }

    fun getVerifiedPoems(): List<PoemItem> {
        return CentralLiteratureRegistry.getVerifiedItems()
    }

    fun getRelatedPoems(poemId: String): List<PoemItem> {
        return CentralLiteratureRegistry.getRelatedItems(poemId)
    }

    fun getGrammarLessonIdsForPoem(poemId: String): List<String> {
        return CentralLiteratureRegistry.getGrammarLessonIdsForItem(poemId)
    }

    companion object {
        // Defined bilingual concept clusters for smart matching
        private val conceptClusters = mapOf(
            "love" to setOf("love", "affection", "romance", "beloved", "longing", "relationship", "passion", "அன்பு", "காதல்", "தலைவன்", "தலைவி", "நெஞ்சம்", "காதலர்", "அன்புடையார்", "செம்புலப் பெயல்நீர்", "செம்புலம்", "காமம்", "தோழி"),
            "அன்பு" to setOf("love", "affection", "romance", "beloved", "longing", "relationship", "passion", "அன்பு", "காதல்", "தலைவன்", "தலைவி", "நெஞ்சம்", "காதலர்", "அன்புடையார்", "செம்புலப் பெயல்நீர்", "செம்புலம்", "காமம்", "தோழி"),
            "காதல்" to setOf("love", "affection", "romance", "beloved", "longing", "relationship", "passion", "அன்பு", "காதல்", "தலைவன்", "தலைவி", "நெஞ்சம்", "காதலர்", "அன்புடையார்", "செம்புலப் பெயல்நீர்", "செம்புலம்", "காமம்", "தோழி"),
            "virtue" to setOf("virtue", "ethics", "moral", "righteousness", "duty", "goodness", "dharma", "conduct", "அறம்", "ஒழுக்கம்", "அறநெறி", "நன்மை", "செங்கோன்மை", "ஈகை", "வாய்மை", "பொறை", "கொல்லாமை", "அறன்", "நீதி"),
            "அறம்" to setOf("virtue", "ethics", "moral", "righteousness", "duty", "goodness", "dharma", "conduct", "அறம்", "ஒழுக்கம்", "அறநெறி", "நன்மை", "செங்கோன்மை", "ஈகை", "வாய்மை", "பொறை", "கொல்லாமை", "அறன்", "நீதி"),
            "nature" to setOf("nature", "landscape", "rain", "mountain", "forest", "field", "sea", "desert", "flora", "fauna", "clouds", "sky", "water", "flow", "இயற்கை", "குறிஞ்சி", "முல்லை", "மருதம்", "நெய்தல்", "பாலை", "மழை", "மலை", "காடு", "வயல்", "கடல்", "திங்கள்", "ஞாயிறு", "மாமழை", "வான்சிறப்பு", "மேகம்", "நிலம்"),
            "இயற்கை" to setOf("nature", "landscape", "rain", "mountain", "forest", "field", "sea", "desert", "flora", "fauna", "clouds", "sky", "water", "flow", "இயற்கை", "குறிஞ்சி", "முல்லை", "மருதம்", "நெய்தல்", "பாலை", "மழை", "மலை", "காடு", "வயல்", "கடல்", "திங்கள்", "ஞாயிறு", "மாமழை", "வான்சிறப்பு", "மேகம்", "நிலம்"),
            "friendship" to setOf("friendship", "friend", "companion", "loyalty", "bond", "comradeship", "alliance", "fellowship", "நட்பு", "தோழமை", "தோழன்", "தோழி", "நண்பன்", "நட்டல்", "சிநேகம்", "கூடாநட்பு"),
            "நட்பு" to setOf("friendship", "friend", "companion", "loyalty", "bond", "comradeship", "alliance", "fellowship", "நட்பு", "தோழமை", "தோழன்", "தோழி", "நண்பன்", "நட்டல்", "சிநேகம்", "கூடாநட்பு"),
            "war" to setOf("war", "valour", "bravery", "hero", "courage", "battle", "shield", "king", "philanthropy", "glory", "வீரம்", "போர்", "கொடை", "படை", "மன்னன்", "வேல்", "வாள்", "புறம்", "புறநானூறு", "ஈகை", "யாதும் ஊரே"),
            "வீரம்" to setOf("war", "valour", "bravery", "hero", "courage", "battle", "shield", "king", "philanthropy", "glory", "வீரம்", "போர்", "கொடை", "படை", "மன்னன்", "வேல்", "வாள்", "புறம்", "புறநானூறு", "ஈகை", "யாதும் ஊரே"),
            "போர்" to setOf("war", "valour", "bravery", "hero", "courage", "battle", "shield", "king", "philanthropy", "glory", "வீரம்", "போர்", "கொடை", "படை", "மன்னன்", "வேல்", "வாள்", "புறம்", "புறநானூறு", "ஈகை", "யாதும் ஊரே"),
            "wisdom" to setOf("wisdom", "knowledge", "learning", "intellect", "scholar", "education", "mind", "intellectual", "ஞானம்", "அறிவு", "கல்வி", "கற்றல்", "சான்றோர்", "புலவர்", "மெய்யறிவு", "கற்க கசடற", "அறிவறிந்து", "அறிவுடைமை"),
            "ஞானம்" to setOf("wisdom", "knowledge", "learning", "intellect", "scholar", "education", "mind", "intellectual", "ஞானம்", "அறிவு", "கல்வி", "கற்றல்", "சான்றோர்", "புலவர்", "மெய்யறிவு", "கற்க கசடற", "அறிவறிந்து", "அறிவுடைமை"),
            "அறிவு" to setOf("wisdom", "knowledge", "learning", "intellect", "scholar", "education", "mind", "intellectual", "ஞானம்", "அறிவு", "கல்வி", "கற்றல்", "சான்றோர்", "புலவர்", "மெய்யறிவு", "கற்க கசடற", "அறிவறிந்து", "அறிவுடைமை"),
            "philosophy" to setOf("philosophy", "truth", "impermanence", "cosmos", "destiny", "fate", "soul", "god", "divine", "transience", "மெய்யியல்", "தத்துவம்", "நிலையாமை", "ஊழ்", "இறை", "கடவுள்", "அருள்", "துறவு", "பேரண்டம்"),
            "தத்துவம்" to setOf("philosophy", "truth", "impermanence", "cosmos", "destiny", "fate", "soul", "god", "divine", "transience", "மெய்யியல்", "தத்துவம்", "நிலையாமை", "ஊழ்", "இறை", "கடவுள்", "அருள்", "துறவு", "பேரண்டம்"),
            "மெய்யியல்" to setOf("philosophy", "truth", "impermanence", "cosmos", "destiny", "fate", "soul", "god", "divine", "transience", "மெய்யியல்", "தத்துவம்", "நிலையாமை", "ஊழ்", "இறை", "கடவுள்", "அருள்", "துறவு", "பேரண்டம்")
        )
    }

    fun searchLiterature(
        query: String = "",
        filterType: String = "all",
        categoryFilter: String = "all",
        workFilter: String = "all",
        themeFilter: String = "all",
        authorFilter: String = "all",
        statusFilter: String = "all",
        audioOnly: Boolean = false
    ): List<PoemItem> {
        val trimmed = query.trim().lowercase()
        val queryWords = if (trimmed.isNotEmpty()) trimmed.split("\\s+".toRegex()).filter { it.isNotBlank() } else emptyList()

        // Find relevant concept keywords if matching any known clusters
        val expandedKeywords = mutableSetOf<String>()
        if (trimmed.isNotEmpty()) {
            expandedKeywords.add(trimmed)
            conceptClusters.forEach { (key, cluster) ->
                if (trimmed.contains(key) || key.contains(trimmed) || cluster.any { it.contains(trimmed) || trimmed.contains(it) }) {
                    expandedKeywords.addAll(cluster)
                }
            }
        }

        return poems.filter { poem ->
            // 1. Content Status Filter
            if (statusFilter != "all") {
                if (statusFilter == "verified" && poem.contentStatus != "verified") return@filter false
                if (statusFilter == "placeholder" && poem.contentStatus != "placeholder") return@filter false
            }

            // 2. Audio Filter
            if (audioOnly && poem.audioDurationSeconds <= 0) return@filter false

            // 3. Category Filter
            if (categoryFilter != "all") {
                val matchesCategory = when (categoryFilter) {
                    "sangam", "sangam_literature" -> poem.category in listOf("sangam", "ettuthokai", "pathupattu", "sangam_literature")
                    "ettuthokai" -> poem.category == "ettuthokai" || poem.workId in listOf("kurunthokai", "kuruntokai", "natrinai", "purananuru", "akananuru", "ainkurunuru", "pathitrupathu", "paripadal", "kalithogai")
                    "pathupattu" -> poem.category == "pathupattu"
                    "pathinenkilkanakku", "ethics" -> poem.category in listOf("pathinenkilkanakku", "ethics") || poem.workId in listOf("thirukkural", "naladiyar", "innanarpathu", "iniyavainarpathu", "acharakkovai", "pazhamozhinanuru", "sirupanchamulam", "elathi")
                    "epics", "five_great_epics" -> poem.category in listOf("epics", "five_great_epics") || poem.workId in listOf("silappathikaram", "manimekalai", "civakacintamani", "valayapathi", "kundalakesi")
                    "devotional", "other_classical" -> poem.category in listOf("devotional", "other_classical") || poem.workId in listOf("tholkappiyam", "thevaram", "thiruvasagam", "divyaprabandham", "abirami_anthadhi")
                    else -> poem.category.equals(categoryFilter, ignoreCase = true) || poem.subCategory.contains(categoryFilter, ignoreCase = true)
                }
                if (!matchesCategory) return@filter false
            }

            // 4. Literary Work Filter
            if (workFilter != "all") {
                val matchesWork = poem.workId.equals(workFilter, ignoreCase = true) ||
                        poem.workTitleTa.contains(workFilter, ignoreCase = true) ||
                        poem.workTitleEn.contains(workFilter, ignoreCase = true)
                if (!matchesWork) return@filter false
            }

            // 5. Theme Filter
            if (themeFilter != "all") {
                val themeKeywords = when (themeFilter) {
                    "theme_love", "love", "அன்பு", "காதல்" -> conceptClusters["love"] ?: emptySet()
                    "theme_virtue", "virtue", "அறம்", "ஒழுக்கம்" -> conceptClusters["virtue"] ?: emptySet()
                    "theme_nature", "nature", "இயற்கை" -> conceptClusters["nature"] ?: emptySet()
                    "theme_friendship", "friendship", "நட்பு" -> conceptClusters["friendship"] ?: emptySet()
                    "theme_war", "war", "போர்", "வீரம்" -> conceptClusters["war"] ?: emptySet()
                    "theme_wisdom", "wisdom", "ஞானம்", "கல்வி" -> conceptClusters["wisdom"] ?: emptySet()
                    "theme_philosophy", "philosophy", "மெய்யியல்", "தத்துவம்" -> conceptClusters["philosophy"] ?: emptySet()
                    else -> setOf(themeFilter.lowercase())
                }

                val matchesTheme = themeKeywords.any { kw ->
                    poem.tinaiOrThemeTa.lowercase().contains(kw) ||
                    poem.tinaiOrThemeEn.lowercase().contains(kw) ||
                    poem.titleTa.lowercase().contains(kw) ||
                    poem.titleEn.lowercase().contains(kw) ||
                    poem.englishMeaning.lowercase().contains(kw) ||
                    poem.simpleMeaningTa.lowercase().contains(kw)
                }
                if (!matchesTheme) return@filter false
            }

            // 6. Author Filter
            if (authorFilter != "all") {
                val matchesAuthor = poem.poetTa.contains(authorFilter, ignoreCase = true) ||
                        poem.poetEn.contains(authorFilter, ignoreCase = true)
                if (!matchesAuthor) return@filter false
            }

            // 7. Query Search Matching
            if (trimmed.isEmpty()) return@filter true

            when (filterType) {
                "works" -> poem.workTitleTa.lowercase().contains(trimmed) || poem.workTitleEn.lowercase().contains(trimmed)
                "poems" -> poem.titleTa.lowercase().contains(trimmed) || poem.titleEn.lowercase().contains(trimmed)
                "verses" -> poem.poemLinesTa.any { it.lowercase().contains(trimmed) } || poem.transliterationLines.any { it.lowercase().contains(trimmed) }
                "words" -> poem.wordMeanings.any { it.word.lowercase().contains(trimmed) || it.meaningTa.lowercase().contains(trimmed) || it.meaningEn.lowercase().contains(trimmed) }
                "authors" -> poem.poetTa.lowercase().contains(trimmed) || poem.poetEn.lowercase().contains(trimmed)
                "themes" -> poem.tinaiOrThemeTa.lowercase().contains(trimmed) || poem.tinaiOrThemeEn.lowercase().contains(trimmed) || poem.category.lowercase().contains(trimmed)
                else -> {
                    // Universal Smart Bilingual Matching
                    val directMatch = poem.titleTa.lowercase().contains(trimmed) ||
                            poem.titleEn.lowercase().contains(trimmed) ||
                            poem.workTitleTa.lowercase().contains(trimmed) ||
                            poem.workTitleEn.lowercase().contains(trimmed) ||
                            poem.poetTa.lowercase().contains(trimmed) ||
                            poem.poetEn.lowercase().contains(trimmed) ||
                            poem.poemLinesTa.any { it.lowercase().contains(trimmed) } ||
                            poem.transliterationLines.any { it.lowercase().contains(trimmed) } ||
                            poem.simpleMeaningTa.lowercase().contains(trimmed) ||
                            poem.detailedMeaningTa.lowercase().contains(trimmed) ||
                            poem.englishMeaning.lowercase().contains(trimmed) ||
                            poem.tinaiOrThemeTa.lowercase().contains(trimmed) ||
                            poem.tinaiOrThemeEn.lowercase().contains(trimmed) ||
                            poem.thuraiOrContextTa.lowercase().contains(trimmed) ||
                            poem.thuraiOrContextEn.lowercase().contains(trimmed) ||
                            poem.contextEn.lowercase().contains(trimmed) ||
                            poem.wordMeanings.any { it.word.lowercase().contains(trimmed) || it.meaningTa.lowercase().contains(trimmed) || it.meaningEn.lowercase().contains(trimmed) }

                    if (directMatch) return@filter true

                    // Match expanded semantic concepts
                    expandedKeywords.any { kw ->
                        poem.tinaiOrThemeTa.lowercase().contains(kw) ||
                        poem.tinaiOrThemeEn.lowercase().contains(kw) ||
                        poem.titleTa.lowercase().contains(kw) ||
                        poem.titleEn.lowercase().contains(kw) ||
                        poem.poemLinesTa.any { it.lowercase().contains(kw) } ||
                        poem.simpleMeaningTa.lowercase().contains(kw) ||
                        poem.englishMeaning.lowercase().contains(kw) ||
                        poem.wordMeanings.any { it.word.lowercase().contains(kw) || it.meaningTa.lowercase().contains(kw) || it.meaningEn.lowercase().contains(kw) }
                    }
                }
            }
        }
    }
}
