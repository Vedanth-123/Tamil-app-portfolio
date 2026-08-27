package com.example.data.repository

import com.example.data.model.GrammarCategory
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarLesson
import com.example.data.model.GrammarMistake
import com.example.data.model.GrammarPracticeQuestion
import com.example.data.model.GrammarQuizQuestion
import com.example.data.model.GrammarRule
import com.example.data.model.GrammarToken
import com.example.data.model.GrammarWordAnalysis
import com.example.data.model.PoemGrammarAnalysis

class TamilGrammarRepository {

    val categories: List<GrammarCategory> = listOf(
        GrammarCategory(
            id = "ezhuthiyal",
            orderNumber = 1,
            titleTa = "எழுத்தியல்",
            titleEn = "Tamil Letters",
            transliteration = "Ezhuthiyal",
            descriptionTa = "உயிர், மெய், உயிர்மெய் மற்றும் ஆய்த எழுத்துகளின் இலக்கணம்.",
            descriptionEn = "Vowels, consonants, vowel-consonants, and special Tamil letters.",
            iconName = "spellcheck",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "solliyal",
            orderNumber = 2,
            titleTa = "சொல்லியல்",
            titleEn = "Word Formation",
            transliteration = "Solliyal",
            descriptionTa = "சொல்லின் இலக்கணம் மற்றும் நால்வகைச் சொற்களின் பொது அறிமுகம்.",
            descriptionEn = "Fundamentals of word types: Noun, Verb, Adjective, and Particle.",
            iconName = "text_fields",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "thodariyal",
            orderNumber = 3,
            titleTa = "தொடரியல்",
            titleEn = "Sentence Structure",
            transliteration = "Thodariyal",
            descriptionTa = "எழுவாய், பயனிலை, செயப்படுபொருள் அமைப்புகள்.",
            descriptionEn = "Subject, Predicate, and Object syntax in Tamil sentences.",
            iconName = "segment",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "noun",
            orderNumber = 4,
            titleTa = "பெயர்ச்சொல்",
            titleEn = "Nouns",
            transliteration = "Peyarchol",
            descriptionTa = "பொருள்பெயர், இடப்பெயர், காலப்பெயர் உள்ளிட்ட அறுவகைப் பெயர்கள்.",
            descriptionEn = "The six categories of Tamil nouns (Thing, Place, Time, Limb, Quality, Action).",
            iconName = "badge",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "verb",
            orderNumber = 5,
            titleTa = "வினைச்சொல்",
            titleEn = "Verbs",
            transliteration = "Vinaichol",
            descriptionTa = "ஒரு செயலைக் குறிக்கும் சொற்கள் மற்றும் வினைமுற்று வகைகள்.",
            descriptionEn = "Words describing actions and occurrences (Finite & Infinite verbs).",
            iconName = "directions_run",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "adjective",
            orderNumber = 6,
            titleTa = "உரிச்சொல்",
            titleEn = "Adjectives & Qualifiers",
            transliteration = "Urichol",
            descriptionTa = "பெயர், வினைகளின் பண்பை மிகுதிப்படுத்த அல்லது சிறப்பிக்க வரும் சொற்கள்.",
            descriptionEn = "Intensifiers and qualifying words that enrich nouns and verbs.",
            iconName = "auto_awesome",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "pronoun",
            orderNumber = 7,
            titleTa = "சுட்டுப்பெயர்",
            titleEn = "Pronouns",
            transliteration = "Suttuppeyar",
            descriptionTa = "அவன், அவள், அது, நான், நீங்கள் போன்ற மாற்றுப் பெயர்கள்.",
            descriptionEn = "Demonstrative, personal, and replacement pronouns in Tamil.",
            iconName = "person",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "case_markers",
            orderNumber = 8,
            titleTa = "வேற்றுமை உருபுகள்",
            titleEn = "Case Markers",
            transliteration = "Vēṟṟumai Urubugaḷ",
            descriptionTa = "ஐ, ஆல், கு, இன், அது, கண் ஆகிய 8 வேற்றுமை உருபுகள்.",
            descriptionEn = "The 8 Tamil grammatical cases and inflectional suffixes.",
            iconName = "join_inner",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "tenses",
            orderNumber = 9,
            titleTa = "காலங்கள்",
            titleEn = "Tenses",
            transliteration = "Kālangaḷ",
            descriptionTa = "இறந்தகாலம், நிகழ்காலம், எதிர்காலம் உணர்த்தும் இடைநிலைகள்.",
            descriptionEn = "Past, Present, and Future tense markers and inflections.",
            iconName = "schedule",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "number_gender_person",
            orderNumber = 10,
            titleTa = "எண், பால், இடம்",
            titleEn = "Number, Gender and Person",
            transliteration = "Eṇ, Pāl, Iḍam",
            descriptionTa = "ஒருமை-பன்மை, ஐம்பால் பாகுபாடு, தன்மை-முன்னிலை-படர்க்கை.",
            descriptionEn = "Singular/Plural, 5 Genders, and 1st/2nd/3rd Person.",
            iconName = "group",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "punarchi",
            orderNumber = 11,
            titleTa = "புணர்ச்சி",
            titleEn = "Word Joining",
            transliteration = "Puṇarchi",
            descriptionTa = "நிலைமொழியும் வருமொழியும் இணையும் இயல்பு மற்றும் விகாரப் புணர்ச்சி.",
            descriptionEn = "Sandhi rules for joining adjacent words seamlessly.",
            iconName = "link",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "sentence_construction",
            orderNumber = 12,
            titleTa = "வாக்கிய அமைப்பு",
            titleEn = "Sentence Construction",
            transliteration = "Vākkiya Amaippu",
            descriptionTa = "தன்வினை, பிறவினை, செய்வினை, செயப்பாட்டுவினை வாக்கியங்கள்.",
            descriptionEn = "Active, Passive, Direct, and Indirect sentence structures.",
            iconName = "architecture",
            lessonCount = 1,
            contentStatus = "verified"
        ),
        GrammarCategory(
            id = "literary_tamil",
            orderNumber = 13,
            titleTa = "இலக்கியத் தமிழ்",
            titleEn = "Literary Tamil",
            transliteration = "Ilakkiya Thamizh",
            descriptionTa = "செய்யுள் இலக்கணம், அசை, சீர், தொடை நயங்கள்.",
            descriptionEn = "Classical poetic meters, feet, rhymes, and alliterations.",
            iconName = "menu_book",
            lessonCount = 1,
            contentStatus = "verified"
        )
    )

    val lessons: List<GrammarLesson> = listOf(
        // 1. Ezhuthiyal
        GrammarLesson(
            id = "lesson_ezhuthiyal",
            categoryId = "ezhuthiyal",
            order = 1,
            titleTa = "தமிழ் எழுத்துகள் அறிமுகம்",
            titleEn = "Introduction to Tamil Letters",
            icon = "spellcheck",
            simpleExplanationTa = "தமிழ் மொழியில் மொத்தம் 247 எழுத்துகள் உள்ளன. அவை உயிர் எழுத்துகள் (12), மெய் எழுத்துகள் (18), உயிர்மெய் எழுத்துகள் (216), மற்றும் ஆய்த எழுத்து (1) ஆகும்.",
            simpleExplanationEn = "Tamil has 247 letters in total: 12 Vowels (Uyir), 18 Consonants (Mei), 216 Vowel-Consonants (Uyirmei), and 1 Special letter (Aaytham).",
            detailedExplanationTa = "உயிரெழுத்துகள் குறில் (அ, இ, உ, எ, ஒ) மற்றும் நெடில் (ஆ, ஈ, ஊ, ஏ, ஐ, ஓ, ஔ) என இரு வகைப்படும். மெய்யெழுத்துகள் வல்லினம் (க, ச, ட, த, ப, ற), மெல்லினம் (ங, ஞ, ண, ந, ம, ன), இடையினம் (ய, ர, ல, வ, ழ, ள) என மூன்று வகைப்படும்.",
            detailedExplanationEn = "Vowels are classified into Short (Kuril - 1 matra) and Long (Nedil - 2 matras). Consonants are grouped into Hard (Vallinam), Soft (Mellinam), and Medial (Idaiyinam).",
            examples = listOf(
                GrammarExample(
                    tamil = "அம்மா (அ + ம் + மா)",
                    english = "Mother (Amma)",
                    breakdown = listOf(
                        GrammarToken("அ", "உயிர் எழுத்து (குறில்)", "Vowel (Short)"),
                        GrammarToken("ம்", "மெய் எழுத்து (மெல்லினம்)", "Consonant (Soft)"),
                        GrammarToken("மா", "உயிர்மெய் எழுத்து (நெடில்)", "Vowel-Consonant (Long)")
                    ),
                    explanationTa = "உயிர், மெய், உயிர்மெய் எழுத்துகள் இணைந்து சொல் உருவாகிறது.",
                    explanationEn = "Words are formed by joining vowels, consonants, and vowel-consonants."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "மாத்திரை அளவு",
                    titleEn = "Matra (Duration)",
                    descTa = "குறில் எழுத்துக்கு 1 மாத்திரை, நெடில் எழுத்துக்கு 2 மாத்திரை, மெய் மற்றும் ஆய்த எழுத்துக்கு 1/2 மாத்திரை.",
                    descEn = "Short vowel: 1 unit, Long vowel: 2 units, Consonant & Aaytham: 1/2 unit."
                )
            ),
            commonMistakes = listOf(
                GrammarMistake(
                    incorrectTa = "அன்பு (நெடிலாக ஒலித்தல்)",
                    correctTa = "அன்பு (1 மாத்திரை அளவில் குறிலாக உச்சரிக்க வேண்டும்)",
                    explanationTa = "'அ' குறில் எழுத்து என்பதால் நீட்டி ஒலிக்கக் கூடாது.",
                    explanationEn = "'A' is short and should not be prolonged as 'Aa'."
                )
            ),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_ezh_1",
                    questionTa = "கீழ்கண்டவற்றில் மெல்லின மெய் எழுத்து எது?",
                    questionEn = "Which of the following is a soft consonant (Mellinam)?",
                    optionsTa = listOf("க்", "ம்", "த்", "ப்"),
                    optionsEn = listOf("k", "m", "th", "p"),
                    correctIndex = 1,
                    explanationTa = "ங, ஞ, ண, ந, ம, ன ஆகியவை மெல்லின மெய்கள்.",
                    explanationEn = "M (ம்) is a soft nasal consonant (Mellinam)."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_ezh_1",
                    questionTa = "தமிழ் மொழியில் உள்ள மொத்த உயிர் எழுத்துகளின் எண்ணிக்கை எத்தனை?",
                    questionEn = "What is the total count of Tamil vowels (Uyir)?",
                    optionsTa = listOf("10", "12", "18", "216"),
                    optionsEn = listOf("10", "12", "18", "216"),
                    correctIndex = 1,
                    explanationTa = "அ முதல் ஔ வரை 12 உயிர் எழுத்துகள் உள்ளன.",
                    explanationEn = "There are 12 vowels in Tamil from 'அ' to 'ஔ'."
                ),
                GrammarQuizQuestion(
                    id = "q_ezh_2",
                    questionTa = "ஆய்த எழுத்தின் மாத்திரை அளவு என்ன?",
                    questionEn = "What is the timing/duration (Matra) of the Aaytham letter (ஃ)?",
                    optionsTa = listOf("1/2 மாத்திரை", "1 மாத்திரை", "2 மாத்திரை", "3 மாத்திரை"),
                    optionsEn = listOf("1/2 matra", "1 matra", "2 matras", "3 matras"),
                    correctIndex = 0,
                    explanationTa = "மெய் மற்றும் ஆய்த எழுத்துகள் அரை (1/2) மாத்திரை பெறும்.",
                    explanationEn = "Aaytham and consonants take half (1/2) matra."
                ),
                GrammarQuizQuestion(
                    id = "q_ezh_3",
                    questionTa = "கீழ்கண்டவற்றில் நெடில் உயிர் எழுத்து எது?",
                    questionEn = "Which of the following is a long vowel (Nedil)?",
                    optionsTa = listOf("இ", "உ", "ஆ", "எ"),
                    optionsEn = listOf("I (இ)", "U (உ)", "Aa (ஆ)", "E (எ)"),
                    correctIndex = 2,
                    explanationTa = "'ஆ' இரண்டு மாத்திரை ஒலிக்கும் நெடில் எழுத்து.",
                    explanationEn = "'Aa' is a long vowel taking 2 matras."
                ),
                GrammarQuizQuestion(
                    id = "q_ezh_4",
                    questionTa = "உயிர்மெய் எழுத்துகள் மொத்தம் எத்தனை?",
                    questionEn = "How many total vowel-consonant letters (Uyirmei) are in Tamil?",
                    optionsTa = listOf("18", "12", "216", "247"),
                    optionsEn = listOf("18", "12", "216", "247"),
                    correctIndex = 2,
                    explanationTa = "12 உயிரும் 18 மெய்யும் இணைந்து 216 உயிர்மெய் எழுத்துகள் உருவாகின்றன.",
                    explanationEn = "12 vowels × 18 consonants = 216 vowel-consonants."
                ),
                GrammarQuizQuestion(
                    id = "q_ezh_5",
                    questionTa = "'ய, ர, ல, வ, ழ, ள' ஆகிய எழுத்துகள் எவ்வகை மெய்கள்?",
                    questionEn = "Which category do 'ya, ra, la, va, zha, La' belong to?",
                    optionsTa = listOf("வல்லினம்", "மெல்லினம்", "இடையினம்", "ஆய்தம்"),
                    optionsEn = listOf("Vallinam (Hard)", "Mellinam (Soft)", "Idaiyinam (Medial)", "Aaytham"),
                    correctIndex = 2,
                    explanationTa = "இவை மென்மைக்கும் வன்மைக்கும் இடைப்பட்டு ஒலிக்கும் இடையின எழுத்துகள்.",
                    explanationEn = "These 6 are medial consonants (Idaiyinam)."
                )
            ),
            contentStatus = "verified"
        ),

        // 2. Solliyal
        GrammarLesson(
            id = "lesson_solliyal",
            categoryId = "solliyal",
            order = 1,
            titleTa = "நால்வகைச் சொற்கள்",
            titleEn = "The Four Classes of Words",
            icon = "text_fields",
            simpleExplanationTa = "பொருள் தரும் ஓர் எழுத்தோ பல எழுத்துகளோ சொல் எனப்படும். தமிழில் சொற்கள் பெயர், வினை, இடை, உரி என நான்கு வகைப்படும்.",
            simpleExplanationEn = "A meaningful letter or combination of letters forms a word. In Tamil, words are classified into four main types: Noun, Verb, Particle, and Qualifier.",
            detailedExplanationTa = "1. பெயர்ச்சொல் (Noun) - ஒன்றன் பெயரைக் குறிப்பது.\n2. வினைச்சொல் (Verb) - ஒரு செயலைக் குறிப்பது.\n3. இடைச்சொல் (Particle) - தனித்து வராமல் பெயரையோ வினையையோ சார்ந்து வருவது.\n4. உரிச்சொல் (Adjective/Qualifier) - பெயரையும் வினையையும் சிறப்பிக்க வருவது.",
            detailedExplanationEn = "1. Noun (Peyar): Names of entities.\n2. Verb (Vinai): Actions & events.\n3. Particle (Idai): Dependent grammatical words/connectives.\n4. Qualifier (Uri): Modifiers and intensifiers.",
            examples = listOf(
                GrammarExample(
                    tamil = "மாமழை போற்றுதும்",
                    english = "We praise the great rain.",
                    breakdown = listOf(
                        GrammarToken("மா", "உரிச்சொல் (பெரிய/மிகுதி)", "Qualifier (Great/Abundant)"),
                        GrammarToken("மழை", "பெயர்ச்சொல்", "Noun (Rain)"),
                        GrammarToken("போற்றுதும்", "வினைச்சொல் (வினைமுற்று)", "Verb (We praise)")
                    ),
                    explanationTa = "இங்கு 'மா' என்பது மழையின் பெருமையை உணர்த்தும் உரிச்சொல்.",
                    explanationEn = "'Maa' intensifies the noun 'rain'."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "சொல்லின் தகுதி",
                    titleEn = "Validity of a Word",
                    descTa = "எழுத்துகள் சேர்ந்தாலும் பொருள் தராவிட்டால் அது சொல் ஆகாது.",
                    descEn = "Letters joined together must convey clear meaning to be considered a word."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_sol_1",
                    questionTa = "கீழ்கண்டவற்றில் 'இடைச்சொல்' எது?",
                    questionEn = "Which of the following is a particle (Idaichol)?",
                    optionsTa = listOf("கண்ணன்", "ஓடினான்", "மற்றும்", "மாநகர்"),
                    optionsEn = listOf("Kannan (Noun)", "Ran (Verb)", "Matrum (And)", "Maanagar (Great City)"),
                    correctIndex = 2,
                    explanationTa = "'மற்றும்' என்பது இரு சொற்களை இணைக்க வரும் இடைச்சொல்.",
                    explanationEn = "'Matrum' (and) is a connective particle."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_sol_1",
                    questionTa = "தமிழில் சொற்கள் எத்தனை வகைப்படும்?",
                    questionEn = "How many primary classes of words are there in Tamil?",
                    optionsTa = listOf("இரண்டு", "மூன்று", "நான்கு", "ஐந்து"),
                    optionsEn = listOf("2", "3", "4", "5"),
                    correctIndex = 2,
                    explanationTa = "பெயர், வினை, இடை, உரி என நான்கு வகைப்படும்.",
                    explanationEn = "There are 4 main word classes: Noun, Verb, Particle, and Qualifier."
                ),
                GrammarQuizQuestion(
                    id = "q_sol_2",
                    questionTa = "ஒரு செயலைக் குறிக்கும் சொல் எது?",
                    questionEn = "Which word class denotes an action?",
                    optionsTa = listOf("பெயர்ச்சொல்", "வினைச்சொல்", "இடைச்சொல்", "உரிச்சொல்"),
                    optionsEn = listOf("Noun", "Verb", "Particle", "Qualifier"),
                    correctIndex = 1,
                    explanationTa = "செயலை அல்லது இயக்கத்தைக் குறிப்பது வினைச்சொல்.",
                    explanationEn = "Action words are verbs (Vinaichol)."
                ),
                GrammarQuizQuestion(
                    id = "q_sol_3",
                    questionTa = "'சாலப் பேசினான்' என்பதில் 'சால' என்பது எவ்வகைச் சொல்?",
                    questionEn = "In 'Saala pesinaan', what type of word is 'Saala'?",
                    optionsTa = listOf("பெயர்ச்சொல்", "வினைச்சொல்", "உரிச்சொல்", "சுட்டுப்பெயர்"),
                    optionsEn = listOf("Noun", "Verb", "Qualifier (Urichol)", "Pronoun"),
                    correctIndex = 2,
                    explanationTa = "'சால' என்பது மிகுதியைக் குறிக்கும் உரிச்சொல்.",
                    explanationEn = "'Saala' is an intensifier qualifier (Urichol)."
                ),
                GrammarQuizQuestion(
                    id = "q_sol_4",
                    questionTa = "தனித்து இயங்கும் ஆற்றல் இல்லாத சொல் எது?",
                    questionEn = "Which word type cannot function independently without a noun or verb?",
                    optionsTa = listOf("பெயர்ச்சொல்", "வினைச்சொல்", "இடைச்சொல்", "பொருள்பெயர்"),
                    optionsEn = listOf("Noun", "Verb", "Particle (Idaichol)", "Entity Noun"),
                    correctIndex = 2,
                    explanationTa = "இடைச்சொல் தனித்து வாராது; பெயரையோ வினையையோ சார்ந்து வரும்.",
                    explanationEn = "Particles rely on nouns or verbs to complete their function."
                ),
                GrammarQuizQuestion(
                    id = "q_sol_5",
                    questionTa = "கீழ்கண்டவற்றில் பெயர்ச்சொல் எது?",
                    questionEn = "Which of the following is a Noun?",
                    optionsTa = listOf("பாடினான்", "தாமரை", "மெதுவாக", "உம்"),
                    optionsEn = listOf("Sang", "Lotus (Thamari)", "Slowly", "Um"),
                    correctIndex = 1,
                    explanationTa = "'தாமரை' மலரைக் குறிக்கும் பொருள் பெயர்ச்சொல்.",
                    explanationEn = "'Thamari' (Lotus) is a noun."
                )
            ),
            contentStatus = "verified"
        ),

        // 3. Thodariyal (Sentence Structure)
        GrammarLesson(
            id = "lesson_thodariyal",
            categoryId = "thodariyal",
            order = 1,
            titleTa = "தொடர் மற்றும் வாக்கிய அமைப்பு",
            titleEn = "Sentence Order: Subject, Object & Predicate",
            icon = "segment",
            simpleExplanationTa = "பல சொற்கள் தொடர்ந்து நின்று பொருள் தருவது சொற்றொடர் அல்லது வாக்கியம் எனப்படும். தமிழ் வாக்கியத்தில் பொதுவாக எழுவாய் (Subject), செயப்படுபொருள் (Object), பயனிலை (Predicate) என்ற வரிசையில் அமையும்.",
            simpleExplanationEn = "A sentence is formed by connected words conveying complete sense. In Tamil, the standard word order is Subject - Object - Predicate (SOV).",
            detailedExplanationTa = "1. எழுவாய் (Subject) - வாக்கியத்தில் செயலைச் செய்பவர் அல்லது முதன்மைப் பொருள்.\n2. செயப்படுபொருள் (Object) - எழுவாய் செய்யும் செயலால் பயன்பெறும் அல்லது விளைவை ஏற்கும் பொருள்.\n3. பயனிலை (Predicate) - வாக்கியத்தை முடிக்கும் வினைச்சொல் அல்லது முடிக்கும் சொல்.",
            detailedExplanationEn = "Subject performs the action; Object receives the action; Predicate completes the statement, typically at the end.",
            examples = listOf(
                GrammarExample(
                    tamil = "பாரதி கவிதை எழுதினான்.",
                    english = "Bharathi wrote a poem.",
                    breakdown = listOf(
                        GrammarToken("பாரதி", "எழுவாய் (Subject)", "Subject"),
                        GrammarToken("கவிதை", "செயப்படுபொருள் (Object)", "Object"),
                        GrammarToken("எழுதினான்", "பயனிலை (Predicate)", "Predicate")
                    ),
                    explanationTa = "பாரதி (செய்தவர்) → கவிதை (பொருள்) → எழுதினான் (செயல் முடிவு).",
                    explanationEn = "Bharathi (Subject) + Poem (Object) + Wrote (Predicate)."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "பயனிலை முடிவு",
                    titleEn = "Predicate Placement",
                    descTa = "தமிழ் வாக்கியங்களில் பயனிலை வழக்கமாக வாக்கியத்தின் இறுதியில் வரும்.",
                    descEn = "In standard Tamil grammar, the verb/predicate typically closes the sentence."
                )
            ),
            commonMistakes = listOf(
                GrammarMistake(
                    incorrectTa = "எழுதினான் பாரதி கவிதை (வழக்கு)",
                    correctTa = "பாரதி கவிதை எழுதினான் (இலக்கண முறை)",
                    explanationTa = "கவிதைகளில் சொல் வரிசை மாறினாலும் உரைநடையில் எழுவாய்-பயனிலை முறை காக்கப்பட வேண்டும்.",
                    explanationEn = "In prose, maintain Subject-Object-Predicate order for clarity."
                )
            ),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_thod_1",
                    questionTa = "'கயல்விழி பாடல் பாடினாள்' — இதில் செயப்படுபொருள் எது?",
                    questionEn = "In 'Kayalvizhi paadal paadinaal', what is the Object?",
                    optionsTa = listOf("கயல்விழி", "பாடல்", "பாடினாள்", "இல்லை"),
                    optionsEn = listOf("Kayalvizhi", "Paadal (Song)", "Paadinaal", "None"),
                    correctIndex = 1,
                    explanationTa = "பாடல் என்பது கயல்விழி பாடிய செயப்படுபொருள்.",
                    explanationEn = "'Paadal' (song) is the object of singing."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_thod_1",
                    questionTa = "வாக்கியத்தில் செயலைச் செய்பவரை என்னவென்று அழைப்போம்?",
                    questionEn = "What is the performer of the action called in a sentence?",
                    optionsTa = listOf("பயனிலை", "எழுவாய்", "செயப்படுபொருள்", "உரிச்சொல்"),
                    optionsEn = listOf("Predicate", "Subject (Ezhuvai)", "Object", "Qualifier"),
                    correctIndex = 1,
                    explanationTa = "செயலைச் செய்பவர் எழுவாய் (Subject) ஆவார்.",
                    explanationEn = "The doer of an action is the Subject (Ezhuvai)."
                ),
                GrammarQuizQuestion(
                    id = "q_thod_2",
                    questionTa = "தமிழ் வாக்கிய அமைப்பின் இயல்பான வரிசை எது?",
                    questionEn = "What is the natural order of a Tamil sentence?",
                    optionsTa = listOf("பயனிலை - எழுவாய் - பொருள்", "எழுவாய் - செயப்படுபொருள் - பயனிலை", "பொருள் - பயனிலை - எழுவாய்", "பயனிலை - பொருள் - எழுவாய்"),
                    optionsEn = listOf("VSO", "SOV (Subject - Object - Verb)", "OSV", "VOS"),
                    correctIndex = 1,
                    explanationTa = "எழுவாய் → செயப்படுபொருள் → பயனிலை என்பதே முறை.",
                    explanationEn = "Subject → Object → Predicate (SOV)."
                ),
                GrammarQuizQuestion(
                    id = "q_thod_3",
                    questionTa = "'மழை பெய்தது' — இதில் எழுவாய் எது?",
                    questionEn = "In 'Mazhai peithathu' (Rain fell), what is the subject?",
                    optionsTa = listOf("மழை", "பெய்தது", "வானம்", "இல்லை"),
                    optionsEn = listOf("Rain (Mazhai)", "Fell", "Sky", "None"),
                    correctIndex = 0,
                    explanationTa = "'மழை' என்பது செயலைச் செய்த முதன்மை எழுவாய்.",
                    explanationEn = "'Mazhai' (Rain) is the Subject."
                ),
                GrammarQuizQuestion(
                    id = "q_thod_4",
                    questionTa = "வாக்கியத்தை நிறைவு செய்யும் சொல் பொதுவாக எது?",
                    questionEn = "Which component generally concludes a sentence?",
                    optionsTa = listOf("எழுவாய்", "பயனிலை", "சுட்டுப்பெயர்", "உரிச்சொல்"),
                    optionsEn = listOf("Subject", "Predicate (Payanilai)", "Pronoun", "Qualifier"),
                    correctIndex = 1,
                    explanationTa = "வாக்கியத்தின் பயன் நிலைத்து முடியும் இடம் பயனிலை.",
                    explanationEn = "The predicate finishes the statement."
                ),
                GrammarQuizQuestion(
                    id = "q_thod_5",
                    questionTa = "'மாணவர்கள் பாடம் படித்தனர்' — இதில் பயனிலை எது?",
                    questionEn = "In 'Maanavargal paadam padithanar', what is the predicate?",
                    optionsTa = listOf("மாணவர்கள்", "பாடம்", "படித்தனர்", "எல்லாம்"),
                    optionsEn = listOf("Students", "Lesson", "Padithanar (Studied)", "All"),
                    correctIndex = 2,
                    explanationTa = "'படித்தனர்' என்பது வினைமுற்றுப் பயனிலையாகும்.",
                    explanationEn = "'Padithanar' (studied) is the predicate."
                )
            ),
            contentStatus = "verified"
        ),

        // 4. Peyarchol (Nouns)
        GrammarLesson(
            id = "lesson_noun",
            categoryId = "noun",
            order = 1,
            titleTa = "அறுவகைப் பெயர்ச்சொற்கள்",
            titleEn = "The Six Categories of Tamil Nouns",
            icon = "badge",
            simpleExplanationTa = "ஒரு பொருளின், இடத்தின், காலத்தின், உறுப்பின், குணத்தின் அல்லது தொழிலின் பெயரை உணர்த்தும் சொல் பெயர்ச்சொல் எனப்படும்.",
            simpleExplanationEn = "A noun is a naming word representing a thing, place, time, part/organ, quality, or action.",
            detailedExplanationTa = "1. பொருட்பெயர் (Thing/Entity): மரம், புத்தகம்\n2. இடப்பெயர் (Place): மதுரை, பள்ளி\n3. காலப்பெயர் (Time): காலை, சித்திரை\n4. சினைப்பெயர் (Part/Limb): கண், இலை, கை\n5. பண்புப்பெயர் (Quality): நன்மை, செம்மை, வட்டம்\n6. தொழிற்பெயர் (Action/Activity): படித்தல், ஓட்டம்",
            detailedExplanationEn = "1. Entity (Porutpeyar)\n2. Place (Idappeyar)\n3. Time (Kaalappeyar)\n4. Part/Organ (Sinaippeyar)\n5. Quality (Panpuppeyar)\n6. Activity/Verbal Noun (Thozhirpeyar)",
            examples = listOf(
                GrammarExample(
                    tamil = "கண்ணன் சோலையில் மரத்தின் கிளையை வெட்டினான்.",
                    english = "Kannan cut the branch of the tree in the garden.",
                    breakdown = listOf(
                        GrammarToken("கண்ணன்", "பொருட்பெயர் (ஆள்)", "Entity Noun"),
                        GrammarToken("சோலையில்", "இடப்பெயர்", "Place Noun"),
                        GrammarToken("கிளையை", "சினைப்பெயர் (உறுப்பு)", "Part/Limb Noun"),
                        GrammarToken("வெட்டினான்", "வினைச்சொல்", "Verb")
                    ),
                    explanationTa = "ஒரே வாக்கியத்தில் பலவகைப் பெயர்ச்சொற்கள் இணைந்துள்ளன.",
                    explanationEn = "Multiple noun classes functioning seamlessly in a sentence."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "தொழிற்பெயர் விகுதி",
                    titleEn = "Verbal Noun Suffixes",
                    descTa = "தல், அல், அம், ஐ, கை முதலிய விகுதிகள் தொழிற்பெயர்களில் வரும் (எ.கா: ஆடுதல், பாடுதல்).",
                    descEn = "-thal, -al, -am, -kai suffixes form verbal action nouns."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_noun_1",
                    questionTa = "'செம்மை' என்பது எவ்வகைப் பெயர்ச்சொல்?",
                    questionEn = "'Semmai' (Redness/Fairness) belongs to which noun category?",
                    optionsTa = listOf("பொருட்பெயர்", "இடப்பெயர்", "பண்புப்பெயர்", "சினைப்பெயர்"),
                    optionsEn = listOf("Entity", "Place", "Quality (Panpuppeyar)", "Part"),
                    correctIndex = 2,
                    explanationTa = "செம்மை என்பது வண்ணத்தையும் குணத்தையும் குறிக்கும் பண்புப்பெயர்.",
                    explanationEn = "It describes color/virtue quality (Panpuppeyar)."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_noun_1",
                    questionTa = "பெயர்ச்சொற்கள் எத்தனை வகைப்படும்?",
                    questionEn = "How many major classifications of Tamil nouns are there?",
                    optionsTa = listOf("4", "5", "6", "8"),
                    optionsEn = listOf("4", "5", "6", "8"),
                    correctIndex = 2,
                    explanationTa = "பொருள், இடம், காலம், சினை, குணம்/பண்பு, தொழில் என 6 வகைப்படும்.",
                    explanationEn = "There are 6 major types of nouns."
                ),
                GrammarQuizQuestion(
                    id = "q_noun_2",
                    questionTa = "'கண்', 'கை', 'இலை' ஆகியவை எவ்வகைப் பெயர்ச்சொற்கள்?",
                    questionEn = "What type of nouns are 'eye', 'hand', and 'leaf'?",
                    optionsTa = listOf("பொருட்பெயர்", "சினைப்பெயர்", "காலப்பெயர்", "பண்புப்பெயர்"),
                    optionsEn = listOf("Entity", "Part/Organ (Sinaippeyar)", "Time", "Quality"),
                    correctIndex = 1,
                    explanationTa = "ஒரு முழுப்பொருளின் உறுப்பைக் குறிப்பது சினைப்பெயர்.",
                    explanationEn = "Components/limbs are called Sinaippeyar."
                ),
                GrammarQuizQuestion(
                    id = "q_noun_3",
                    questionTa = "'மாலை', 'சித்திரை' என்பவை எவ்வகைப் பெயர்ச்சொற்கள்?",
                    questionEn = "Which noun category do 'Evening' and 'Chithirai' represent?",
                    optionsTa = listOf("இடப்பெயர்", "காலப்பெயர்", "தொழிற்பெயர்", "பண்புப்பெயர்"),
                    optionsEn = listOf("Place", "Time (Kaalappeyar)", "Action", "Quality"),
                    correctIndex = 1,
                    explanationTa = "பொழுதையும் பருவத்தையும் குறிப்பதால் காலப்பெயர்.",
                    explanationEn = "They denote time and season (Kaalappeyar)."
                ),
                GrammarQuizQuestion(
                    id = "q_noun_4",
                    questionTa = "கீழ்கண்டவற்றில் தொழிற்பெயர் எது?",
                    questionEn = "Which of the following is a Verbal Noun (Thozhirpeyar)?",
                    optionsTa = listOf("படித்தான்", "படித்தல்", "புத்தகம்", "பள்ளி"),
                    optionsEn = listOf("Read (Verb)", "Reading / Padithal", "Book", "School"),
                    correctIndex = 1,
                    explanationTa = "'படித்தல்' தொழிலை உணர்த்தும் பெயர்ச்சொல்.",
                    explanationEn = "'Padithal' (Reading) is a verbal noun."
                ),
                GrammarQuizQuestion(
                    id = "q_noun_5",
                    questionTa = "'மதுரை', 'சென்னை' என்பவை எவ்வகைப் பெயர்கள்?",
                    questionEn = "What type of nouns are 'Madurai' and 'Chennai'?",
                    optionsTa = listOf("இடப்பெயர்", "பொருட்பெயர்", "காலப்பெயர்", "சினைப்பெயர்"),
                    optionsEn = listOf("Place Noun (Idappeyar)", "Entity", "Time", "Part"),
                    correctIndex = 0,
                    explanationTa = "நிலப்பகுதியையும் ஊரையும் குறிப்பதால் இடப்பெயர்.",
                    explanationEn = "They name geographical places (Idappeyar)."
                )
            ),
            contentStatus = "verified"
        ),

        // 5. Vinaichol (Verbs)
        GrammarLesson(
            id = "lesson_verb",
            categoryId = "verb",
            order = 1,
            titleTa = "வினைச்சொல் மற்றும் வினைமுற்று",
            titleEn = "Verbs & Finite Verbs",
            icon = "directions_run",
            simpleExplanationTa = "ஒரு செயலை அல்லது நிகழ்வைக் குறிக்கும் சொல் வினைச்சொல் எனப்படும். (எ.கா: செல், படி, ஓடு, பாடு). செயல் முற்றுப்பெற்றால் அது 'வினைமுற்று' எனப்படும்.",
            simpleExplanationEn = "A verb is a word that describes an action or occurrence (e.g. go, study, run, sing). When an action is completed, it is called a Finite Verb (Vinaimutru).",
            detailedExplanationTa = "வினைச்சொல் காலம் காட்டும் (இறந்தகாலம், நிகழ்காலம், எதிர்காலம்) மற்றும் பால், எண், இடம் காட்டும்.\nஎ.கா: சென்றான் (இறந்தகால ஆண் தற்காலிக முடிவு), படிக்கிறாள் (நிகழ்கால பெண்).",
            detailedExplanationEn = "Tamil verbs inflect for tense, gender, number, and person through specific medial suffixes (Idainilai) and endings (Vikuthi).",
            examples = listOf(
                GrammarExample(
                    tamil = "ரவி பள்ளிக்குச் செல்கிறான்.",
                    english = "Ravi is going to school.",
                    breakdown = listOf(
                        GrammarToken("ரவி", "பெயர்ச்சொல் (எழுவாய்)", "Subject Noun"),
                        GrammarToken("பள்ளிக்கு", "இடத்தைக் குறிக்கும் வேற்றுமை", "Dative Case (Place)"),
                        GrammarToken("செல்கிறான்", "வினைச்சொல் (நிகழ்கால வினைமுற்று)", "Present Finite Verb")
                    ),
                    explanationTa = "செல்கிறான் = செல் (பகுதி) + கிறு (நிகழ்கால இடைநிலை) + ஆன் (ஆண்பால் படர்க்கை விகுதி).",
                    explanationEn = "Go (Root) + kiru (Present tense) + aan (Masculine ending)."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "வினைச்சொல்லின் உறுப்புகள்",
                    titleEn = "Verb Components",
                    descTa = "பகுதி (Root), விகுதி (Suffix), இடைநிலை (Tense marker), சந்தி, சாரியை, விகாரம்.",
                    descEn = "Root, Suffix, Tense Inflection, Sandhi, and Augment."
                )
            ),
            commonMistakes = listOf(
                GrammarMistake(
                    incorrectTa = "அவள் வந்தான்",
                    correctTa = "அவள் வந்தாள்",
                    explanationTa = "எழுவாய் பெண்பால் என்பதால் வினைமுற்றும் பெண்பால் விகுதி (ஆள்) பெற வேண்டும்.",
                    explanationEn = "Verb ending must agree with subject gender ('Aal' for feminine)."
                )
            ),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_verb_1",
                    questionTa = "கீழ்கண்டவற்றில் வினைச்சொல் எது?",
                    questionEn = "Which of the following is a verb?",
                    optionsTa = listOf("மரம்", "ஓடுகிறான்", "வீடு", "புத்தகம்"),
                    optionsEn = listOf("Tree", "Runs (Oodugiraan)", "House", "Book"),
                    correctIndex = 1,
                    explanationTa = "'ஓடுகிறான்' என்பது ஓடும் செயலைக் குறிக்கும் வினைச்சொல்.",
                    explanationEn = "'Oodugiraan' describes the action of running."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_verb_1",
                    questionTa = "'அவன் ஓடுகிறான்' — இந்த வாக்கியத்தில் வினைச்சொல் எது?",
                    questionEn = "In 'Avan oodugiraan', what is the verb?",
                    optionsTa = listOf("அவன்", "ஓடுகிறான்", "இல்லை", "இரண்டும்"),
                    optionsEn = listOf("Avan (He)", "Oodugiraan (Runs)", "None", "Both"),
                    correctIndex = 1,
                    explanationTa = "'ஓடுகிறான்' என்பது செயலை உணர்த்தும் வினைமுற்று.",
                    explanationEn = "'Oodugiraan' (runs) is the finite verb."
                ),
                GrammarQuizQuestion(
                    id = "q_verb_2",
                    questionTa = "செயல் முழுமை அடைந்ததை உணர்த்தும் சொல் எது?",
                    questionEn = "What is a verb called that denotes a completed finite action?",
                    optionsTa = listOf("வினைமுற்று", "பெயரெச்சம்", "வினையெச்சம்", "தொழிற்பெயர்"),
                    optionsEn = listOf("Finite Verb (Vinaimutru)", "Relative Participle", "Adverbial Participle", "Verbal Noun"),
                    correctIndex = 0,
                    explanationTa = "பொருள் முற்றுப்பெற்ற வினைச்சொல் வினைமுற்று எனப்படும்.",
                    explanationEn = "A complete predicate action is a Finite Verb (Vinaimutru)."
                ),
                GrammarQuizQuestion(
                    id = "q_verb_3",
                    questionTa = "'படித்தான்' என்ற சொல்லின் பகுதி (Root) எது?",
                    questionEn = "What is the root (Paguthi) of the verb 'Padithaan'?",
                    optionsTa = listOf("படி", "படித்த", "ஆன்", "படிப்ப"),
                    optionsEn = listOf("Padi (Read)", "Paditha", "Aan", "Padippa"),
                    correctIndex = 0,
                    explanationTa = "'படி' என்பதே சொல்லின் தொடக்க வேர்ச்சொல் / பகுதி.",
                    explanationEn = "'Padi' (Study/Read) is the base root."
                ),
                GrammarQuizQuestion(
                    id = "q_verb_4",
                    questionTa = "கீழ்கண்டவற்றில் எது வினைமுற்று அல்ல?",
                    questionEn = "Which of the following is NOT a finite verb?",
                    optionsTa = listOf("வந்தான்", "பாடினாள்", "படித்து", "சென்றனர்"),
                    optionsEn = listOf("Came", "Sang", "Padithu (Having read)", "Went"),
                    correctIndex = 2,
                    explanationTa = "'படித்து' என்பது முற்றுப்பெறாத வினையெச்சம்.",
                    explanationEn = "'Padithu' is an incomplete adverbial participle."
                ),
                GrammarQuizQuestion(
                    id = "q_verb_5",
                    questionTa = "'அவர்கள் பாடினார்கள்' — இதில் 'ஆர்கள்' என்பது என்ன?",
                    questionEn = "In 'Paadinaargal', what does '-aargal' indicate?",
                    optionsTa = listOf("பகுதி", "இடைநிலை", "பலர்பால் படர்க்கை விகுதி", "சந்தி"),
                    optionsEn = listOf("Root", "Tense marker", "3rd person plural suffix", "Sandhi"),
                    correctIndex = 2,
                    explanationTa = "பலரைக் குறிக்கும் படர்க்கை விகுதி.",
                    explanationEn = "It is the 3rd person plural suffix."
                )
            ),
            contentStatus = "verified"
        ),

        // 6. Urichol (Adjectives / Qualifiers)
        GrammarLesson(
            id = "lesson_adjective",
            categoryId = "adjective",
            order = 1,
            titleTa = "உரிச்சொல் விளக்கம்",
            titleEn = "Qualifiers & Modifiers",
            icon = "auto_awesome",
            simpleExplanationTa = "பெயர்ச்சொல் மற்றும் வினைச்சொற்களின் குணத்தை அல்லது தன்மையை மிகுதிப்படுத்தி சிறப்பிக்க வரும் சொல் உரிச்சொல் எனப்படும்.",
            simpleExplanationEn = "An Urichol is a qualifying word/intensifier that enhances the innate meaning of nouns or verbs (e.g. Great, Abundant, Intense).",
            detailedExplanationTa = "உரிச்சொற்கள் செய்யுளுக்கே உரியவை. ஒரு சொல் பல பொருளுக்கு உரியதாய் வருவதும் உண்டு (எ.கா: கடி = காவல், கூர்மை, மணம், மிகுதி), பல சொல் ஒரு பொருளுக்கு உரியதாய் வருவதும் உண்டு (எ.கா: சால, உறு, தவ, நனி, கூர், கழி = மிகுதி).",
            detailedExplanationEn = "They can be polysemous (one word, multiple meanings) or synonymous (multiple words meaning 'abundance').",
            examples = listOf(
                GrammarExample(
                    tamil = "மாநகரம், சாலப் பேசினான்",
                    english = "Great Metropolis, Spoke abundantly",
                    breakdown = listOf(
                        GrammarToken("மா", "உரிச்சொல் (பெரிய)", "Great / Mega"),
                        GrammarToken("நகரம்", "பெயர்ச்சொல்", "City"),
                        GrammarToken("சால", "உரிச்சொல் (மிகுதியாக)", "Abundantly"),
                        GrammarToken("பேசினான்", "வினைச்சொல்", "Spoke")
                    ),
                    explanationTa = "மா நகரத்தின் அளவையும், சால பேச்சின் அளவையும் மிகுதிப்படுத்துகின்றன.",
                    explanationEn = "Modifiers enhancing noun and verb respectively."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "மிகுதிப் பொருள்",
                    titleEn = "Intensification",
                    descTa = "சால, உறு, தவ, நனி, கூர், கழி என்பன மிகுதி என்னும் ஒரே பொருளைத் தரும் உரிச்சொற்கள்.",
                    descEn = "These 6 words all signify 'abundance' or 'greatness'."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_adj_1",
                    questionTa = "'நனி நன்று' என்பதில் 'நனி' உணர்த்தும் பொருள் என்ன?",
                    questionEn = "In 'Nani nandru', what does 'Nani' mean?",
                    optionsTa = listOf("குறைவு", "மிகவும் / மிகுதி", "இல்லை", "மெதுவாக"),
                    optionsEn = listOf("Less", "Very / Abundantly", "None", "Slowly"),
                    correctIndex = 1,
                    explanationTa = "நனி என்பது 'மிகவும்' என்ற மிகுதிப் பொருளைத் தரும்.",
                    explanationEn = "'Nani' means very or exceedingly."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_adj_1",
                    questionTa = "பெயர், வினைகளின் பண்பை மிகுதிப்படுத்த வருவது எது?",
                    questionEn = "Which word class intensifies the attributes of nouns and verbs?",
                    optionsTa = listOf("பெயர்ச்சொல்", "உரிச்சொல்", "சுட்டுப்பெயர்", "காலப்பெயர்"),
                    optionsEn = listOf("Noun", "Qualifier (Urichol)", "Pronoun", "Time Noun"),
                    correctIndex = 1,
                    explanationTa = "உரிச்சொல் பண்பை மிகுதிப்படுத்த வரும்.",
                    explanationEn = "Urichol functions as an intensifier/modifier."
                ),
                GrammarQuizQuestion(
                    id = "q_adj_2",
                    questionTa = "'கடிநகர்' என்பதில் 'கடி' என்பது எவ்வகைச் சொல்?",
                    questionEn = "In 'Kadinagar' (Guarded city), what is 'Kadi'?",
                    optionsTa = listOf("உரிச்சொல்", "வினைச்சொல்", "இடைச்சொல்", "பெயர்ச்சொல்"),
                    optionsEn = listOf("Qualifier (Urichol)", "Verb", "Particle", "Noun"),
                    correctIndex = 0,
                    explanationTa = "'கடி' என்பது காவல் அல்லது மணம் குறிக்கும் உரிச்சொல்.",
                    explanationEn = "'Kadi' is a classical qualifier (Urichol)."
                ),
                GrammarQuizQuestion(
                    id = "q_adj_3",
                    questionTa = "கீழ்கண்டவற்றில் 'மிகுதி' என்ற பொருள் தரும் சொல் எது?",
                    questionEn = "Which of the following conveys the meaning 'abundant/great'?",
                    optionsTa = listOf("சால", "மரம்", "சென்றான்", "அவன்"),
                    optionsEn = listOf("Saala", "Maram", "Sentraan", "Avan"),
                    correctIndex = 0,
                    explanationTa = "'சால' என்பது மிகுதியைக் குறிக்கும்.",
                    explanationEn = "'Saala' signifies abundance."
                ),
                GrammarQuizQuestion(
                    id = "q_adj_4",
                    questionTa = "'தவ உயர்ந்தது' — இதில் 'தவ' எதனை உணர்த்துகிறது?",
                    questionEn = "In 'Thava uyarnthathu', what does 'Thava' signify?",
                    optionsTa = listOf("மிகவும் உயர்ந்தது", "குறைவாக உயர்ந்தது", "உயரவில்லை", "பழையது"),
                    optionsEn = listOf("Extremely tall", "Less tall", "Not tall", "Old"),
                    correctIndex = 0,
                    explanationTa = "தவ என்பது 'மிகவும்' என்னும் உரிச்சொல்.",
                    explanationEn = "'Thava' signifies extremely/very."
                ),
                GrammarQuizQuestion(
                    id = "q_adj_5",
                    questionTa = "உரிச்சொற்கள் வழக்கமாக எவ்வகைத் தமிழில் மிகுதியாகப் பயன்படுகின்றன?",
                    questionEn = "In which form of Tamil are Urichol terms most prominently utilized?",
                    optionsTa = listOf("செய்யுள் / இலக்கியத் தமிழ்", "பேச்சுத் தமிழ்", "அறிவியல் தமிழ்", "கணிப்பொறித் தமிழ்"),
                    optionsEn = listOf("Poetic / Classical Tamil", "Spoken Tamil", "Scientific Tamil", "Computer Tamil"),
                    correctIndex = 0,
                    explanationTa = "தொல்காப்பியத்தின்படி உரிச்சொல் செய்யுளுக்கு உரியது.",
                    explanationEn = "Urichol belongs natively to poetic classical Tamil."
                )
            ),
            contentStatus = "verified"
        ),

        // 7. Pronouns (சுட்டுப்பெயர்)
        GrammarLesson(
            id = "lesson_pronoun",
            categoryId = "pronoun",
            order = 1,
            titleTa = "சுட்டுப்பெயர்கள் மற்றும் மாற்றுப்பெயர்கள்",
            titleEn = "Demonstrative & Personal Pronouns",
            icon = "person",
            simpleExplanationTa = "ஒரு பொருளை அல்லது நபரைச் சுட்டிக்காட்டவும், பெயர்ச்சொல்லுக்குப் பதிலாகப் பயன்படுத்தவும் வரும் சொற்கள் சுட்டுப்பெயர்கள் / மாற்றுப்பெயர்கள் எனப்படும் (எ.கா: அவன், அவள், அது, இவை, நான், நீங்கள்).",
            simpleExplanationEn = "Pronouns point to objects/people or replace repeated nouns (e.g. He, She, It, These, I, You).",
            detailedExplanationTa = "அகச்சுட்டு (சொல்லின் உள்ளே இருப்பது, எ.கா: அவன், இவள்), புறச்சுட்டு (சொல்லின் வெளியே பிரிந்து நிற்பது, எ.கா: அப்பையன், இந்நாடு). சுட்டெழுத்துகள்: அ (சேய்மை), இ (அண்மை), உ (நடுநிலை).",
            detailedExplanationEn = "Demonstrative markers: 'A' (Distant - that), 'I' (Proximate - this), 'U' (Intermediate).",
            examples = listOf(
                GrammarExample(
                    tamil = "இவன் நல்ல மாணவன்.",
                    english = "He (near) is a good student.",
                    breakdown = listOf(
                        GrammarToken("இவன்", "அண்மைச் சுட்டுப்பெயர்", "Proximate Pronoun (He - here)"),
                        GrammarToken("நல்ல", "குறிப்புப் பெயரெச்சம்", "Adjective"),
                        GrammarToken("மாணவன்", "பெயர்ச்சொல்", "Noun")
                    ),
                    explanationTa = "'இ' அண்மையில் இருப்பவரைச் சுட்டுகிறது.",
                    explanationEn = "'I-' indicates someone nearby."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "சுட்டெழுத்துகள்",
                    titleEn = "Demonstrative Vowels",
                    descTa = "அ, இ, உ ஆகிய மூன்றும் சுட்டெழுத்துகள் ஆகும்.",
                    descEn = "'A', 'I', 'U' are the 3 demonstrative vowels in Tamil."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_pro_1",
                    questionTa = "தொலைவில் உள்ள ஒருவரைக் குறிக்கும் சேய்மைச் சுட்டெழுத்து எது?",
                    questionEn = "Which letter is used for distant demonstratives (that/he there)?",
                    optionsTa = listOf("இ", "அ", "உ", "ஏ"),
                    optionsEn = listOf("I", "A", "U", "E"),
                    correctIndex = 1,
                    explanationTa = "'அ' தொலைவில் உள்ளதைச் சுட்டும் சேய்மைச் சுட்டெழுத்து.",
                    explanationEn = "'A' marks distant reference (e.g. Avan = that person)."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_pro_1",
                    questionTa = "கீழ்கண்டவற்றில் சுட்டெழுத்துகள் எவை?",
                    questionEn = "Which of the following are demonstrative vowels?",
                    optionsTa = listOf("அ, இ, உ", "க, ச, ட", "ஐ, ஔ", "ய, ர, ல"),
                    optionsEn = listOf("A, I, U", "Ka, Sa, Ta", "Ai, Au", "Ya, Ra, La"),
                    correctIndex = 0,
                    explanationTa = "அ, இ, உ ஆகிய மூன்றும் சுட்டெழுத்துகள்.",
                    explanationEn = "'A', 'I', 'U' are demonstrative vowels."
                ),
                GrammarQuizQuestion(
                    id = "q_pro_2",
                    questionTa = "'அவன்' என்பது எவ்வகைச் சுட்டு?",
                    questionEn = "What type of pronoun is 'Avan' (He)?",
                    optionsTa = listOf("அகச்சுட்டு", "புறச்சுட்டு", "வினா", "வினை"),
                    optionsEn = listOf("Internal (Agachuttu)", "External", "Interrogative", "Verb"),
                    correctIndex = 0,
                    explanationTa = "சுட்டெழுத்தை நீக்கினால் பொருள் தராததால் இது அகச்சுட்டு.",
                    explanationEn = "It is an internal root pronoun (Agachuttu)."
                ),
                GrammarQuizQuestion(
                    id = "q_pro_3",
                    questionTa = "'அம்மரம்' என்பதில் உள்ள சுட்டு வகை எது?",
                    questionEn = "In 'Ammaram' (That tree), what type of demonstrative is used?",
                    optionsTa = listOf("அகச்சுட்டு", "புறச்சுட்டு", "தொழிற்பெயர்", "இடைச்சொல்"),
                    optionsEn = listOf("Internal", "External (Purachuttu)", "Verbal Noun", "Particle"),
                    correctIndex = 1,
                    explanationTa = "சுட்டெழுத்தை நீக்கினாலும் 'மரம்' பொருள் தருவதால் புறச்சுட்டு.",
                    explanationEn = "Removing 'A' leaves 'Maram' with meaning, making it external."
                ),
                GrammarQuizQuestion(
                    id = "q_pro_4",
                    questionTa = "அருகில் உள்ளதைச் சுட்டிக்காட்டப் பயன்படும் எழுத்து எது?",
                    questionEn = "Which letter refers to proximate objects near the speaker?",
                    optionsTa = listOf("அ", "இ", "உ", "ஒ"),
                    optionsEn = listOf("A", "I", "U", "O"),
                    correctIndex = 1,
                    explanationTa = "'இ' அண்மைச் சுட்டெழுத்தாகும் (இவன், இது).",
                    explanationEn = "'I' marks nearby entities."
                ),
                GrammarQuizQuestion(
                    id = "q_pro_5",
                    questionTa = "'அவள்' என்ற சொல்லின் பால் எது?",
                    questionEn = "What is the gender of 'Aval' (She)?",
                    optionsTa = listOf("ஆண்பால்", "பெண்பால்", "பலர்பால்", "ஒன்றன்பால்"),
                    optionsEn = listOf("Masculine", "Feminine (Penpaal)", "Plural", "Neuter Singular"),
                    correctIndex = 1,
                    explanationTa = "'அவள்' என்பது ஒரு பெண்ணைக் குறிக்கும் பெண்பால்.",
                    explanationEn = "'Aval' is feminine singular."
                )
            ),
            contentStatus = "verified"
        ),

        // 8. Case Markers (வேற்றுமை உருபுகள்)
        GrammarLesson(
            id = "lesson_case_markers",
            categoryId = "case_markers",
            order = 1,
            titleTa = "எட்டு வேற்றுமைகள்",
            titleEn = "The Eight Grammatical Cases",
            icon = "join_inner",
            simpleExplanationTa = "பெயர்ச்சொல்லின் பொருளை வேறுபடுத்திக் காட்டும் உருபுகள் வேற்றுமை உருபுகள் எனப்படும். தமிழில் மொத்தம் 8 வேற்றுமைகள் உள்ளன (முதல் மற்றும் எட்டாம் வேற்றுமைகளுக்கு உருபுகள் இல்லை).",
            simpleExplanationEn = "Case markers are suffixes added to nouns to specify their syntactic role. Tamil has 8 cases; 1st (Nominative) and 8th (Vocative) have no separate marker suffixes.",
            detailedExplanationTa = "1. முதல் வேற்றுமை (எழுவாய் - உருபு இல்லை)\n2. இரண்டாம் வேற்றுமை: 'ஐ' (செயப்படுபொருள்)\n3. மூன்றாம் வேற்றுமை: 'ஆல், ஆன், ஒடு, ஓடு' (கருவி, உடன்)\n4. நான்காம் வேற்றுமை: 'கு' (கொடை, பகை, எல்லை, நட்பு)\n5. ஐந்தாம் வேற்றுமை: 'இன், இல்' (நீங்கல், ஒப்பு, எல்லை)\n6. ஆறாம் வேற்றுமை: 'அது, ஆது, அ' (உடைமை/கிழமை)\n7. ஏழாம் வேற்றுமை: 'கண், இல், மேல், உள்' (இடம், காலம்)\n8. எட்டாம் வேற்றுமை (விளி - விளித்தல்/அழைத்தல்)",
            detailedExplanationEn = "Cases 2 to 7 use markers: Ai (Accusative), Aal/Odu (Instrumental/Sociative), Ku (Dative), In/Il (Ablative), Athu (Genitive/Possessive), Kan/Il (Locative).",
            examples = listOf(
                GrammarExample(
                    tamil = "கண்ணன் பாடம் படித்தான் → கண்ணன் பாடத்தைப் படித்தான்",
                    english = "Kannan studied the lesson.",
                    breakdown = listOf(
                        GrammarToken("பாடம் + ஐ", "பாடத்தை (இரண்டாம் வேற்றுமை)", "Accusative Case (2nd Case - 'Ai')"),
                        GrammarToken("படித்தான்", "வினைச்சொல்", "Verb")
                    ),
                    explanationTa = "'ஐ' உருபு சேர்ந்து செயப்படுபொருள் வேற்றுமையை உணர்த்துகிறது.",
                    explanationEn = "Adding '-ai' converts the noun into the direct object."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "வேற்றுமை உருபுகள் வரிசை",
                    titleEn = "Mnemonic Order",
                    descTa = "ஐ, ஆல், கு, இன், அது, கண் (2 முதல் 7 வரை).",
                    descEn = "Ai, Aal, Ku, In, Athu, Kan (Cases 2 through 7)."
                )
            ),
            commonMistakes = listOf(
                GrammarMistake(
                    incorrectTa = "அவனுக்கு கொடுத்தான் (வல்லெழுத்து மிகாமை)",
                    correctTa = "அவனுக்குக் கொடுத்தான் (கு-விற்குப் பின் வலிமிகும்)",
                    explanationTa = "நான்காம் வேற்றுமை 'கு' உருபின் பின் வல்லினம் மிகும்.",
                    explanationEn = "Hard consonants double following the 4th case suffix 'ku'."
                )
            ),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_case_1",
                    questionTa = "நான்காம் வேற்றுமையின் உருபு எது?",
                    questionEn = "What is the marker for the 4th (Dative) Case?",
                    optionsTa = listOf("ஐ", "ஆல்", "கு", "இன்"),
                    optionsEn = listOf("Ai", "Aal", "Ku", "In"),
                    correctIndex = 2,
                    explanationTa = "நான்காம் வேற்றுமையின் உருபு 'கு' (எ.கா: தம்பிக்கு).",
                    explanationEn = "'Ku' is the 4th case suffix (e.g. Thambikku = to younger brother)."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_case_1",
                    questionTa = "தமிழில் உள்ள மொத்த வேற்றுமைகள் எத்தனை?",
                    questionEn = "How many grammatical cases exist in Tamil?",
                    optionsTa = listOf("6", "7", "8", "9"),
                    optionsEn = listOf("6", "7", "8", "9"),
                    correctIndex = 2,
                    explanationTa = "முதல் வேற்றுமை முதல் எட்டாம் வேற்றுமை வரை 8 உள்ளன.",
                    explanationEn = "There are 8 cases in total."
                ),
                GrammarQuizQuestion(
                    id = "q_case_2",
                    questionTa = "இரண்டாம் வேற்றுமை உருபு எது?",
                    questionEn = "What is the 2nd Case (Accusative) marker?",
                    optionsTa = listOf("ஐ", "ஆல்", "கு", "கண்"),
                    optionsEn = listOf("Ai (ஐ)", "Aal (ஆல்)", "Ku (கு)", "Kan (கண்)"),
                    correctIndex = 0,
                    explanationTa = "இரண்டாம் வேற்றுமை உருபு 'ஐ' (நூலை, பழத்தை).",
                    explanationEn = "'Ai' is the 2nd case marker."
                ),
                GrammarQuizQuestion(
                    id = "q_case_3",
                    questionTa = "உடைமைப் பொருளை உணர்த்தும் ஆறாம் வேற்றுமை உருபு எது?",
                    questionEn = "Which marker represents the 6th (Possessive/Genitive) Case?",
                    optionsTa = listOf("ஆல்", "அது", "இன்", "கு"),
                    optionsEn = listOf("Aal", "Athu (அது)", "In", "Ku"),
                    correctIndex = 1,
                    explanationTa = "எனது புத்தகம் என்பதில் 'அது' ஆறாம் வேற்றுமை.",
                    explanationEn = "'Athu' denotes possession (e.g. Enathu = mine)."
                ),
                GrammarQuizQuestion(
                    id = "q_case_4",
                    questionTa = "அழைத்தல் அல்லது கூப்பிடுதலைக் குறிக்கும் வேற்றுமை எது?",
                    questionEn = "Which case denotes calling or addressing (Vocative)?",
                    optionsTa = listOf("முதல் வேற்றுமை", "நான்காம் வேற்றுமை", "எட்டாம் வேற்றுமை (விளி)", "ஆறாம் வேற்றுமை"),
                    optionsEn = listOf("1st Case", "4th Case", "8th Case (Vili/Vocative)", "6th Case"),
                    correctIndex = 2,
                    explanationTa = "விளித்தல் பொருளில் வருவது எட்டாம் வேற்றுமை (தம்பி! வா).",
                    explanationEn = "The 8th case is the Vocative (Vili)."
                ),
                GrammarQuizQuestion(
                    id = "q_case_5",
                    questionTa = "'வாளால் வெட்டினான்' — இதில் பயின்று வந்துள்ள வேற்றுமை எது?",
                    questionEn = "In 'Vaalaal vettinaan' (Cut with a sword), what case is used?",
                    optionsTa = listOf("இரண்டாம் வேற்றுமை", "மூன்றாம் வேற்றுமை (ஆல்)", "நான்காம் வேற்றுமை", "ஏழாம் வேற்றுமை"),
                    optionsEn = listOf("2nd Case", "3rd Case (Aal - Instrumental)", "4th Case", "7th Case"),
                    correctIndex = 1,
                    explanationTa = "வாள் + ஆல் = மூன்றாம் வேற்றுமைக் கருவிப் பொருள்.",
                    explanationEn = "'Aal' is the 3rd instrumental case marker."
                )
            ),
            contentStatus = "verified"
        ),

        // 9. Tenses (காலங்கள்)
        GrammarLesson(
            id = "lesson_tenses",
            categoryId = "tenses",
            order = 1,
            titleTa = "முக்காலங்கள் மற்றும் இடைநிலைகள்",
            titleEn = "The Three Tenses & Medial Markers",
            icon = "schedule",
            simpleExplanationTa = "செயல் நடைபெறும் நேரத்தைக் குறிப்பது காலம் எனப்படும். தமிழ் இலக்கணத்தில் காலம் மூன்று வகைப்படும்: 1. இறந்தகாலம் 2. நிகழ்காலம் 3. எதிர்காலம்.",
            simpleExplanationEn = "Tense signifies the time of an action. Tamil has three tenses: 1. Past Tense (Irandhakaalam), 2. Present Tense (Nigazhkaalam), 3. Future Tense (Ethirkaalam).",
            detailedExplanationTa = "பகுதிக்கும் விகுதிக்கும் இடையே நின்று காலம் காட்டுவது இடைநிலை ஆகும்.\n• இறந்தகால இடைநிலைகள்: த், ட், ற், இன் (எ.கா: படித்தான், உண்டான், கற்றான், பாடினான்)\n• நிகழ்கால இடைநிலைகள்: கிறு, கின்று, ஆநின்று (எ.கா: படிக்கிறான், உண்கின்றான்)\n• எதிர்கால இடைநிலைகள்: ப், வ் (எ.கா: படிப்பான், வருவான்)",
            detailedExplanationEn = "Tenses are signaled through medial inflections (Idainilai): Past (th, t, r, in), Present (kiru, kinru), Future (p, v).",
            examples = listOf(
                GrammarExample(
                    tamil = "பாடினான் (இறந்தது) | பாடுகிறான் (நிகழ்வது) | பாடுவான் (எதிர்காலம்)",
                    english = "Sang (Past) | Is Singing (Present) | Will Sing (Future)",
                    breakdown = listOf(
                        GrammarToken("பாடினான்", "இறந்தகால வினைமுற்று (இன்)", "Past Finite Verb"),
                        GrammarToken("பாடுகிறான்", "நிகழ்கால வினைமுற்று (கிறு)", "Present Finite Verb"),
                        GrammarToken("பாடுவான்", "எதிர்கால வினைமுற்று (வ்)", "Future Finite Verb")
                    ),
                    explanationTa = "ஒரே வேர்ச்சொல் (பாடு) இடைநிலைகளால் முக்காலமும் பெறுகிறது.",
                    explanationEn = "The root 'Paadu' inflects across all three tenses."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "இடைநிலைகள் அடையாளம்",
                    titleEn = "Recognizing Tense Markers",
                    descTa = "த், ட், ற், இன் = இறந்தகாலம்; கிறு, கின்று = நிகழ்காலம்; ப், வ் = எதிர்காலம்.",
                    descEn = "Learn these standard medial consonants to determine tense accurately."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_ten_1",
                    questionTa = "'எழுதுவான்' என்பது எக்காலத்தைக் குறிக்கிறது?",
                    questionEn = "Which tense does 'Ezhuthuvaan' (He will write) indicate?",
                    optionsTa = listOf("இறந்தகாலம்", "நிகழ்காலம்", "எதிர்காலம்", "காலமில்லை"),
                    optionsEn = listOf("Past", "Present", "Future (Ethirkaalam)", "None"),
                    correctIndex = 2,
                    explanationTa = "'வ்' எதிர்கால இடைநிலை பெற்று வருவதால் இது எதிர்காலம்.",
                    explanationEn = "It contains the future marker 'v' indicating future tense."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_ten_1",
                    questionTa = "காலங்கள் மொத்தம் எத்தனை வகைப்படும்?",
                    questionEn = "How many tenses exist in Tamil grammar?",
                    optionsTa = listOf("இரண்டு", "மூன்று", "நான்கு", "ஆறு"),
                    optionsEn = listOf("2", "3", "4", "6"),
                    correctIndex = 1,
                    explanationTa = "இறந்தகாலம், நிகழ்காலம், எதிர்காலம் என மூன்று.",
                    explanationEn = "There are 3 tenses: Past, Present, and Future."
                ),
                GrammarQuizQuestion(
                    id = "q_ten_2",
                    questionTa = "'கிறு', 'கின்று' என்பவை எக்கால இடைநிலைகள்?",
                    questionEn = "'Kiru' and 'Kinru' are markers of which tense?",
                    optionsTa = listOf("இறந்தகாலம்", "நிகழ்காலம்", "எதிர்காலம்", "தொழிற்பெயர்"),
                    optionsEn = listOf("Past", "Present (Nigazhkaalam)", "Future", "Verbal Noun"),
                    correctIndex = 1,
                    explanationTa = "இவை நிகழ்காலத்தைக் காட்டும் இடைநிலைகள்.",
                    explanationEn = "They mark the present ongoing tense."
                ),
                GrammarQuizQuestion(
                    id = "q_ten_3",
                    questionTa = "'வந்தான்' என்ற சொல்லில் உள்ள கால இடைநிலை எது?",
                    questionEn = "What is the tense marker in 'Vanthaan' (He came)?",
                    optionsTa = listOf("த் (இறந்தகாலம்)", "கிறு", "வ்", "ஆன்"),
                    optionsEn = listOf("Th (Past)", "Kiru", "V", "Aan"),
                    correctIndex = 0,
                    explanationTa = "வா(வந்) + த் + ஆன் = த் இறந்தகால இடைநிலை.",
                    explanationEn = "'Th' is the past tense medial marker."
                ),
                GrammarQuizQuestion(
                    id = "q_ten_4",
                    questionTa = "கீழ்கண்டவற்றில் எதிர்கால வினைச்சொல் எது?",
                    questionEn = "Which of the following is a Future tense verb?",
                    optionsTa = listOf("படித்தான்", "படிக்கிறான்", "படிப்பான்", "படித்து"),
                    optionsEn = listOf("Studied", "Studies", "Padippaan (Will Study)", "Studying"),
                    correctIndex = 2,
                    explanationTa = "'படிப்பான்' எதிர்காலத்தில் நிகழவிருக்கும் செயல்.",
                    explanationEn = "'Padippaan' denotes a future action."
                ),
                GrammarQuizQuestion(
                    id = "q_ten_5",
                    questionTa = "பகுதிக்கும் விகுதிக்கும் இடையில் நின்று காலம் காட்டும் உறுப்பு எது?",
                    questionEn = "Which component sits between root and suffix to indicate tense?",
                    optionsTa = listOf("இடைநிலை", "சாரியை", "சந்தி", "விகாரம்"),
                    optionsEn = listOf("Idainilai (Medial Marker)", "Augment", "Sandhi", "Transformation"),
                    correctIndex = 0,
                    explanationTa = "இடைநிலையே காலம் காட்டும் முதன்மை உறுப்பாகும்.",
                    explanationEn = "Idainilai is the primary tense indicator."
                )
            ),
            contentStatus = "verified"
        ),

        // 10. Number, Gender, Person (எண், பால், இடம்)
        GrammarLesson(
            id = "lesson_number_gender_person",
            categoryId = "number_gender_person",
            order = 1,
            titleTa = "எண், பால், இடம் பாகுபாடு",
            titleEn = "Number, Gender and Person",
            icon = "group",
            simpleExplanationTa = "தமிழில் சொற்கள் எண்ணிக்கை (ஒருமை, பன்மை), பால் (5 பாலினங்கள்), மற்றும் பேசும் இடம் (தன்மை, முன்னிலை, படர்க்கை) ஆகிய அமைப்புகளைக் கொண்டு இயங்குகின்றன.",
            simpleExplanationEn = "Words in Tamil express Number (Singular/Plural), Gender (5 types), and Person (1st, 2nd, 3rd Person).",
            detailedExplanationTa = "• எண்: ஒருமை (ஒன்று), பன்மை (பல).\n• பால்: ஆண்பால் (அவன்), பெண்பால் (அவள்), பலர்பால் (அவர்கள்), ஒன்றன்பால் (அது/மரம்), பலவின்பால் (அவை/மரங்கள்).\n• இடம்: தன்மை (நான், நாம்), முன்னிலை (நீ, நீங்கள்), படர்க்கை (அவன், அவர்கள், அது).",
            detailedExplanationEn = "Number: Singular vs Plural. 5 Genders: Masculine, Feminine, Epicene Human Plural, Neuter Singular, Neuter Plural. 3 Persons: 1st, 2nd, 3rd.",
            examples = listOf(
                GrammarExample(
                    tamil = "நான் பாடினேன் (தன்மை) | நீ பாடினாய் (முன்னிலை) | அவன் பாடினான் (படர்க்கை)",
                    english = "I sang (1st) | You sang (2nd) | He sang (3rd)",
                    breakdown = listOf(
                        GrammarToken("நான் பாடினேன்", "தன்மை ஒருமை", "1st Person Singular"),
                        GrammarToken("நீ பாடினாய்", "முன்னிலை ஒருமை", "2nd Person Singular"),
                        GrammarToken("அவன் பாடினான்", "படர்க்கை ஆண்பால் ஒருமை", "3rd Person Masculine")
                    ),
                    explanationTa = "இடத்திற்கும் பாலிற்கும் ஏற்ப விகுதிகள் (ஏன், ஆய், ஆன்) மாறுகின்றன.",
                    explanationEn = "Verb suffixes match person and gender."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "ஐம்பால் பாகுபாடு",
                    titleEn = "Five Genders",
                    descTa = "உயர்திணையில் 3 பால்கள் (ஆண், பெண், பலர்); அஃறிணையில் 2 பால்கள் (ஒன்றன், பலவின்).",
                    descEn = "High class: 3 genders (Male, Female, Plural). Non-human class: 2 genders (Neuter Singular, Neuter Plural)."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_ngp_1",
                    questionTa = "'பறவைகள் பறந்தன' என்பதில் உள்ள பால் எது?",
                    questionEn = "In 'Paravaigal paranthana' (Birds flew), what is the gender?",
                    optionsTa = listOf("பலர்பால்", "ஒன்றன்பால்", "பலவின்பால்", "பெண்பால்"),
                    optionsEn = listOf("Human Plural", "Neuter Singular", "Neuter Plural (Palavinpaal)", "Feminine"),
                    correctIndex = 2,
                    explanationTa = "அஃறிணைப் பன்மை பலவின்பால் எனப்படும் (விகுதி: அ/அன).",
                    explanationEn = "Non-human plural is called Palavinpaal."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_ngp_1",
                    questionTa = "தமிழில் பால்கள் மொத்தம் எத்தனை?",
                    questionEn = "How many grammatical genders exist in Tamil?",
                    optionsTa = listOf("3", "4", "5", "6"),
                    optionsEn = listOf("3", "4", "5", "6"),
                    correctIndex = 2,
                    explanationTa = "ஆண்பால், பெண்பால், பலர்பால், ஒன்றன்பால், பலவின்பால் என 5 பால்கள் உள்ளன.",
                    explanationEn = "There are 5 grammatical genders."
                ),
                GrammarQuizQuestion(
                    id = "q_ngp_2",
                    questionTa = "'நான்', 'நாங்கள்' என்பவை எவ்வகை இடம்?",
                    questionEn = "'I' and 'We' belong to which grammatical Person?",
                    optionsTa = listOf("தன்மை", "முன்னிலை", "படர்க்கை", "எதுவுமில்லை"),
                    optionsEn = listOf("1st Person (Thanmai)", "2nd Person", "3rd Person", "None"),
                    correctIndex = 0,
                    explanationTa = "தன்னைக் குறிப்பது தன்மை (1st Person).",
                    explanationEn = "Self-reference is 1st Person (Thanmai)."
                ),
                GrammarQuizQuestion(
                    id = "q_ngp_3",
                    questionTa = "'நீ', 'நீங்கள்' என்பவை எவ்வகை இடம்?",
                    questionEn = "'You' (singular/plural) represents which Person?",
                    optionsTa = listOf("தன்மை", "முன்னிலை", "படர்க்கை", "அஃறிணை"),
                    optionsEn = listOf("1st Person", "2nd Person (Munnilai)", "3rd Person", "Neuter"),
                    correctIndex = 1,
                    explanationTa = "முன்னால் இருப்பவரைக் குறிப்பது முன்னிலை (2nd Person).",
                    explanationEn = "The addressed entity is 2nd Person (Munnilai)."
                ),
                GrammarQuizQuestion(
                    id = "q_ngp_4",
                    questionTa = "'பசு புல் மேய்ந்தது' — இதில் 'மேய்ந்தது' எவ்வகை பால்?",
                    questionEn = "In 'Pasu pul meynthathu', what gender is the verb?",
                    optionsTa = listOf("ஆண்பால்", "பெண்பால்", "ஒன்றன்பால்", "பலவின்பால்"),
                    optionsEn = listOf("Masculine", "Feminine", "Neuter Singular (Ondranpaal)", "Neuter Plural"),
                    correctIndex = 2,
                    explanationTa = "அஃறிணையில் ஒன்றைக் குறிப்பது ஒன்றன்பால் (விகுதி: து).",
                    explanationEn = "Single non-human is Neuter Singular (Ondranpaal)."
                ),
                GrammarQuizQuestion(
                    id = "q_ngp_5",
                    questionTa = "எண் எத்தனை வகைப்படும்?",
                    questionEn = "How many numbers (Grammatical Number) exist in Tamil?",
                    optionsTa = listOf("ஒருமை, பன்மை (2)", "மூன்று", "நான்கு", "ஐந்து"),
                    optionsEn = listOf("Singular & Plural (2)", "Three", "Four", "Five"),
                    correctIndex = 0,
                    explanationTa = "ஒருமை (ஒன்று), பன்மை (பல) என இரண்டு வகைப்படும்.",
                    explanationEn = "Two: Singular and Plural."
                )
            ),
            contentStatus = "verified"
        ),

        // 11. Punarchi (Word Joining)
        GrammarLesson(
            id = "lesson_punarchi",
            categoryId = "punarchi",
            order = 1,
            titleTa = "புணர்ச்சி விதிகள்",
            titleEn = "Sandhi Rules (Word Joining)",
            icon = "link",
            simpleExplanationTa = "நிலைமொழியின் இறுதி எழுத்தும், வந்து சேரும் வருமொழியின் முதல் எழுத்தும் இணைவது புணர்ச்சி எனப்படும். இது இயல்புப் புணர்ச்சி மற்றும் விகாரப் புணர்ச்சி என இரு வகைப்படும்.",
            simpleExplanationEn = "Punarchi describes the joining of the final sound of a base word with the initial sound of an incoming word. It is divided into Natural (Iyalbu) and Modified (Vikaaram) Sandhi.",
            detailedExplanationTa = "1. இயல்புப் புணர்ச்சி: எந்த மாற்றமும் இன்றி இணைவது (எ.கா: வாழை + மரம் = வாழைமரம்).\n2. விகாரப் புணர்ச்சி: மூன்று வகைப்படும்:\n  • தோன்றல்: புதிய எழுத்து தோன்றுதல் (எ.கா: தமிழ் + தாய் = தமிழ்த்தாய்).\n  • திரிதல்: ஓர் எழுத்து வேறொரு எழுத்தாக மாறுதல் (எ.கா: பல் + பொடி = பற்பொடி).\n  • கெடுதல்: எழுத்து மறைதல் (எ.கா: மரம் + வேர் = மரவேர்).",
            detailedExplanationEn = "Modifications in Sandhi: Insertion (Thoondral), Mutation (Thirithal), Deletion (Keduthal).",
            examples = listOf(
                GrammarExample(
                    tamil = "பல் + பொடி = பற்பொடி (திரிதல்) | பூ + கொடி = பூங்கொடி (தோன்றல்)",
                    english = "Tooth + Powder = Toothpowder (Mutation) | Flower + Vine = Flower vine (Insertion)",
                    breakdown = listOf(
                        GrammarToken("பல் + பொடி", "ல் → ற் எனத் திரிந்தது", "L mutated to R"),
                        GrammarToken("பூ + கொடி", "ங் எழுத்துத் தோன்றியது", "NG nasal inserted")
                    ),
                    explanationTa = "சொற்கள் சேரும்போது ஒலி இனிமைக்காக ஏற்படும் மாற்றங்கள்.",
                    explanationEn = "Harmonic phonetic adjustments when joining words."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "விகாரப் புணர்ச்சி வகைகள்",
                    titleEn = "Three Transformation Types",
                    descTa = "தோன்றல் (Insertion), திரிதல் (Mutation), கெடுதல் (Deletion).",
                    descEn = "Insertion of new sound, transformation into another sound, or dropping of sound."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_pun_1",
                    questionTa = "மரம் + வேர் = மரவேர் — இது எவ்வகை விகாரப் புணர்ச்சி?",
                    questionEn = "Maram + Veer = Maraveer — Which Sandhi modification is this?",
                    optionsTa = listOf("தோன்றல்", "திரிதல்", "கெடுதல்", "இயல்பு"),
                    optionsEn = listOf("Insertion", "Mutation", "Deletion (Keduthal)", "Natural"),
                    correctIndex = 2,
                    explanationTa = "'ம்' என்ற மெய்யெழுத்து கெட்டு மறைந்ததால் இது கெடுதல் விகாரம்.",
                    explanationEn = "The 'm' sound is deleted/dropped (Keduthal)."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_pun_1",
                    questionTa = "நிலைமொழியும் வருமொழியும் எவ்வித மாற்றமும் இன்றி இணைவது எது?",
                    questionEn = "What is word joining without any phonetic modification called?",
                    optionsTa = listOf("இயல்புப் புணர்ச்சி", "விகாரப் புணர்ச்சி", "தோன்றல்", "திரிதல்"),
                    optionsEn = listOf("Natural Sandhi (Iyalbu)", "Modified Sandhi", "Insertion", "Mutation"),
                    correctIndex = 0,
                    explanationTa = "மாற்றமில்லாது இயல்பாய் இணைவது இயல்புப் புணர்ச்சி.",
                    explanationEn = "Unmodified joining is Natural Sandhi (Iyalbu)."
                ),
                GrammarQuizQuestion(
                    id = "q_pun_2",
                    questionTa = "விகாரப் புணர்ச்சி எத்தனை வகைப்படும்?",
                    questionEn = "How many types of Modified Sandhi (Vikaara Punarchi) are there?",
                    optionsTa = listOf("2", "3", "4", "5"),
                    optionsEn = listOf("2", "3", "4", "5"),
                    correctIndex = 1,
                    explanationTa = "தோன்றல், திரிதல், கெடுதல் என 3 வகைப்படும்.",
                    explanationEn = "There are 3 types: Insertion, Mutation, Deletion."
                ),
                GrammarQuizQuestion(
                    id = "q_pun_3",
                    questionTa = "தமிழ் + தாய் = தமிழ்த்தாய் — இதில் நிகழ்ந்த மாற்றம் எது?",
                    questionEn = "Thamizh + Thaai = Thamizhthaai — What modification occurred?",
                    optionsTa = listOf("தோன்றல் விகாரம் (த் தோன்றியது)", "திரிதல்", "கெடுதல்", "இயல்பு"),
                    optionsEn = listOf("Insertion (Thoondral - 'th')", "Mutation", "Deletion", "Natural"),
                    correctIndex = 0,
                    explanationTa = "இடையில் 'த்' என்ற புதிய மெய்யெழுத்து தோன்றியது.",
                    explanationEn = "The consonant 'th' (த்) was inserted."
                ),
                GrammarQuizQuestion(
                    id = "q_pun_4",
                    questionTa = "பொன் + குடம் = பொற்குடம் — இதில் 'ன்' 'ற்' ஆக மாறியது எவ்வகை?",
                    questionEn = "Pon + Kudam = Porkudam — 'n' turning into 'r' is which type?",
                    optionsTa = listOf("தோன்றல்", "திரிதல் விகாரம்", "கெடுதல்", "இடைநிலை"),
                    optionsEn = listOf("Insertion", "Mutation (Thirithal)", "Deletion", "Medial"),
                    correctIndex = 1,
                    explanationTa = "ஓர் எழுத்து வேறொரு எழுத்தாக மாறியதால் திரிதல்.",
                    explanationEn = "Sound changed into another sound (Mutation/Thirithal)."
                ),
                GrammarQuizQuestion(
                    id = "q_pun_5",
                    questionTa = "புணர்ச்சியில் முதலில் நிற்கும் சொல் என்னவென்று அழைக்கப்படும்?",
                    questionEn = "What is the initial standing base word called in Punarchi?",
                    optionsTa = listOf("நிலைமொழி", "வருமொழி", "இடைமொழி", "பயனிலை"),
                    optionsEn = listOf("Base Word (Nilaimozhi)", "Incoming Word (Varumozhi)", "Medial Word", "Predicate"),
                    correctIndex = 0,
                    explanationTa = "முதலில் நிலைத்து நிற்கும் சொல் நிலைமொழி எனப்படும்.",
                    explanationEn = "The first base word is called Nilaimozhi."
                )
            ),
            contentStatus = "verified"
        ),

        // 12. Sentence Construction (வாக்கிய அமைப்பு)
        GrammarLesson(
            id = "lesson_sentence_construction",
            categoryId = "sentence_construction",
            order = 1,
            titleTa = "தன்வினை, பிறவினை & செய்வினை, செயப்பாட்டுவினை",
            titleEn = "Active, Causal & Passive Sentences",
            icon = "architecture",
            simpleExplanationTa = "எழுவாய் தானே செய்யும் செயல் 'தன்வினை' (எ.கா: படித்தான்); எழுவாய் பிறரைச் செய்ய வைக்கும் செயல் 'பிறவினை' (எ.கா: படிப்பித்தான்).",
            simpleExplanationEn = "Direct action by subject is Direct/Active (Thanvinai); causing someone else to act is Causal (Piravinai). Similarly, Active (Seivinai) focuses on the doer, while Passive (Seyappattu-vinai) focuses on the object.",
            detailedExplanationTa = "• தன்வினை: சேரன் பாடம் படித்தான்.\n• பிறவினை: சேரன் பாடம் படிப்பித்தான்.\n• செய்வினை: ஆசிரியர் திருக்குறள் கற்பித்தார்.\n• செயப்பாட்டுவினை: திருக்குறள் ஆசிரியரால் கற்பிக்கப்பட்டது ('படு, பட்டது' துணைவினை சேரும்).",
            detailedExplanationEn = "Passive sentences add the auxiliary verb 'padu' / 'pattathu' and convert the agent to 3rd case ('-aal').",
            examples = listOf(
                GrammarExample(
                    tamil = "கரிகாலன் கல்லணையைக் கட்டினான் → கல்லணை கரிகாலனால் கட்டப்பட்டது",
                    english = "Karikalan built Kallanai (Active) → Kallanai was built by Karikalan (Passive)",
                    breakdown = listOf(
                        GrammarToken("கரிகாலனால்", "மூன்றாம் வேற்றுமை (ஆல்)", "Agent with 3rd Case suffix"),
                        GrammarToken("கட்டப்பட்டது", "செயப்பாட்டுவினை பயனிலை", "Passive Predicate")
                    ),
                    explanationTa = "செய்வினை செயப்பாட்டுவினையாக மாறும்போது 'ஆல்' மற்றும் 'பட்டது' இணைகின்றன.",
                    explanationEn = "Passive voice transformation adds '-aal' to agent and '-pattathu' to verb."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "செயப்பாட்டுவினை அடையாளம்",
                    titleEn = "Passive Voice Indicators",
                    descTa = "செயப்படுபொருள் எழுவாயாகும்; எழுவாயுடன் 'ஆல்' சேரும்; வினையுடன் 'படு/பட்டது' சேரும்.",
                    descEn = "Object becomes subject; agent takes '-aal'; verb appends auxiliary 'padu/pattathu'."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_sc_1",
                    questionTa = "'கவிதா பாடம் நடத்தினாள்' — இது எவ்வகை வாக்கியம்?",
                    questionEn = "'Kavitha taught the lesson' — What type of sentence is this?",
                    optionsTa = listOf("தன்வினை", "பிறவினை / செய்வினை", "செயப்பாட்டுவினை", "விளித்தொடர்"),
                    optionsEn = listOf("Direct", "Causal / Active", "Passive", "Vocative"),
                    correctIndex = 1,
                    explanationTa = "கவிதா மற்றவர்களுக்குப் பாடம் நடத்தியதால் பிறவினை / செய்வினை.",
                    explanationEn = "She caused others to learn, making it causal/active."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_sc_1",
                    questionTa = "எழுவாய் தானே ஒரு செயலைச் செய்வதைக் குறிக்கும் வினை எது?",
                    questionEn = "Which verb type indicates the subject performing the action directly?",
                    optionsTa = listOf("தன்வினை", "பிறவினை", "செயப்பாட்டுவினை", "வினையெச்சம்"),
                    optionsEn = listOf("Direct Action (Thanvinai)", "Causal (Piravinai)", "Passive", "Participle"),
                    correctIndex = 0,
                    explanationTa = "தானே செய்வது தன்வினை எனப்படும்.",
                    explanationEn = "Direct self-action is Thanvinai."
                ),
                GrammarQuizQuestion(
                    id = "q_sc_2",
                    questionTa = "'உண்டான்' என்பதன் பிறவினை வடிவம் எது?",
                    questionEn = "What is the causal (Piravinai) form of 'Undaan' (He ate)?",
                    optionsTa = listOf("ஊட்டினான்", "உண்ணுவான்", "உண்கிறான்", "உண்டு"),
                    optionsEn = listOf("Oottinaan (Fed)", "Will eat", "Eats", "Having eaten"),
                    correctIndex = 0,
                    explanationTa = "'ஊட்டினான்' என்பது பிறரை உண்ண வைக்கும் பிறவினை.",
                    explanationEn = "'Oottinaan' (fed someone) is the causal form."
                ),
                GrammarQuizQuestion(
                    id = "q_sc_3",
                    questionTa = "செயப்பாட்டுவினை வாக்கியத்தில் பயின்று வரும் துணைவினை எது?",
                    questionEn = "Which auxiliary verb is characteristic of passive voice sentences?",
                    optionsTa = listOf("படு / பட்டது", "செய்", "ஆகு", "வரு"),
                    optionsEn = listOf("Padu / Pattathu", "Sei", "Aagu", "Varu"),
                    correctIndex = 0,
                    explanationTa = "கட்டப்பட்டது, எழுதப்பட்டது என 'படு' இணையும்.",
                    explanationEn = "'Padu / Pattathu' marks the passive voice."
                ),
                GrammarQuizQuestion(
                    id = "q_sc_4",
                    questionTa = "'திருக்குறள் திருவள்ளுவரால் இயற்றப்பட்டது' — இது எவ்வகை வாக்கியம்?",
                    questionEn = "'Thirukkural was composed by Thiruvalluvar' — What voice is this?",
                    optionsTa = listOf("செய்வினை", "செயப்பாட்டுவினை", "தன்வினை", "உடன்பாட்டுவினை"),
                    optionsEn = listOf("Active Voice", "Passive Voice (Seyappattuvinai)", "Direct Voice", "Affirmative"),
                    correctIndex = 1,
                    explanationTa = "செயப்படுபொருள் முதன்மைப்படுத்தப்பட்டு 'பட்டது' வந்ததால் செயப்பாட்டுவினை.",
                    explanationEn = "It is framed in the Passive Voice."
                ),
                GrammarQuizQuestion(
                    id = "q_sc_5",
                    questionTa = "'வளவன் பாடம் படித்தான்' — இதில் 'படித்தான்' என்பது என்ன?",
                    questionEn = "In 'Valavan paadam padithaan', what is 'padithaan'?",
                    optionsTa = listOf("தன்வினை", "பிறவினை", "செயப்பாட்டுவினை", "இடைச்சொல்"),
                    optionsEn = listOf("Thanvinai (Direct)", "Causal", "Passive", "Particle"),
                    correctIndex = 0,
                    explanationTa = "வளவன் தனக்காகத் தானே படித்ததால் தன்வினை.",
                    explanationEn = "He studied for himself (Thanvinai)."
                )
            ),
            contentStatus = "verified"
        ),

        // 13. Literary Tamil (இலக்கியத் தமிழ்)
        GrammarLesson(
            id = "lesson_literary_tamil",
            categoryId = "literary_tamil",
            order = 1,
            titleTa = "செய்யுள் இலக்கணம் & தொடை நயங்கள்",
            titleEn = "Classical Poetics, Meter & Rhymes",
            icon = "menu_book",
            simpleExplanationTa = "செய்யுளை அழகுபடுத்தும் யாப்பிலக்கண உறுப்புகள் மற்றும் மோனை, எதுகை, இயைபு ஆகிய தொடை நயங்கள் இலக்கியத் தமிழ் இலக்கணம் ஆகும்.",
            simpleExplanationEn = "Classical poetics includes the 6 metric constituents (Ezhuthu, Asai, Seer, Thalai, Adi, Thodai) and rhyming aesthetics (Alliteration - Monai, Rhyme - Ethugai).",
            detailedExplanationTa = "• மோனை: அடிதோறும் அல்லது சீர்தோறும் முதல் எழுத்து ஒன்றி வருவது (எ.கா: அன்பும் அறனும்).\n• எதுகை: முதல் எழுத்து அளவொத்து நிற்க இரண்டாம் எழுத்து ஒன்றி வருவது (எ.கா: அகர / பகர).\n• இயைபு: சொல்லின் இறுதி எழுத்தோ சீரோ ஒன்றி வருவது.",
            detailedExplanationEn = "Monai: First letter match (Alliteration). Ethugai: Second letter rhyme. Iyaibu: End rhyme.",
            examples = listOf(
                GrammarExample(
                    tamil = "அகர முதல எழுத்தெல்லாம் ஆதி\nபகவன் முதற்றே உலகு",
                    english = "As the letter A is the first of all letters, so the eternal Lord is foremost in the world.",
                    breakdown = listOf(
                        GrammarToken("அகர / பகவன்", "இரண்டாம் எழுத்து 'க' ஒன்றி வந்த எதுகை", "2nd letter 'ka' matches (Ethugai)"),
                        GrammarToken("அகர / ஆதி", "முதல் எழுத்து உயிரொலி மோனை", "1st letter vowel alliteration (Monai)")
                    ),
                    explanationTa = "திருக்குறளின் முதல் குறளிலேயே மோனை, எதுகை நயங்கள் பொலிகின்றன.",
                    explanationEn = "Classical Kural exhibiting both Monai and Ethugai aesthetics."
                )
            ),
            rules = listOf(
                GrammarRule(
                    titleTa = "மோனை vs எதுகை",
                    titleEn = "Monai vs Ethugai",
                    descTa = "மோனை = முதல் எழுத்து ஒற்றுமை; எதுகை = இரண்டாம் எழுத்து ஒற்றுமை.",
                    descEn = "Monai = First sound match; Ethugai = Second consonant match."
                )
            ),
            commonMistakes = emptyList(),
            practiceQuestions = listOf(
                GrammarPracticeQuestion(
                    id = "p_lit_1",
                    questionTa = "பாடலின் அடிகளில் இரண்டாம் எழுத்து ஒன்றி வருவது எது?",
                    questionEn = "What is the aesthetic where the 2nd letter rhymes called?",
                    optionsTa = listOf("மோனை", "எதுகை", "இயைபு", "முரண்"),
                    optionsEn = listOf("Monai", "Ethugai (Rhyme)", "Iyaibu", "Muran"),
                    correctIndex = 1,
                    explanationTa = "இரண்டாம் எழுத்து ஒன்றி வருவது எதுகை நயம் எனப்படும்.",
                    explanationEn = "Second letter matching is Ethugai."
                )
            ),
            quizQuestions = listOf(
                GrammarQuizQuestion(
                    id = "q_lit_1",
                    questionTa = "செய்யுளின் முதல் எழுத்து ஒன்றி வருவது என்ன நயம்?",
                    questionEn = "What poetic aesthetic matches the initial first letter?",
                    optionsTa = listOf("மோனை", "எதுகை", "இயைபு", "அந்தாதி"),
                    optionsEn = listOf("Monai (Alliteration)", "Ethugai", "Iyaibu", "Anthathi"),
                    correctIndex = 0,
                    explanationTa = "முதல் எழுத்து ஒன்றி வருவது மோனை ஆகும்.",
                    explanationEn = "First letter matching is Monai."
                ),
                GrammarQuizQuestion(
                    id = "q_lit_2",
                    questionTa = "திருக்குறள் எவ்வகை வெண்பா யாப்பால் இயற்றப்பட்டது?",
                    questionEn = "In which metric form is Thirukkural composed?",
                    optionsTa = listOf("குறள் வெண்பா", "நேரிசை ஆசிரியப்பா", "கலிப்பா", "வஞ்சிப்பா"),
                    optionsEn = listOf("Kural Venpa", "Asiriyappa", "Kalippa", "Vanjippa"),
                    correctIndex = 0,
                    explanationTa = "இரண்டு அடிகளால் அமைந்த வெண்பா குறள் வெண்பா எனப்படும்.",
                    explanationEn = "Two-line Venpa meter is Kural Venpa."
                ),
                GrammarQuizQuestion(
                    id = "q_lit_3",
                    questionTa = "யாப்பின் உறுப்புகள் மொத்தம் எத்தனை?",
                    questionEn = "How many limbs of meter (Yaappu limbs) exist in Tamil?",
                    optionsTa = listOf("4", "5", "6", "8"),
                    optionsEn = listOf("4", "5", "6", "8"),
                    correctIndex = 2,
                    explanationTa = "எழுத்து, அசை, சீர், தளை, அடி, தொடை என 6 உறுப்புகள் உள்ளன.",
                    explanationEn = "There are 6 limbs: Ezhuthu, Asai, Seer, Thalai, Adi, Thodai."
                ),
                GrammarQuizQuestion(
                    id = "q_lit_4",
                    questionTa = "பாடலின் இறுதிச் சொல் அல்லது எழுத்து ஒன்றி வருவது எது?",
                    questionEn = "What is the matching of ending sounds called?",
                    optionsTa = listOf("மோனை", "எதுகை", "இயைபு", "அளபெடை"),
                    optionsEn = listOf("Monai", "Ethugai", "Iyaibu (End Rhyme)", "Alabedai"),
                    correctIndex = 2,
                    explanationTa = "முடிவு எழுத்து அல்லது சீர் ஒன்றி வருவது இயைபு.",
                    explanationEn = "End rhyming is called Iyaibu."
                ),
                GrammarQuizQuestion(
                    id = "q_lit_5",
                    questionTa = "சங்க இலக்கியப் பாடல்கள் பெரும்பாலும் எவ்வகை பாவில் இயற்றப்பட்டுள்ளன?",
                    questionEn = "In which classical meter are most Sangam poems composed?",
                    optionsTa = listOf("ஆசிரியப்பா (அகவற்பா)", "வெண்பா", "கலிப்பா", "சிந்து"),
                    optionsEn = listOf("Asiriyappa (Agavalpa)", "Venpa", "Kalippa", "Sindhu"),
                    correctIndex = 0,
                    explanationTa = "சங்கப் பாடல்கள் ஆசிரியப்பா (அகவற்பா) யாப்பால் அமைந்தவை.",
                    explanationEn = "Sangam literature predominantly uses Asiriyappa (Agavalpa)."
                )
            ),
            contentStatus = "verified"
        )
    )

    // ==========================================
    // WORD GRAMMAR EXPLORER DICTIONARY (Verified Dataset)
    // ==========================================
    private val verifiedWordAnalyses = mapOf(
        "சென்றான்" to GrammarWordAnalysis(
            word = "சென்றான்",
            rootWord = "செல்",
            categoryTa = "வினைச்சொல் (இறந்தகால வினைமுற்று)",
            categoryEn = "Finite Verb (Past Tense, Masculine Singular)",
            meaningTa = "அவன் போனான் / பயணித்தான்",
            meaningEn = "He went / travelled",
            grammaticalBreakdown = "செல் (பகுதி) + ற் (இறந்தகால இடைநிலை) + ஆன் (ஆண்பால் படர்க்கை விகுதி)",
            exampleSentenceTa = "அவன் நேற்று மதுரைக்குச் சென்றான்.",
            exampleSentenceEn = "He went to Madurai yesterday."
        ),
        "கற்க" to GrammarWordAnalysis(
            word = "கற்க",
            rootWord = "கல்",
            categoryTa = "வியங்கோள் வினைமுற்று",
            categoryEn = "Optative Verb (Learn!)",
            meaningTa = "குற்றமறக் கற்றுக்கொள்க",
            meaningEn = "Learn thoroughly",
            grammaticalBreakdown = "கல் (பகுதி) + க (வியங்கோள் வினைமுற்று விகுதி - வாழ்த்துதல்/விதித்தல்)",
            exampleSentenceTa = "கற்க கசடறக் கற்பவை.",
            exampleSentenceEn = "Learn thoroughly whatever you learn."
        ),
        "யாதும்" to GrammarWordAnalysis(
            word = "யாதும்",
            rootWord = "யாது",
            categoryTa = "வினாப் பெயர் / முற்றும்மை",
            categoryEn = "Inclusive Interrogative Noun",
            meaningTa = "எந்த ஒரு ஊரும் / அனைத்தும்",
            meaningEn = "Every place / all lands",
            grammaticalBreakdown = "யாது (வினாப்பெயர்) + உம் (முற்றும்மை இடைச்சொல்)",
            exampleSentenceTa = "யாதும் ஊரே யாவரும் கேளிர்.",
            exampleSentenceEn = "To us all towns are one, all people our kin."
        ),
        "மரம்" to GrammarWordAnalysis(
            word = "மரம்",
            rootWord = "மரம்",
            categoryTa = "பொருட்பெயர் (அஃறிணை)",
            categoryEn = "Entity Noun (Neuter Singular)",
            meaningTa = "தாவர வகை / பெருமரம்",
            meaningEn = "Tree",
            grammaticalBreakdown = "அஃறிணைப் பெயர்ச்சொல் (பொருட்பெயர்)",
            exampleSentenceTa = "சோலையில் பெரிய மரம் உள்ளது.",
            exampleSentenceEn = "There is a big tree in the grove."
        ),
        "படித்தான்" to GrammarWordAnalysis(
            word = "படித்தான்",
            rootWord = "படி",
            categoryTa = "வினைச்சொல் (இறந்தகால வினைமுற்று)",
            categoryEn = "Finite Verb (Past Tense, Masculine)",
            meaningTa = "அவன் வாசித்தான் / கற்றான்",
            meaningEn = "He studied / read",
            grammaticalBreakdown = "படி (பகுதி) + த் (சந்தி) + த் (இறந்தகால இடைநிலை) + ஆன் (ஆண்பால் படர்க்கை விகுதி)",
            exampleSentenceTa = "மாணவன் நூலைப் படித்தான்.",
            exampleSentenceEn = "The student read the book."
        ),
        "அவன்" to GrammarWordAnalysis(
            word = "அவன்",
            rootWord = "அ",
            categoryTa = "சுட்டுப்பெயர் (சேய்மை ஆண்பால்)",
            categoryEn = "Demonstrative Pronoun (Distant, Masculine)",
            meaningTa = "தொலைவில் உள்ள ஆண்",
            meaningEn = "He (that person)",
            grammaticalBreakdown = "அ (சேய்மைச் சுட்டெழுத்து) + வ் (உடம்படுமெய்) + அன் (ஆண்பால் விகுதி)",
            exampleSentenceTa = "அவன் நல்ல பண்புடையவன்.",
            exampleSentenceEn = "He is a person of good character."
        ),
        "செம்புலம்" to GrammarWordAnalysis(
            word = "செம்புலம்",
            rootWord = "செம்மை + புலம்",
            categoryTa = "பண்புத்தொகை பெயர்ச்சொல்",
            categoryEn = "Compound Quality Noun (Red Soil)",
            meaningTa = "செம்மண் நிலம்",
            meaningEn = "Red earth landscape",
            grammaticalBreakdown = "செம்மை (பண்பு) + புலம் (இடப்பெயர்) = செம்புலம் ('மை' விகுதி மறைந்த பண்புத்தொகை)",
            exampleSentenceTa = "செம்புலப் பெயல்நீர் போல அன்புடை நெஞ்சம் கலந்தனவே.",
            exampleSentenceEn = "Like rainwater mixing with red soil, loving hearts unified."
        ),
        "எழிலி" to GrammarWordAnalysis(
            word = "எழிலி",
            rootWord = "எழு",
            categoryTa = "காரணப் பெயர்ச்சொல்",
            categoryEn = "Causal Noun (Rain cloud)",
            meaningTa = "கார்மேகம் / மழைமுகில்",
            meaningEn = "Rain cloud rising in sky",
            grammaticalBreakdown = "வானில் எழும் தன்மையுடைய மேகத்தைக் குறிக்கும் காரணப்பெயர்.",
            exampleSentenceTa = "எழிலி மழை பொழிந்தது.",
            exampleSentenceEn = "The rain cloud poured showers."
        ),
        "கசடற" to GrammarWordAnalysis(
            word = "கசடற",
            rootWord = "கசடு + அற",
            categoryTa = "வினையெச்சம் (செயவென் எச்சம்)",
            categoryEn = "Adverbial Participle (Flawlessly)",
            meaningTa = "குற்றமற / பிழையின்றி",
            meaningEn = "Flawlessly / without defect",
            grammaticalBreakdown = "கசடு (குற்றம்) + அற (நீங்கும்படி) = வினையெச்சத் தொடர்",
            exampleSentenceTa = "கற்க கசடற.",
            exampleSentenceEn = "Learn without any flaw."
        ),
        "உண்டி" to GrammarWordAnalysis(
            word = "உண்டி",
            rootWord = "உண்",
            categoryTa = "தொழிற்பெயர்",
            categoryEn = "Verbal Noun (Food/Sustenance)",
            meaningTa = "உணவு / உட்கொள்ளுதல்",
            meaningEn = "Food / Nourishment",
            grammaticalBreakdown = "உண் (பகுதி) + தி (தொழிற்பெயர் விகுதி) = உண்டி",
            exampleSentenceTa = "உண்டி கொடுத்தோர் உயிர் கொடுத்தோரே.",
            exampleSentenceEn = "Those who give food give life."
        )
    )

    // ==========================================
    // LITERATURE GRAMMAR BREAKDOWN CONNECT
    // ==========================================
    private val poemGrammarMap = mapOf(
        "kurunthokai_40" to PoemGrammarAnalysis(
            poemId = "kurunthokai_40",
            words = listOf(
                verifiedWordAnalyses["செம்புலம்"]!!,
                GrammarWordAnalysis(
                    word = "பெயல்நீர்",
                    rootWord = "பெயல் + நீர்",
                    categoryTa = "வினைத்தொகை",
                    categoryEn = "Verbal Compound Noun (Rainwater)",
                    meaningTa = "பெய்கின்ற மழைநீர்",
                    meaningEn = "Falling rainwater",
                    grammaticalBreakdown = "பெய் (வினைப்பகுதி) + நீர் (பெயர்ச்சொல்) = முக்காலமும் விரியும் வினைத்தொகை"
                ),
                GrammarWordAnalysis(
                    word = "கலந்தனவே",
                    rootWord = "கல",
                    categoryTa = "பலவின்பால் இறந்தகால வினைமுற்று",
                    categoryEn = "Neuter Plural Finite Verb",
                    meaningTa = "ஒன்றாகக் கலந்தன (ஏகாரம் ஈற்றசை)",
                    meaningEn = "Blended together as one",
                    grammaticalBreakdown = "கல (பகுதி) + த்(ந்) (இறந்தகால இடைநிலை) + அன (பலவின்பால் விகுதி) + ஏ (அசைநிலை)"
                )
            ),
            specialNotesTa = "குறுந்தொகை 40-ஆம் பாடலில் உவம உருபும் ('போல'), வினைத்தொகையும் ('பெயல்நீர்'), பண்புத்தொகையும் ('செம்புலம்') செறிந்து அமைந்துள்ளன.",
            specialNotesEn = "Features evocative compounds like 'Sembulam' (Quality compound) and 'Peyalneer' (Verbal compound)."
        ),
        "thirukkural_391" to PoemGrammarAnalysis(
            poemId = "thirukkural_391",
            words = listOf(
                verifiedWordAnalyses["கற்க"]!!,
                verifiedWordAnalyses["கசடற"]!!,
                GrammarWordAnalysis(
                    word = "கற்பவை",
                    rootWord = "கல்",
                    categoryTa = "வினையாலணையும் பெயர் (பலவின்பால்)",
                    categoryEn = "Participial Noun",
                    meaningTa = "கற்கத்தக்க தகுதியான நூல்கள்",
                    meaningEn = "Things worthy of being studied",
                    grammaticalBreakdown = "கல் (பகுதி) + ப் (எதிர்கால இடைநிலை) + அவை (பலவின்பால் விகுதி)"
                ),
                GrammarWordAnalysis(
                    word = "நிற்க",
                    rootWord = "நில்",
                    categoryTa = "வியங்கோள் வினைமுற்று",
                    categoryEn = "Optative Verb (Stand true)",
                    meaningTa = "கற்ற வழியில் வாழ்க",
                    meaningEn = "Abide and live according to learning",
                    grammaticalBreakdown = "நில் (பகுதி) + க (வியங்கோள் வினைமுற்று விகுதி)"
                )
            ),
            specialNotesTa = "திருக்குறள் 391-இல் 'கற்க', 'நிற்க' ஆகிய வியங்கோள் வினைமுற்றுகளும் 'கசடற' வினையெச்சமும் பயின்று வந்துள்ளன.",
            specialNotesEn = "Highlights optative finite verbs 'Karka' and 'Nirka' paired with adverbial participle 'Kasadara'."
        ),
        "purananuru_192" to PoemGrammarAnalysis(
            poemId = "purananuru_192",
            words = listOf(
                verifiedWordAnalyses["யாதும்"]!!,
                GrammarWordAnalysis(
                    word = "கேளிர்",
                    rootWord = "கேள்",
                    categoryTa = "பெயர்ச்சொல் (உரிமைப்பெயர்)",
                    categoryEn = "Noun (Kinfolk/Relatives)",
                    meaningTa = "உறவினர் / நண்பர்",
                    meaningEn = "Relatives / Kinfolk",
                    grammaticalBreakdown = "கேள் (நட்பு/உறவு) + இர் (பலர்பால் விகுதி)"
                ),
                GrammarWordAnalysis(
                    word = "நோதலும்",
                    rootWord = "நோ",
                    categoryTa = "தொழிற்பெயர்",
                    categoryEn = "Verbal Noun (Suffering)",
                    meaningTa = "துன்பப்படுதல்",
                    meaningEn = "Pain / Suffering",
                    grammaticalBreakdown = "நோ (பகுதி) + தல் (தொழிற்பெயர் விகுதி) + உம் (இடைச்சொல்)"
                )
            ),
            specialNotesTa = "புறநானூறு 192-இல் 'யாதும்', 'யாவரும்' முற்றும்மைகளும் 'நோதலும் தணிதலும்' தொழிற்பெயர்களும் ஆழமான தத்துவத்தை உணர்த்துகின்றன.",
            specialNotesEn = "Universal poem featuring inclusive particles and philosophical action nouns."
        )
    )

    fun getCategoryById(id: String): GrammarCategory? = categories.find { it.id == id }

    fun getLessonById(id: String): GrammarLesson? = lessons.find { it.id == id }

    fun getLessonsForCategory(categoryId: String): List<GrammarLesson> = lessons.filter { it.categoryId == categoryId }

    fun analyzeWord(word: String): GrammarWordAnalysis {
        val trimmed = word.trim()
        val directMatch = verifiedWordAnalyses[trimmed]
        if (directMatch != null) return directMatch

        val partialMatch = verifiedWordAnalyses.entries.find { trimmed.contains(it.key) || it.key.contains(trimmed) }
        if (partialMatch != null) return partialMatch.value

        return GrammarWordAnalysis(
            word = trimmed,
            rootWord = "",
            categoryTa = "இலக்கண பகுப்பாய்வு கிடைக்கவில்லை",
            categoryEn = "Grammar analysis not available yet",
            meaningTa = "இச்சொல்லுக்கான இலக்கண பகுப்பாய்வு இன்னும் கிடைக்கவில்லை.",
            meaningEn = "Grammar analysis not available for this item yet.",
            grammaticalBreakdown = "",
            isAvailable = false
        )
    }

    fun getGrammarForPoem(poemId: String): PoemGrammarAnalysis {
        return poemGrammarMap[poemId] ?: PoemGrammarAnalysis(
            poemId = poemId,
            words = emptyList(),
            specialNotesTa = "இந்த உரைக்கான இலக்கண பகுப்பாய்வு இன்னும் கிடைக்கவில்லை.",
            specialNotesEn = "Grammar analysis not available for this item yet.",
            isAvailable = false
        )
    }

}
