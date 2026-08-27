package com.example.data.model

// ==========================================
// 0. CONTENT STATUS CONSTANTS & HELPERS
// ==========================================
object ContentStatus {
    const val VERIFIED = "verified"
    const val PLACEHOLDER = "placeholder"
    const val UNAVAILABLE = "unavailable"

    fun isValid(status: String): Boolean =
        status == VERIFIED || status == PLACEHOLDER || status == UNAVAILABLE
}

// ==========================================
// 1. VOCABULARY & WORD MEANINGS
// ==========================================
data class VocabularyItem(
    val wordTamil: String,
    val meaningTamil: String,
    val meaningEnglish: String,
    val partOfSpeech: String = "" // எ.கா: பெயர்ச்சொல், வினைச்சொல், உரிச்சொல், இடைச்சொல்
) {
    // Backward compatibility aliases
    val word: String get() = wordTamil
    val meaningTa: String get() = meaningTamil
    val meaningEn: String get() = meaningEnglish
    val grammarType: String get() = partOfSpeech
}

// Typealias for backward compatibility
typealias WordMeaning = VocabularyItem

// ==========================================
// 2. LITERATURE SOURCE & AUTHOR METADATA
// ==========================================
data class LiteratureSource(
    val id: String,
    val sourceName: String,
    val sourceUrl: String = "",
    val license: String = "Public Domain / CC-BY-SA",
    val verificationDate: String = "2026",
    val notes: String = "",
    val isVerified: Boolean = true
)

data class LiteratureAuthor(
    val id: String,
    val nameTamil: String,
    val nameEnglish: String,
    val periodTamil: String = "",
    val periodEnglish: String = "",
    val bioTamil: String = "",
    val bioEnglish: String = "",
    val isVerified: Boolean = true
)

// ==========================================
// 3. THEMES & KEYWORDS
// ==========================================
data class LiteratureTheme(
    val id: String,
    val titleTamil: String,
    val titleEnglish: String,
    val iconName: String = "auto_stories"
)

object StandardThemes {
    val VIRTUE = LiteratureTheme("virtue", "அறம்", "Virtue", "balance")
    val LOVE = LiteratureTheme("love", "அன்பு", "Love", "favorite")
    val FRIENDSHIP = LiteratureTheme("friendship", "நட்பு", "Friendship", "handshake")
    val NATURE = LiteratureTheme("nature", "இயற்கை", "Nature", "forest")
    val VALOUR = LiteratureTheme("valour", "வீரம்", "Valour", "shield")
    val WAR = LiteratureTheme("war", "போர்", "War", "swords")
    val FAMILY = LiteratureTheme("family", "குடும்பம்", "Family", "groups")
    val GOVERNANCE = LiteratureTheme("governance", "அரசாட்சி", "Governance", "account_balance")
    val EDUCATION = LiteratureTheme("education", "கல்வி", "Education", "school")
    val LIFE = LiteratureTheme("life", "வாழ்க்கை", "Life", "spa")
    val WISDOM = LiteratureTheme("wisdom", "ஞானம்", "Wisdom", "psychology")

    val allThemes = listOf(
        VIRTUE, LOVE, FRIENDSHIP, NATURE, VALOUR, WAR, FAMILY, GOVERNANCE, EDUCATION, LIFE, WISDOM
    )
}

// ==========================================
// 4. LITERARY WORK (நூல் விவரம்)
// ==========================================
data class LiteraryWork(
    val id: String,
    val titleTamil: String,
    val titleEnglish: String,
    val category: String, // e.g. "ettuthokai", "pathupattu", "pathinenkilkanakku", "epics", "other_classical"
    val subcategory: String = "", // e.g. "sangam_ettuthokai", "sangam_pathupattu"
    val author: String = "",
    val authorEnglish: String = "",
    val period: String = "",
    val periodEnglish: String = "",
    val descriptionTamil: String = "",
    val descriptionEnglish: String = "",
    val source: String = "Dr. U.V. Swaminatha Iyer Classical Library / International Institute of Tamil Studies",
    val sourceUrl: String = "",
    val coverImage: String = "",
    val totalVerses: Int = 0,
    val tags: List<String> = emptyList(),
    val contentStatus: String = ContentStatus.VERIFIED // "verified" or "placeholder"
) {
    // Secondary constructor for existing codebase format
    constructor(
        id: String,
        titleTa: String,
        titleEn: String,
        categoryId: String,
        parentBranchId: String = "",
        authorTa: String,
        authorEn: String,
        eraTa: String,
        eraEn: String,
        descriptionTa: String,
        descriptionEn: String,
        totalVerses: Int,
        tags: List<String> = emptyList(),
        source: String = "Dr. U.V. Swaminatha Iyer Edition",
        sourceUrl: String = "",
        coverImage: String = "",
        contentStatus: String = ContentStatus.VERIFIED
    ) : this(
        id = id,
        titleTamil = titleTa,
        titleEnglish = titleEn,
        category = categoryId,
        subcategory = parentBranchId,
        author = authorTa,
        authorEnglish = authorEn,
        period = eraTa,
        periodEnglish = eraEn,
        descriptionTamil = descriptionTa,
        descriptionEnglish = descriptionEn,
        source = source,
        sourceUrl = sourceUrl,
        coverImage = coverImage,
        totalVerses = totalVerses,
        tags = tags,
        contentStatus = contentStatus
    )

    // Backward compatibility property getters
    val titleTa: String get() = titleTamil
    val titleEn: String get() = titleEnglish
    val categoryId: String get() = category
    val parentBranchId: String get() = subcategory
    val authorTa: String get() = author
    val authorEn: String get() = if (authorEnglish.isNotBlank()) authorEnglish else author
    val eraTa: String get() = period
    val eraEn: String get() = if (periodEnglish.isNotBlank()) periodEnglish else period
    val descriptionTa: String get() = descriptionTamil
    val descriptionEn: String get() = descriptionEnglish
    val isVerified: Boolean get() = contentStatus == ContentStatus.VERIFIED
}

// ==========================================
// 5. LITERARY ITEM / POEM ITEM (பாடல் / குறள் / செய்யுள்)
// ==========================================
data class LiteraryItem(
    val id: String,
    val workId: String,
    val itemNumber: String, // e.g. "பாடல் 40", "குறள் 1"
    val titleTamil: String,
    val titleEnglish: String,
    val originalTamil: List<String>,
    val simpleTamilMeaning: String,
    val englishMeaning: String,
    val tamilExplanation: String = "",
    val englishExplanation: String = "",
    val vocabulary: List<VocabularyItem> = emptyList(),
    val themes: List<String> = emptyList(), // e.g. ["அன்பு / Love", "இயற்கை / Nature"]
    val keywordsTamil: List<String> = emptyList(),
    val keywordsEnglish: List<String> = emptyList(),
    val contextTamil: String = "",
    val contextEnglish: String = "",
    val grammarReferences: List<String> = emptyList(), // Grammar rule or lesson IDs
    val audioUrl: String = "",
    val audioAvailable: Boolean = true,
    val audioDuration: String = "00:45",
    val audioDurationSeconds: Int = 45,
    val audioSource: String = "செம்மொழித் தமிழ் ஒலிப் பதிப்பு (Classical Tamil Audio Archive)",
    val source: String = "செவ்வியல் தமிழ் மூலப் பதிப்பு",
    val sourceUrl: String = "",
    val relatedItemIds: List<String> = emptyList(),
    val contentStatus: String = ContentStatus.VERIFIED, // "verified", "placeholder", "unavailable"
    val workTitleTamil: String = "",
    val workTitleEnglish: String = "",
    val poetTamil: String = "",
    val poetEnglish: String = "",
    val eraTamil: String = "",
    val eraEnglish: String = "",
    val category: String = "",
    val subCategory: String = "",
    val meterTamil: String = "",
    val meterEnglish: String = "",
    val transliterationLines: List<String> = emptyList(),
    val quizQuestions: List<PoemQuizQuestion> = emptyList()
) {
    // Secondary constructor matching existing PoemItem callers
    constructor(
        id: String,
        workId: String,
        workTitleTa: String,
        workTitleEn: String,
        poetTa: String,
        poetEn: String,
        eraTa: String,
        eraEn: String,
        category: String,
        subCategory: String,
        meterTa: String,
        meterEn: String = "",
        poemNumber: String,
        titleTa: String,
        titleEn: String,
        poemLinesTa: List<String>,
        transliterationLines: List<String>,
        simpleMeaningTa: String,
        detailedMeaningTa: String,
        englishMeaning: String,
        wordMeanings: List<VocabularyItem>,
        tinaiOrThemeTa: String,
        tinaiOrThemeEn: String = "",
        thuraiOrContextTa: String,
        thuraiOrContextEn: String = "",
        contextEn: String,
        sourceCitationTa: String,
        sourceUrl: String = "",
        relatedPoemIds: List<String> = emptyList(),
        quizQuestions: List<PoemQuizQuestion> = emptyList(),
        audioDurationSeconds: Int = 45,
        contentStatus: String = ContentStatus.VERIFIED,
        keywordsTa: List<String> = emptyList(),
        keywordsEn: List<String> = emptyList(),
        audioUrl: String = "",
        audioAvailable: Boolean = true,
        audioDuration: String = "00:45",
        audioSource: String = "செம்மொழித் தமிழ் ஒலிப் பதிப்பு (Classical Tamil Audio Archive)",
        grammarReferences: List<String> = emptyList()
    ) : this(
        id = id,
        workId = workId,
        itemNumber = poemNumber,
        titleTamil = titleTa,
        titleEnglish = titleEn,
        originalTamil = poemLinesTa,
        simpleTamilMeaning = simpleMeaningTa,
        englishMeaning = englishMeaning,
        tamilExplanation = detailedMeaningTa,
        englishExplanation = if (contextEn.isNotBlank()) contextEn else thuraiOrContextEn,
        vocabulary = wordMeanings,
        themes = listOfNotNull(
            tinaiOrThemeTa.ifBlank { null },
            tinaiOrThemeEn.ifBlank { null }
        ),
        keywordsTamil = keywordsTa,
        keywordsEnglish = keywordsEn,
        contextTamil = thuraiOrContextTa,
        contextEnglish = if (contextEn.isNotBlank()) contextEn else thuraiOrContextEn,
        grammarReferences = grammarReferences,
        audioUrl = audioUrl,
        audioAvailable = audioAvailable,
        audioDuration = audioDuration,
        audioDurationSeconds = audioDurationSeconds,
        audioSource = audioSource,
        source = sourceCitationTa,
        sourceUrl = sourceUrl,
        relatedItemIds = relatedPoemIds,
        contentStatus = contentStatus,
        workTitleTamil = workTitleTa,
        workTitleEnglish = workTitleEn,
        poetTamil = poetTa,
        poetEnglish = poetEn,
        eraTamil = eraTa,
        eraEnglish = eraEn,
        category = category,
        subCategory = subCategory,
        meterTamil = meterTa,
        meterEnglish = meterEn,
        transliterationLines = transliterationLines,
        quizQuestions = quizQuestions
    )

    // Backward compatibility property getters
    val titleTa: String get() = titleTamil
    val titleEn: String get() = titleEnglish
    val poemNumber: String get() = itemNumber
    val poemLinesTa: List<String> get() = originalTamil
    val simpleMeaningTa: String get() = simpleTamilMeaning
    val detailedMeaningTa: String get() = if (tamilExplanation.isNotBlank()) tamilExplanation else simpleTamilMeaning
    val wordMeanings: List<VocabularyItem> get() = vocabulary
    val tinaiOrThemeTa: String get() = themes.firstOrNull() ?: contextTamil
    val tinaiOrThemeEn: String get() = themes.getOrNull(1) ?: contextEnglish
    val thuraiOrContextTa: String get() = contextTamil
    val thuraiOrContextEn: String get() = contextEnglish
    val contextEn: String get() = if (englishExplanation.isNotBlank()) englishExplanation else contextEnglish
    val sourceCitationTa: String get() = source
    val relatedPoemIds: List<String> get() = relatedItemIds
    val workTitleTa: String get() = workTitleTamil
    val workTitleEn: String get() = workTitleEnglish
    val poetTa: String get() = poetTamil
    val poetEn: String get() = poetEnglish
    val eraTa: String get() = eraTamil
    val eraEn: String get() = eraEnglish
    val meterTa: String get() = meterTamil
    val meterEn: String get() = meterEnglish
    val isVerified: Boolean get() = contentStatus == ContentStatus.VERIFIED
}

// Typealias for full compatibility
typealias PoemItem = LiteraryItem

// ==========================================
// 6. VALIDATION & INGESTION DATA STRUCTURES
// ==========================================
data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String> = emptyList(),
    val warnings: List<String> = emptyList()
)

data class IngestionReport(
    val worksProcessed: Int = 0,
    val worksValid: Int = 0,
    val itemsProcessed: Int = 0,
    val itemsValid: Int = 0,
    val authorsProcessed: Int = 0,
    val sourcesProcessed: Int = 0,
    val errors: List<String> = emptyList()
)

object LiteratureDataValidator {

    fun validateWork(work: LiteraryWork, existingWorkIds: Set<String> = emptySet(), isUpdate: Boolean = false): ValidationResult {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        if (work.id.isBlank()) {
            errors.add("Work ID cannot be blank.")
        } else if (!isUpdate && existingWorkIds.contains(work.id)) {
            errors.add("Duplicate Work ID: '${work.id}' already exists in database.")
        }

        if (work.titleTamil.isBlank()) {
            errors.add("Work Tamil title (titleTamil) is required and cannot be blank.")
        }

        if (work.category.isBlank()) {
            errors.add("Work category is required.")
        }

        if (!ContentStatus.isValid(work.contentStatus)) {
            errors.add("Invalid content status '${work.contentStatus}'. Must be one of: verified, placeholder, unavailable.")
        }

        if (work.contentStatus == ContentStatus.VERIFIED && work.source.isBlank()) {
            warnings.add("Verified work '${work.id}' has an empty source citation.")
        }

        return ValidationResult(isValid = errors.isEmpty(), errors = errors, warnings = warnings)
    }

    fun validateItem(
        item: LiteraryItem,
        validWorkIds: Set<String>,
        existingItemIds: Set<String> = emptySet(),
        isUpdate: Boolean = false
    ): ValidationResult {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        if (item.id.isBlank()) {
            errors.add("Item ID cannot be blank.")
        } else if (!isUpdate && existingItemIds.contains(item.id)) {
            errors.add("Duplicate Item ID: '${item.id}' already exists in database.")
        }

        if (item.workId.isBlank()) {
            errors.add("Item workId is required.")
        } else if (validWorkIds.isNotEmpty() && !validWorkIds.contains(item.workId)) {
            errors.add("Item references unknown workId '${item.workId}'.")
        }

        if (item.titleTamil.isBlank()) {
            errors.add("Item Tamil title (titleTamil) is required.")
        }

        if (item.originalTamil.isEmpty() || item.originalTamil.all { it.isBlank() }) {
            errors.add("Item original Tamil lines (originalTamil) cannot be empty.")
        }

        if (!ContentStatus.isValid(item.contentStatus)) {
            errors.add("Invalid content status '${item.contentStatus}'. Must be one of: verified, placeholder, unavailable.")
        }

        if (item.contentStatus == ContentStatus.VERIFIED) {
            if (item.source.isBlank()) {
                errors.add("Verified literary item '${item.id}' MUST have a valid source citation.")
            }
            if (item.simpleTamilMeaning.isBlank() && item.englishMeaning.isBlank()) {
                warnings.add("Verified item '${item.id}' has no Tamil or English meaning.")
            }
        }

        return ValidationResult(isValid = errors.isEmpty(), errors = errors, warnings = warnings)
    }
}

// ==========================================
// 7. TAXONOMY TREE & CATEGORIES
// ==========================================
enum class TreeNodeType {
    ROOT,
    BRANCH,
    SUB_BRANCH,
    WORK
}

data class LiteratureTreeNode(
    val id: String,
    val titleTa: String,
    val titleEn: String,
    val descriptionTa: String = "",
    val descriptionEn: String = "",
    val nodeType: TreeNodeType,
    val workId: String? = null,
    val categoryId: String? = null,
    val countInfoTa: String = "",
    val countInfoEn: String = "",
    val iconName: String = "auto_stories",
    val colorHex: Long = 0xFF8B1E2B,
    val children: List<LiteratureTreeNode> = emptyList()
)

data class LiteraryCategory(
    val id: String,
    val titleTa: String,
    val titleEn: String,
    val descriptionTa: String,
    val descriptionEn: String,
    val iconName: String,
    val colorHex: Long,
    val worksCount: Int,
    val poemsCount: Int
)

data class PoemQuizQuestion(
    val questionTa: String,
    val questionEn: String,
    val optionsTa: List<String>,
    val correctIndex: Int,
    val explanationTa: String,
    val optionsEn: List<String> = emptyList(),
    val explanationEn: String = ""
)

data class SavedWord(
    val word: String,
    val meaningTa: String,
    val meaningEn: String,
    val sourcePoemTitle: String,
    val poemId: String,
    val dateAdded: Long = System.currentTimeMillis()
)

data class Badge(
    val id: String,
    val titleTa: String,
    val titleEn: String,
    val descriptionTa: String,
    val descriptionEn: String = "",
    val icon: String,
    val isUnlocked: Boolean = false,
    val progress: Float = 0f,
    val xpReward: Int = 50
)


