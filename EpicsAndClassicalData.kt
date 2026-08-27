package com.example.data.repository.literature

import com.example.data.model.LiteraryItem
import com.example.data.model.VocabularyItem

object EpicsAndClassicalData {

    val items: List<LiteraryItem> = listOf(
        // ==================== SILAPPATHIKARAM (1 Item) ====================
        LiteraryItem(
            id = "silappathikaram_1",
            workId = "silappathikaram",
            workTitleTa = "சிலப்பதிகாரம்",
            workTitleEn = "Silappathikaram",
            poetTa = "இளங்கோவடிகள்",
            poetEn = "Ilango Adigal",
            eraTa = "சங்க மருவிய காலம் (கி.பி. 2-5ம் நூற்றாண்டு)",
            eraEn = "Post-Sangam Era (2nd-5th Century CE)",
            category = "epics",
            subCategory = "புகார்க் காண்டம் - மங்கல வாழ்த்துப் பாடல்",
            meterTa = "ஆசிரியப்பா (இயற்கை வாழ்த்து)",
            meterEn = "Asiriyappa",
            poemNumber = "பாடல் 1",
            titleTa = "திங்களைப் போற்றுதும் திங்களைப் போற்றுதும்",
            titleEn = "Praise We the Moon, Praise We the Sun",
            poemLinesTa = listOf(
                "திங்களைப் போற்றுதும் திங்களைப் போற்றுதும்!",
                "கொங்கு அலர்தார்ச் சென்னி குளிர்வெண் குடைபோன்று,",
                "இவ்வங்கண் உலகு அளித்த லான்.",
                "ஞாயிறு போற்றுதும் ஞாயிறு போற்றுதும்!",
                "காவிரி நாடன் திகிரிபோல் பொற்கோட்டு",
                "மேரு வலம் திரித லான்."
            ),
            transliterationLines = listOf(
                "Thingalaip pōṟṟudhum thingalaip pōṟṟudhum!",
                "Kongu alarthārc cenni kuḷirveṇ kudaipōndṟu...",
                "Ñāyiṟu pōṟṟudhum ñāyiṟu pōṟṟudhum!...",
                "Mēru valam thiridha lān."
            ),
            simpleMeaningTa = "தேன் நிறைந்த மலர் மாலையை அணிந்த சோழ மன்னனின் குளிர்ந்த வெண்கொற்றக் குடை போல, இந்த அழகிய உலகிற்கு இன்பமளிப்பதால் சந்திரனைப் போற்றுவோம்! பொன்மயமான மேரு மலையை வலம் வரும் காவிரி நாடனாகிய மன்னனின் ஆணைச் சக்கரம் போல உலகை இயக்கும் சூரியனைப் போற்றுவோம்!",
            detailedMeaningTa = "சிலப்பதிகாரத்தின் தொடக்க மங்கல வாழ்த்தாக அமைந்த இதில், இயற்கையின் பெருங்கொடையான சந்திரன், சூரியன், மழை ஆகியவற்றை உலக மாந்தர் வாழ்வோடு இணைத்துப் போற்றுகிறார் இளங்கோவடிகள்.",
            englishMeaning = "Praise we the gentle Moon that pours cool blessing upon this wide earth, resembling the cool white parasol of the Chola king! Praise we the Sun who circles golden Mount Meru like the royal discus of authority!",
            wordMeanings = listOf(
                VocabularyItem("திங்கள்", "சந்திரன் / நிலவு", "The Moon", "பெயர்ச்சொல்"),
                VocabularyItem("கொங்கு", "தேன் / மகரந்தம்", "Pollen / Honey", "பெயர்ச்சொல்"),
                VocabularyItem("சென்னி", "சோழ மன்னன் / தலை", "Chola Emperor", "பெயர்ச்சொல்"),
                VocabularyItem("ஞாயிறு", "சூரியன் / கதிரவன்", "The Sun", "பெயர்ச்சொல்"),
                VocabularyItem("திகிரி", "ஆணைச் சக்கரம்", "Wheel of authority / Discus", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "ஐம்பெருங்காப்பியம் (இயற்கை / அரசாட்சி)",
            tinaiOrThemeEn = "Great Epic (Nature / Governance)",
            thuraiOrContextTa = "காப்பியத்தின் தொடக்கமாகச் சந்திரன், சூரியன் மற்றும் மழையைப் போற்றி வாழ்த்துதல்.",
            thuraiOrContextEn = "Opening benediction to universal celestial nature.",
            contextEn = "Foremost verse of Tamil epic poetry by Prince-Ascetic Ilango Adigal.",
            sourceCitationTa = "சிலப்பதிகாரம் - புகார்க் காண்டம் - மங்கல வாழ்த்துப் பாடல்",
            sourceUrl = "https://www.tamildigitallibrary.in",
            relatedPoemIds = listOf("manimekalai_1", "thirukkural_1"),
            contentStatus = "verified",
            keywordsTa = listOf("திங்கள்", "ஞாயிறு", "சிலப்பதிகாரம்", "சோழன்", "இயற்கை"),
            keywordsEn = listOf("moon", "sun", "epic", "nature", "chola")
        ),

        // ==================== MANIMEKALAI (1 Item) ====================
        LiteraryItem(
            id = "manimekalai_1",
            workId = "manimekalai",
            workTitleTa = "மணிமேகலை",
            workTitleEn = "Manimekalai",
            poetTa = "சீத்தலைச் சாத்தனார்",
            poetEn = "Seethalai Sathanar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "epics",
            subCategory = "ஆபுத்திரன் திறம்",
            meterTa = "நிலைமண்டில ஆசிரியப்பா",
            poemNumber = "பாடல் 11",
            titleTa = "ஆற்றுநர்க்கு அளிப்போர் அறம்விலை பகர்வோர்",
            titleEn = "Feed the Hungry: The True Virtue of Life",
            poemLinesTa = listOf(
                "ஆற்றுநர்க்கு அளிப்போர் அறம்விலை பகர்வோர்;",
                "ஆற்றா மாக்கள் அரும்பசி களைவோர்",
                "மேற்றே உலகின் மெய்ந்நெறி வாழ்க்கை;",
                "உண்டி கொடுத்தோர் உயிர் கொடுத்தோரே!"
            ),
            transliterationLines = listOf(
                "Āṟṟunarkku aḷippōr aṟamvilai pagarvōr;",
                "Āṟṟā mākkaḷ arumbasi kaḷaivōr...",
                "Uṇdi koduthōr uyir koduthōrē!"
            ),
            simpleMeaningTa = "ஏற்கனவே உணவும் செல்வமும் உள்ளவர்களுக்குக் கொடுப்பவர்கள் அறத்தை விலைக்கு விற்பவர்கள் போன்றவர்; ஆனால், உணவின்றி வறுமையில் வாடும் எளிய மக்களின் பசியைத் தீர்ப்பவர்களே இவ்வுலகில் உண்மையான மெய்ந்நெறி வாழ்பவர்கள் ஆவர். பசித்தோருக்கு உணவு கொடுப்பவரே உயிரைக் காப்பாற்றிக் கொடுத்தவர் ஆவர்!",
            detailedMeaningTa = "பசிப்பிணி நீக்குவதே உலகிலேயே தலைசிறந்த மனிதநேய அறம் என்பதை மணிமேகலை காப்பியத்தின் ஆபுத்திரன் வரலாற்றின் மூலம் சாத்தனார் வலியுறுத்துகிறார்.",
            englishMeaning = "Those who give to the well-fed merely trade virtue for prestige. But those who relieve the agonizing hunger of the helpless live the true righteous path. They who bestow food are verily the givers of life itself!",
            wordMeanings = listOf(
                VocabularyItem("ஆற்றுநர்", "தாங்கும் வலிமையுடையோர் / வசதியானோர்", "The capable / prosperous", "பெயர்"),
                VocabularyItem("ஆற்றா மாக்கள்", "வறுமையில் வாடும் எளியோர்", "Helpless destitute people", "பெயர்"),
                VocabularyItem("களைவோர்", "துன்பத்தை நீக்குவோர்", "Those who eradicate suffering", "வினையாலணையும் பெயர்"),
                VocabularyItem("உண்டி", "உணவு", "Food / Nourishment", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "ஐம்பெருங்காப்பியம் (அறம் / வாழ்க்கை)",
            tinaiOrThemeEn = "Great Epic (Virtue / Life)",
            thuraiOrContextTa = "பசிப்பிணி நீக்கும் அமுதசுரபியின் வழி மணிமேகலை உலகிற்கு உணர்த்திய தலையாய பசி நிவாரண அறம்.",
            thuraiOrContextEn = "Philosophical proclamation on eradicating world hunger as the highest virtue.",
            contextEn = "Buddhist ethical epic championing social welfare and compassion.",
            sourceCitationTa = "மணிமேகலை - ஆபுத்திரன் திறன்",
            sourceUrl = "https://www.tamildigitallibrary.in",
            relatedPoemIds = listOf("silappathikaram_1", "purananuru_182"),
            contentStatus = "verified",
            keywordsTa = listOf("மணிமேகலை", "பசி", "உணவு", "அறம்", "உயிர்"),
            keywordsEn = listOf("manimekalai", "hunger", "food", "compassion", "life")
        ),

        // ==================== THOLKAPPIYAM (1 Item) ====================
        LiteraryItem(
            id = "tholkappiyam_payiram",
            workId = "tholkappiyam",
            workTitleTa = "தொல்காப்பியம்",
            workTitleEn = "Tholkappiyam",
            poetTa = "பனம்பாரனார்",
            poetEn = "Panambaranar",
            eraTa = "தொல்காப்பியக் காலம் (கி.மு. 500)",
            eraEn = "Ancient Era (500 BCE)",
            category = "other_classical",
            subCategory = "சிறப்புப் பாயிரம்",
            meterTa = "ஆசிரியப்பா",
            poemNumber = "பாயிரம் 1",
            titleTa = "வடவேங்கடம் தென்குமரி ஆயிடைத் தமிழ்",
            titleEn = "From Vengadam in the North to Kumari in the South",
            poemLinesTa = listOf(
                "வடவேங்கடம் தென்குமரி ஆயிடைத்",
                "தமிழ்கூறும் நல்லுலகத்து,",
                "வழக்கும் செய்யுளும் ஆயிரண்டின்",
                "ஒழுக்கத்து அமைந்த தொல்காப்பியம்."
            ),
            transliterationLines = listOf(
                "Vadavēṅgadam thenkumari āyidaith",
                "Thamizh-kūṟum nal-ulagathu...",
                "Ozhukkathu amaindha tholkāppiyam."
            ),
            simpleMeaningTa = "வடக்கே திருவேங்கட மலை முதல் தெற்கே கன்னியாகுமரி கடல் எல்லை வரை தமிழ் பேசும் நல்ல உலகத்தில், மக்கள் பேசும் பேச்சு வழக்கையும் இலக்கியச் செய்யுள் வழக்கையும் செம்மையாக ஆராய்ந்து ஒழுங்குபடுத்திய இலக்கணப் பேரிலக்கியமே தொல்காப்பியம் ஆகும்.",
            detailedMeaningTa = "தமிழின் தொன்மை வாய்ந்த நில எல்லையையும், மொழி வழக்குகளையும் பனம்பாரனார் தொல்காப்பியச் சிறப்புப் பாயிரத்தில் பதிவு செய்துள்ளார்.",
            englishMeaning = "In the noble realm where Tamil is spoken between Mount Vengadam in the north and Cape Kumari in the south, Tholkappiyam codifies both living spoken speech and classical poetic conventions.",
            wordMeanings = listOf(
                VocabularyItem("வடவேங்கடம்", "திருப்பதி மலை", "Vengadam hill boundary", "பெயர்"),
                VocabularyItem("தென்குமரி", "கன்னியாகுமரி", "Cape Comorin", "பெயர்"),
                VocabularyItem("வழக்கு", "மக்கள் பேசும் பேச்சு மொழி", "Spoken dialect / colloquial usage", "பெயர்"),
                VocabularyItem("செய்யுள்", "இலக்கியப் பாடல்", "Poetic classical verse", "பெயர்")
            ),
            tinaiOrThemeTa = "இலக்கணம் (கல்வி / ஞானம்)",
            tinaiOrThemeEn = "Grammar (Education / Wisdom)",
            thuraiOrContextTa = "தொல்காப்பிய நூலின் தொன்மையையும் தமிழ் நிலப்பரப்பின் எல்லையையும் பனம்பாரனார் பாயிரத்தில் விளக்கியது.",
            thuraiOrContextEn = "Prefatory verses mapping the ancient geographical and cultural boundaries of Tamilakam.",
            contextEn = "Foundational grammatical and literary treatise of the Tamil language.",
            sourceCitationTa = "தொல்காப்பியம் - சிறப்புப் பாயிரம் (பனம்பாரனார்)",
            contentStatus = "verified",
            keywordsTa = listOf("தொல்காப்பியம்", "வேங்கடம்", "குமரி", "தமிழ்", "இலக்கணம்"),
            keywordsEn = listOf("tholkappiyam", "grammar", "boundaries", "tamil", "linguistics")
        ),

        // ==================== THIRUVASAGAM (1 Item) ====================
        LiteraryItem(
            id = "thiruvasagam_1",
            workId = "thiruvasagam",
            workTitleTa = "திருவாசகம்",
            workTitleEn = "Thiruvasagam",
            poetTa = "மாணிக்கவாசகர்",
            poetEn = "Manikkavacakar",
            eraTa = "பக்தி இலக்கியக் காலம் (கி.பி. 9ம் நூற்றாண்டு)",
            eraEn = "Bhakti Era (9th Century CE)",
            category = "other_classical",
            subCategory = "சிவபுராணம்",
            meterTa = "ஆசிரியப்பா",
            poemNumber = "பாடல் 1",
            titleTa = "நமச்சிவாய வாழ்க நாதன் தாள் வாழ்க",
            titleEn = "Hail Holy Name, Hail Lord's Sacred Feet",
            poemLinesTa = listOf(
                "நமச்சிவாய வாழ்க! நாதன் தாள் வாழ்க!",
                "இமைப்பொழுதும் என் நெஞ்சில் நீங்காதான் தாள் வாழ்க!",
                "கோகழி ஆண்ட குருமணிதன் தாள் வாழ்க!",
                "ஆகமம் ஆகிநின்று அண்ணிப்பான் தாள் வாழ்க!"
            ),
            transliterationLines = listOf(
                "Namaccivāya vāzhga! Nāthan thāḷ vāzhga!",
                "Imaippozhudhum en neñjil nīngādhān thāḷ vāzhga!...",
                "Āgamam āginiṉṟu aṇṇippān thāḷ vāzhga!"
            ),
            simpleMeaningTa = "ஐந்தெழுத்து மந்திரமாகிய நமச்சிவாய வாழ்க! அகிலத்தின் தலைவனின் திருவடிகள் வாழ்க! ஒரு கண் இமைக்கும் நேரங்கூட என் நெஞ்சத்தை விட்டு நீங்காமல் உறையும் பேரொளியின் திருவடிகள் வாழ்க!",
            detailedMeaningTa = "மனித இதயத்தில் என்றும் உறையும் பரம்பொருளை உணர்ந்து மாணிக்கவாசகர் உருகிப் பாடிய தெய்வீக பக்திப் பாடல்.",
            englishMeaning = "Hail the sacred five-letter hymn! Hail the feet of the Lord! Hail the feet of Him who parts not from my heart even for the blink of an eye!",
            wordMeanings = listOf(
                VocabularyItem("இமைப்பொழுது", "கண் இமைக்கும் நேரம்", "Blink of an eye / instant", "காலப்பெயர்"),
                VocabularyItem("நீங்காதான்", "பிரியாதிருப்பவன்", "He who never departs", "வினையாலணையும் பெயர்")
            ),
            tinaiOrThemeTa = "பக்தி இலக்கியம் (ஞானம் / அன்பு)",
            tinaiOrThemeEn = "Devotional Hymns (Wisdom / Love)",
            thuraiOrContextTa = "இறைவனின் திருவருள் நெஞ்சில் நிலைத்திருப்பதை மாணிக்கவாசகர் போற்றியது.",
            thuraiOrContextEn = "Eulogy to the unbroken divine presence residing in the human heart.",
            contextEn = "Opening invocation of Sivapuranam celebrated for its lyric ecstasy.",
            sourceCitationTa = "திருவாசகம் - சிவபுராணம் (மாணிக்கவாசகர்)",
            contentStatus = "verified",
            keywordsTa = listOf("திருவாசகம்", "மாணிக்கவாசகர்", "நமச்சிவாய", "பக்தி", "நெஞ்சம்"),
            keywordsEn = listOf("thiruvasagam", "devotion", "hymn", "heart", "bhakti")
        ),

        // ==================== ATHICHUDI (1 Item) ====================
        LiteraryItem(
            id = "athichudi_1",
            workId = "athichudi",
            workTitleTa = "ஆத்திசூடி",
            workTitleEn = "Athichudi",
            poetTa = "ஔவையார்",
            poetEn = "Avvaiyar",
            eraTa = "சோழர் காலம் (கி.பி. 12ம் நூற்றாண்டு)",
            eraEn = "Chola Era (12th Century CE)",
            category = "other_classical",
            subCategory = "அறநெறி",
            meterTa = "ஓரடி வெண்பா வரிசை",
            poemNumber = "வரி 1-4",
            titleTa = "அறஞ்செய விரும்பு",
            titleEn = "Desire to Do Good; Cool Down Anger",
            poemLinesTa = listOf(
                "அறஞ்செய விரும்பு.",
                "ஆறுவது சினம்.",
                "இயல்வது கரவேல்.",
                "ஈவது விலக்கேல்."
            ),
            transliterationLines = listOf(
                "Aṟañceya virumbu.",
                "Āṟuvadhu sinam.",
                "Iyalvadhu karavēl.",
                "Īvadhu vilakkēl."
            ),
            simpleMeaningTa = "அறவழியில் நற்செயல்களைச் செய்ய எப்போதும் விரும்பு; எழும் கோபத்தை அடக்கிக் குளிரச்செய்; உன்னால் இயன்ற உதவியைப் பிறருக்கு மறைக்காமல் செய்; பிறருக்கு ஒருவன் கொடுக்கும் தானத்தைத் தடுத்து நிறுத்தாதே.",
            detailedMeaningTa = "அகர வரிசையில் சிறாருக்கும் பெரியோருக்கும் ஏற்ற வாழ்வியல் நீதிகளை எளிய தமிழ் வரிகளில் கற்பித்த ஔவையாரின் நீதிநூல்.",
            englishMeaning = "Desire earnestly to do righteous deeds. Cool your fiery anger. Conceal not what you are capable of giving. Hinder not the charity given by others.",
            wordMeanings = listOf(
                VocabularyItem("ஆறுவது", "குளிர்ச்சியடைவது / தணிவது", "Cooling down / Subduing", "தொழிற்பெயர்"),
                VocabularyItem("கரவேல்", "மறைக்காதே / ஒளியாதே", "Do not conceal", "எதிர்மறை வினைமுற்று"),
                VocabularyItem("விலக்கேல்", "தடுக்காதே", "Do not obstruct / hinder", "எதிர்மறை வினைமுற்று")
            ),
            tinaiOrThemeTa = "நீதி இலக்கியம் (அறம் / கல்வி)",
            tinaiOrThemeEn = "Didactic Poetry (Virtue / Education)",
            thuraiOrContextTa = "அன்றாட வாழ்வில் கடைப்பிடிக்க வேண்டிய நன்னெறிகளை அகர வரிசையில் ஔவையார் போதித்தல்.",
            thuraiOrContextEn = "Alphabetical moral maxims by poetess Avvaiyar for daily living.",
            contextEn = "Foundational moral primer taught to every Tamil student.",
            sourceCitationTa = "ஆத்திசூடி - ஔவையார்",
            contentStatus = "verified",
            keywordsTa = listOf("ஆத்திசூடி", "ஔவையார்", "அறம்", "சினம்", "ஈகை"),
            keywordsEn = listOf("athichudi", "avvaiyar", "virtue", "anger", "charity")
        ),

        // ==================== PLACEHOLDER DEMO CATALOGUE ENTRIES ====================
        LiteraryItem(
            id = "inna_narpathu_demo",
            workId = "inna_narpathu",
            workTitleTa = "இன்னா நாற்பது",
            workTitleEn = "Inna Narpathu",
            poetTa = "கபிலர்",
            poetEn = "Kapilar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "பதினெண்கீழ்க்கணக்கு",
            meterTa = "இன்னா வெண்பா",
            poemNumber = "மாதிரி / Demo 1",
            titleTa = "இன்னா நாற்பது - மாதிரிப் பதிவு",
            titleEn = "Inna Narpathu - Verified Content to be Added",
            poemLinesTa = listOf(
                "Verified source text to be added.",
                "சரிபார்க்கப்பட்ட மூலப் பாடல்கள் விரைவில் சேர்க்கப்படும்."
            ),
            transliterationLines = emptyList(),
            simpleMeaningTa = "இன்னா நாற்பது நூலின் முழுமையான சரிபார்க்கப்பட்ட செவ்வியல் உரைகளும் பாடல்களும் அடுத்த பதிப்பில் இணைக்கப்பட உள்ளன.",
            detailedMeaningTa = "இப்பாடல் தற்போது மாதிரிப் பதிவாகக் காட்டப்படுகிறது (DEMO / CONTENT TO BE VERIFIED).",
            englishMeaning = "Full verified verses and commentaries for Inna Narpathu are currently being curated and will be integrated.",
            wordMeanings = emptyList(),
            tinaiOrThemeTa = "பதினெண்கீழ்க்கணக்கு (அறம்)",
            tinaiOrThemeEn = "Ethics (Virtue)",
            thuraiOrContextTa = "மாதிரிப் பதிவு (சரிபார்க்கப்பட வேண்டிய உள்ளடக்கம்)",
            thuraiOrContextEn = "Demo Entry (Content to be verified)",
            contextEn = "Verified source text and commentary to be added.",
            sourceCitationTa = "Source information to be added",
            contentStatus = "placeholder",
            keywordsTa = listOf("மாதிரி", "இன்னா நாற்பது"),
            keywordsEn = listOf("demo", "placeholder")
        ),
        LiteraryItem(
            id = "civaka_cintamani_demo",
            workId = "civaka_chintamani",
            workTitleTa = "சீவக சிந்தாமணி",
            workTitleEn = "Civaka Cintamani",
            poetTa = "திருத்தக்கதேவர்",
            poetEn = "Thirutthakkadevar",
            eraTa = "சோழர் காலம்",
            eraEn = "Chola Era",
            category = "epics",
            subCategory = "ஐம்பெருங்காப்பியங்கள்",
            meterTa = "விருத்தப்பா",
            poemNumber = "மாதிரி / Demo 1",
            titleTa = "சீவக சிந்தாமணி - மாதிரிப் பதிவு",
            titleEn = "Civaka Cintamani - Verified Content to be Added",
            poemLinesTa = listOf(
                "Verified source text to be added.",
                "சரிபார்க்கப்பட்ட மூலப் பாடல்கள் விரைவில் சேர்க்கப்படும்."
            ),
            transliterationLines = emptyList(),
            simpleMeaningTa = "சீவக சிந்தாமணி பெருங்காப்பியத்தின் சரிபார்க்கப்பட்ட பாடல்களும் உரைகளும் விரைவில் இணைக்கப்படும்.",
            detailedMeaningTa = "இப்பதிவு மாதிரி உள்ளடக்கமாகும் (DEMO / CONTENT TO BE VERIFIED).",
            englishMeaning = "Authentic verses and commentary for Civaka Cintamani are scheduled for verification and inclusion.",
            wordMeanings = emptyList(),
            tinaiOrThemeTa = "ஐம்பெருங்காப்பியம் (வாழ்க்கை)",
            tinaiOrThemeEn = "Grand Epic (Life)",
            thuraiOrContextTa = "மாதிரிப் பதிவு",
            thuraiOrContextEn = "Demo Entry",
            contextEn = "Verified source text to be added.",
            sourceCitationTa = "Source information to be added",
            contentStatus = "placeholder",
            keywordsTa = listOf("மாதிரி", "சீவக சிந்தாமணி"),
            keywordsEn = listOf("demo", "placeholder")
        )
    )
}
