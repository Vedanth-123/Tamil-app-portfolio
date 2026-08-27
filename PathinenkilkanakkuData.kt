package com.example.data.repository.literature

import com.example.data.model.LiteraryItem
import com.example.data.model.PoemQuizQuestion
import com.example.data.model.VocabularyItem

object PathinenkilkanakkuData {

    val items: List<LiteraryItem> = listOf(
        // ==================== THIRUKKURAL (10 Items) ====================
        LiteraryItem(
            id = "thirukkural_1",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம் (கி.மு. 31)",
            eraEn = "Post-Sangam Era (31 BCE)",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - கடவுள் வாழ்த்து",
            meterTa = "குறள் வெண்பா",
            meterEn = "Kural Venba (Couplet)",
            poemNumber = "குறள் 1",
            titleTa = "அகர முதல எழுத்தெல்லாம்",
            titleEn = "A Leads the Alphabet; The Primal Being Leads the World",
            poemLinesTa = listOf(
                "அகர முதல எழுத்தெல்லாம் ஆதி",
                "பகவன் முதற்றே உலகு."
            ),
            transliterationLines = listOf(
                "Agara mudhala ezhuthellām ādhi",
                "Bagavan mudhaṟṟē ulagu."
            ),
            simpleMeaningTa = "எழுத்துக்கள் எல்லாம் 'அ' என்னும் எழுத்தை முதலாகக் கொண்டு தொடங்குகின்றன; அதுபோல இந்த உலகம் ஆதிபகவனாகிய மூலமுதலை முதலாகக் கொண்டு இயங்குகிறது.",
            detailedMeaningTa = "மொழிக்கு முதலெழுத்தான 'அ' எவ்வாறு அடிப்படையாக அமைகிறதோ, அவ்வாறே உலகத்து உயிர்கள் அனைத்துக்கும் மூல முதற்பொருளான பரம்பொருள் அடிப்படையாக அமைகிறது.",
            englishMeaning = "As the letter 'A' is the first of all letters, so the Eternal Supreme Lord is the foremost origin of all worlds.",
            wordMeanings = listOf(
                VocabularyItem("அகர", "அ என்னும் எழுத்து", "The phonetic vowel 'A'", "பெயர்ச்சொல்"),
                VocabularyItem("முதல", "தொடக்கமாகக் கொண்டவை", "Having as the beginning", "குறிப்பு வினைமுற்று"),
                VocabularyItem("ஆதிபகவன்", "முதன்மையான இறைவன் / பரம்பொருள்", "The Primal Lord", "பெயர்ச்சொல்"),
                VocabularyItem("முதற்றே", "முதலாக உடையதே", "Has as the origin", "குறிப்பு வினை")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (ஞானம் / அறம்)",
            tinaiOrThemeEn = "Ethics (Wisdom / Virtue)",
            thuraiOrContextTa = "திருக்குறளின் தொடக்கமாக அனைத்து உலகியல் தத்துவங்களுக்கும் மூலமான பரம்பொருளைப் போற்றுதல்.",
            thuraiOrContextEn = "Opening invokation setting the philosophical foundation of universal human life.",
            contextEn = "First couplet of Thirukkural revered worldwide for its non-sectarian universalism.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 1 (கடவுள் வாழ்த்து) - குறள் 1",
            sourceUrl = "https://www.tamildigitallibrary.in",
            relatedPoemIds = listOf("thirukkural_2", "thirukkural_391"),
            quizQuestions = listOf(
                PoemQuizQuestion(
                    questionTa = "திருக்குறளின் முதல் குறளில் 'அகர' என்பது எதனைக் குறிக்கிறது?",
                    questionEn = "What does 'Agara' in Kural 1 signify?",
                    optionsTa = listOf("'அ' என்ற முதல் எழுத்து", "அகில உலகம்", "அன்பு", "அறிவு"),
                    correctIndex = 0,
                    explanationTa = "எழுத்துக்களுக்கெல்லாம் தொடக்கமாக விளங்கும் 'அ' என்னும் முதலெழுத்தை இது குறிக்கிறது."
                )
            ),
            audioDurationSeconds = 25,
            contentStatus = "verified",
            keywordsTa = listOf("அகரம்", "எழுத்து", "ஆதிபகவன்", "உலகு", "ஞானம்"),
            keywordsEn = listOf("alphabet", "origin", "supreme", "world", "wisdom")
        ),
        LiteraryItem(
            id = "thirukkural_2",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - கடவுள் வாழ்த்து",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 2",
            titleTa = "கற்றதனால் ஆய பயன்கொல்",
            titleEn = "What is the Fruit of Learning Without Reverence?",
            poemLinesTa = listOf(
                "கற்றதனால் ஆய பயன்கொல் வாலறிவன்",
                "நற்றாள் தொழாஅர் எனின்."
            ),
            transliterationLines = listOf(
                "Kaṟṟadhanāl āya payankol vālaṟivan",
                "Naṟṟāḷ thozhā'ar enin."
            ),
            simpleMeaningTa = "தூய அறிவு வடிவாய் விளங்கும் மூல முதற்பொருளின் திருவடிகளைத் தொழாதவரானால், அவர் நூல்களைக் கற்றதனால் அடைந்த பயன் என்ன?",
            detailedMeaningTa = "கல்வியின் உண்மையான நோக்கம் தூய அறிவையும் நற்பண்புகளையும் உணர்ந்து பணிவுடன் வாழ்வதே என்பதை உணர்த்தும் குறள்.",
            englishMeaning = "What value is there in all your scholarship if you revere not the worthy feet of the Pure All-Knowing One?",
            wordMeanings = listOf(
                VocabularyItem("வாலறிவன்", "தூய அறிவு வடிவானவன்", "One who is pure, spotless wisdom", "பெயர்"),
                VocabularyItem("நற்றாள்", "நல்ல திருவடிகள்", "Benevolent holy feet", "பண்புத்தொகை"),
                VocabularyItem("பயன்கொல்", "என்ன பயன்?", "What fruit / outcome?", "இடைச்சொல்")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (கல்வி / ஞானம்)",
            tinaiOrThemeEn = "Ethics (Education / Wisdom)",
            thuraiOrContextTa = "கற்ற கல்வியின் பயன் நற்பண்புடனும் பணிவுடனும் வாழ்வதே என வலியுறுத்தல்.",
            thuraiOrContextEn = "Explaining that true scholarship culminates in humility and ethical reverence.",
            contextEn = "Couplet highlighting spiritual grounding behind secular learning.",
            sourceCitationTa = "திருக்குறள் - குறள் 2",
            contentStatus = "verified",
            keywordsTa = listOf("கல்வி", "அறிவு", "பயன்", "வாலறிவன்", "பணிவு"),
            keywordsEn = listOf("learning", "wisdom", "humility", "virtue", "education")
        ),
        LiteraryItem(
            id = "thirukkural_3",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - கடவுள் வாழ்த்து",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 3",
            titleTa = "மலர்மிசை ஏகினான் மாணடி",
            titleEn = "Long Live Those Who Dwell on Pure Thoughts",
            poemLinesTa = listOf(
                "மலர்மிசை ஏகினான் மாணடி சேர்ந்தார்",
                "நிலமிசை நீடுவாழ் வார்."
            ),
            transliterationLines = listOf(
                "Malar-misai ēginān māṇadi sērndhār",
                "Nilamisai nīduvāzh vār."
            ),
            simpleMeaningTa = "அன்பர்களின் உள்ளமாகிய தாமரை மலரில் வீற்றிருக்கும் இறைவனின் மாட்சிமைமிக்க திருவடிகளைப் போற்றி வாழ்பவர்கள், இவ்வுலகில் புகழோடு நீண்ட காலம் வாழ்வார்கள்.",
            detailedMeaningTa = "தூய இதயத்தில் வாழும் நற்பண்புகளைப் பற்றிக்கொண்டு வாழ்வோரே இம்மண்ணில் நிலைத்த வாழ்வைப் பெறுவர்.",
            englishMeaning = "Those who unite their minds with the sacred feet of Him who dwells within the lotus of the heart shall thrive long and gloriously upon earth.",
            wordMeanings = listOf(
                VocabularyItem("மலர்மிசை", "உள்ளத் தாமரையின் மேல்", "Upon the lotus heart", "இடப்பெயர்"),
                VocabularyItem("மாணடி", "மாட்சிமைமிக்க பாதங்கள்", "Glorious feet", "பண்புத்தொகை"),
                VocabularyItem("நீடுவாழ்வார்", "நீண்ட காலம் நிலைத்து வாழ்வர்", "Shall live long in glory", "வினைமுற்று")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (வாழ்க்கை / அறம்)",
            tinaiOrThemeEn = "Ethics (Life / Virtue)",
            thuraiOrContextTa = "நற்பண்புகளை இதயத்தில் நிலைநிறுத்தி வாழ்வோரின் சிறப்பைக் கூறுதல்.",
            thuraiOrContextEn = "Blessing long enduring glory to those with pure ethical hearts.",
            contextEn = "Universal moral guidance on lasting legacy and inner peace.",
            sourceCitationTa = "திருக்குறள் - குறள் 3",
            contentStatus = "verified",
            keywordsTa = listOf("உள்ளம்", "புகழ்", "வாழ்வு", "அறம்", "நற்பண்பு"),
            keywordsEn = listOf("heart", "glory", "longevity", "virtue", "peace")
        ),
        LiteraryItem(
            id = "thirukkural_31",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - அறன் வலியுறுத்தல்",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 31",
            titleTa = "சிறப்பீனும் செல்வமும் ஈனும்",
            titleEn = "Virtue Yields Honor and Wealth",
            poemLinesTa = listOf(
                "சிறப்பீனும் செல்வமும் ஈனும் அறத்தினூங்கு",
                "ஆக்கம் எவனோ உயிர்க்கு."
            ),
            transliterationLines = listOf(
                "Siṟappīnum selvamum īnum aṟaththinoonku",
                "Ākkam evanō uyirkku."
            ),
            simpleMeaningTa = "அறமானது ஒருவனுக்கு நிலைத்த புகழையும் தரும்; குறையாத செல்வத்தையும் தரும். ஆகவே, அந்த அறத்தை விட உயிருக்கு ஆக்கம் தரக்கூடிய சிறந்த பொருள் வேறு எதுவுமில்லை.",
            detailedMeaningTa = "அறவழியே சிறந்த ஆக்கத்தையும் நிலைத்த நன்மையையும் தரும் என்பதை வலியுறுத்தும் குறள்.",
            englishMeaning = "Virtue yields lasting honor and righteous wealth; what greater gain can there be for a living soul than steadfast virtue?",
            wordMeanings = listOf(
                VocabularyItem("சிறப்பு", "மேலான புகழ் / நற்பேறு", "High glory / distinction", "பெயர்"),
                VocabularyItem("ஈனும்", "கொடுக்கும் / தரும்", "Will yield / bestow", "வினைமுற்று"),
                VocabularyItem("ஆக்கம்", "வளர்ச்சி / நன்மை", "Elevation / Wealth", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (அறம்)",
            tinaiOrThemeEn = "Ethics (Virtue)",
            thuraiOrContextTa = "அறத்தின் பெருமையையும் அது தரும் அழியாத நன்மைகளையும் எடுத்துரைத்தல்.",
            thuraiOrContextEn = "Affirming that righteousness is the highest yield for every living human.",
            contextEn = "Foundational ethic of Thirukkural's Chapter on the Power of Virtue.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 4 - குறள் 31",
            contentStatus = "verified",
            keywordsTa = listOf("அறம்", "செல்வம்", "புகழ்", "ஆக்கம்", "வள்ளுவர்"),
            keywordsEn = listOf("virtue", "wealth", "glory", "elevation", "righteousness")
        ),
        LiteraryItem(
            id = "thirukkural_71",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - அன்புடைமை",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 71",
            titleTa = "அன்பிற்கும் உண்டோ அடைக்குந்தாழ்",
            titleEn = "Can Any Bolt Bar the Gates of Love?",
            poemLinesTa = listOf(
                "அன்பிற்கும் உண்டோ அடைக்குந்தாழ் ஆர்வலர்",
                "புண்கண்நீர் பூசல் தரும்."
            ),
            transliterationLines = listOf(
                "Anbiṟkum uṇdō adaikkundhāzh ārvalar",
                "Puṇkaṇnīr pūsal tharum."
            ),
            simpleMeaningTa = "அன்பைப் பூட்டி வைக்கக்கூடிய கதவின் தாழ்ப்பாள் ஏதேனும் உண்டோ? இல்லை; அன்புடையவரின் துன்பத்தைக் காணும்போது கண்களில் வழியும் கண்ணீர்த் துளிகளே உள்ளிருக்கும் அன்பை வெளிப்படுத்திவிடும்.",
            detailedMeaningTa = "அன்பை மறைக்க முடியாது; பிறர் துன்பம் கண்டு உருகும் கண்ணீரே அன்பின் அடையாளமாக வெளிப்பட்டுவிடும்.",
            englishMeaning = "Can any bolt shut tight the door of love? The tender tears of sympathy from loving eyes will proclaim it to the world.",
            wordMeanings = listOf(
                VocabularyItem("அடைக்குந்தாழ்", "அடைக்கும் தாழ்ப்பாள்", "Locking bolt / bar", "வினைத்தொகை"),
                VocabularyItem("ஆர்வலர்", "அன்புடையவர்கள்", "Those filled with affection", "பெயர்"),
                VocabularyItem("புண்கண்நீர்", "துன்பத்தால் வரும் கண்ணீர்", "Tears of sorrow / compassion", "பண்பு"),
                VocabularyItem("பூசல்", "வெளிப்படையான அறிவிப்பு", "Open revelation / announcement", "தொழிற்பெயர்")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (அன்பு)",
            tinaiOrThemeEn = "Ethics (Love)",
            thuraiOrContextTa = "உள்ளத்து அன்பின் அடக்க முடியாத வெளிப்பாட்டைக் கூறுதல்.",
            thuraiOrContextEn = "Stating that true compassionate love cannot be concealed.",
            contextEn = "Iconic couplet defining natural human empathy and love.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 8 - குறள் 71",
            contentStatus = "verified",
            keywordsTa = listOf("அன்பு", "கண்ணீர்", "இரக்கம்", "தாழ்ப்பாள்", "நெஞ்சம்"),
            keywordsEn = listOf("love", "compassion", "tears", "empathy", "heart")
        ),
        LiteraryItem(
            id = "thirukkural_72",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - அன்புடைமை",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 72",
            titleTa = "அன்பிலார் எல்லாம் தமக்குரியர்",
            titleEn = "The Loveless Claim All; The Loving Give Their Very Bones",
            poemLinesTa = listOf(
                "அன்பிலார் எல்லாம் தமக்குரியர் அன்புடையார்",
                "என்பும் உரியர் பிறர்க்கு."
            ),
            transliterationLines = listOf(
                "Anbilār ellām thamakkuriyar anbudaiyār",
                "Enbum uriyar piṟarkku."
            ),
            simpleMeaningTa = "அன்பு இல்லாதவர்கள் எல்லாப் பொருள்களும் தமக்கே உரியது என்று எண்ணுவர்; அன்பு உடையவர்களோ தம் உடம்பின் எலும்பையும் பிறருக்காகத் தியாகம் செய்ய உரியவர்களாய் இருப்பர்.",
            detailedMeaningTa = "சுயநலமும் தியாகமும் மனிதர்களை எவ்வாறு வேறுபடுத்துகின்றன என்பதை விளக்கும் வள்ளுவ வாக்கு.",
            englishMeaning = "The loveless claim everything belongs to themselves alone; but those who love surrender even their very bones for others.",
            wordMeanings = listOf(
                VocabularyItem("அன்பிலார்", "அன்பு இல்லாதவர்", "Those without love", "பெயர்"),
                VocabularyItem("என்பு", "உடலின் எலும்பு / உடம்பு", "Bones / physical self", "பெயர்ச்சொல்"),
                VocabularyItem("உரியர்", "உரிமையுடையவர்", "Belonging / dedicated to", "குறிப்பு வினைமுற்று")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (அன்பு / வாழ்க்கை)",
            tinaiOrThemeEn = "Ethics (Love / Life)",
            thuraiOrContextTa = "அன்புடையாரின் எல்லையற்ற தியாகப் பண்பைப் போற்றுதல்.",
            thuraiOrContextEn = "Eulogizing the supreme self-surrender of loving individuals.",
            contextEn = "Celebrated worldwide for articulating altruism.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 8 - குறள் 72",
            contentStatus = "verified",
            keywordsTa = listOf("அன்பு", "தியாகம்", "எலும்பு", "பிறர்", "மனிதநேயம்"),
            keywordsEn = listOf("love", "sacrifice", "altruism", "selflessness", "giving")
        ),
        LiteraryItem(
            id = "thirukkural_101",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "அறத்துப்பால் - செய்ந்நன்றியறிதல்",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 101",
            titleTa = "செய்யாமல் செய்த உதவிக்கு",
            titleEn = "Help Rendered Without Prior Obligation",
            poemLinesTa = listOf(
                "செய்யாமல் செய்த உதவிக்கு வையகமும்",
                "வானகமும் ஆற்றல் அரிது."
            ),
            transliterationLines = listOf(
                "Seyyāmal seydha udhavikku vaiyagamum",
                "Vānagamum āṟṟal aridhu."
            ),
            simpleMeaningTa = "தான் முன்பு எந்த உதவியும் செய்யாதிருந்தும் தனக்கு ஒருவர் செய்த உதவிக்கு, பூலோகத்தையும் விண்ணுலகத்தையும் கைம்மாறாகக் கொடுத்தாலும் ஈடாகாது.",
            detailedMeaningTa = "எதிர்பார்ப்பின்றி செய்யப்படும் தக்க சமயத்து உதவியின் மதிப்பை உலகங்களோடும் ஒப்பிட முடியாது.",
            englishMeaning = "A timely help rendered when no prior help was done cannot be repaid even by offering the earth and heaven together.",
            wordMeanings = listOf(
                VocabularyItem("செய்யாமல்", "முன்பு உதவி செய்யாத நிலையில்", "Without prior assistance", "வினையெச்சம்"),
                VocabularyItem("வையகம்", "பூமி / இவ்வுலகம்", "Earth / World", "பெயர்ச்சொல்"),
                VocabularyItem("ஆற்றல் அரிது", "ஈடாகக் கொடுக்க இயலாது", "Difficult to match / repay", "குறிப்பு வினை")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (அறம் / நட்பு)",
            tinaiOrThemeEn = "Ethics (Virtue / Friendship)",
            thuraiOrContextTa = "நன்றியுணர்வின் மேன்மையை விளக்குதல்.",
            thuraiOrContextEn = "Elucidating the priceless magnitude of unprompted gratitude.",
            contextEn = "Opening couplet of Thirukkural's chapter on Gratitude.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 11 - குறள் 101",
            contentStatus = "verified",
            keywordsTa = listOf("உதவி", "நன்றி", "வையகம்", "வானகம்", "கைம்மாறு"),
            keywordsEn = listOf("gratitude", "help", "earth", "heaven", "repayment")
        ),
        LiteraryItem(
            id = "thirukkural_391",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "பொருட்பால் - கல்வி",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 391",
            titleTa = "கற்க கசடறக் கற்பவை",
            titleEn = "Learn Flawlessly, Then Walk According to That Learning",
            poemLinesTa = listOf(
                "கற்க கசடறக் கற்பவை கற்றபின்",
                "நிற்க அதற்குத் தக."
            ),
            transliterationLines = listOf(
                "Kaṟka kasa daṟak kaṟpavai kaṟṟapin",
                "Niṟka adhaṟkuth thaga."
            ),
            simpleMeaningTa = "கற்கத் தகுந்த நூல்களைக் குற்றமறத் தெளிவாகக் கற்க வேண்டும்; அவ்வாறு கற்ற பிறகு, கற்ற அக்கல்விக்கு ஏற்றவாறு நல்வழியில் நடக்க வேண்டும்.",
            detailedMeaningTa = "கல்வியின் முழுமை வெறும் ஏட்டுச் சுரைக்காயில் இல்லை; கற்றபடி வாழ்ந்து காட்டுவதிலேயே அதன் விழுப்பம் அடங்கியுள்ளது.",
            englishMeaning = "Learn thoroughly whatever is worthy of learning, free from error; and having learned, abide steadfastly by that noble learning.",
            wordMeanings = listOf(
                VocabularyItem("கசடற", "குற்றமற / சந்தேகமின்றி", "Flawlessly / without doubts", "வினையெச்சம்"),
                VocabularyItem("கற்பவை", "கற்க வேண்டிய நல்ல நூல்கள்", "Subjects worthy of study", "வினையாலணையும் பெயர்"),
                VocabularyItem("நிற்க", "அதன்படி நடப்பாயாக", "Stand / Live accordingly", "வியங்கோள் வினைமுற்று")
            ),
            tinaiOrThemeTa = "பொருட்பால் (கல்வி)",
            tinaiOrThemeEn = "Wealth & Society (Education)",
            thuraiOrContextTa = "கல்வி கற்கும் முறையையும் கற்றபடி வாழும் ஒழுக்கத்தையும் கூறுதல்.",
            thuraiOrContextEn = "Prescribing pristine standards for education and ethical practice.",
            contextEn = "Global universal educational maxim.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 40 - குறள் 391",
            contentStatus = "verified",
            keywordsTa = listOf("கல்வி", "கற்க", "கசடற", "ஒழுக்கம்", "வாழ்க்கை"),
            keywordsEn = listOf("education", "learning", "excellence", "discipline", "practice")
        ),
        LiteraryItem(
            id = "thirukkural_781",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "பொருட்பால் - நட்பு",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 781",
            titleTa = "செயற்கரிய யாவுள நட்பின்",
            titleEn = "What is Harder to Win Than True Friendship?",
            poemLinesTa = listOf(
                "செயற்கரிய யாவுள நட்பின் அதுபோல்",
                "வினைக்கரிய யாவுள காப்பு."
            ),
            transliterationLines = listOf(
                "Seyarkariya yāvula natpin adhupōl",
                "Vinaikkariya yāvula kāppu."
            ),
            simpleMeaningTa = "சம்பாதிப்பதற்கு அருமையானவற்றில் நட்பை விட அருமையானது எதுவுமில்லை; தொழில் செய்வதற்கு அதுபோலப் பாதுகாப்பானது வேறு எதுவுமில்லை.",
            detailedMeaningTa = "உண்மையான நட்பின் வலிமையையும், அது வாழ்வில் தரும் பாதுகாப்பையும் தெளிவுபடுத்தும் குறள்.",
            englishMeaning = "What is harder to gain than noble friendship? And what offers better shield and security in any undertaking?",
            wordMeanings = listOf(
                VocabularyItem("செயற்கரிய", "செய்வதற்கு அரியது", "Rare / Difficult to acquire", "பண்பு"),
                VocabularyItem("காப்பு", "பாதுகாப்பு / கவசம்", "Shield / Protection", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "பொருட்பால் (நட்பு)",
            tinaiOrThemeEn = "Wealth & Society (Friendship)",
            thuraiOrContextTa = "நட்பின் வலிமையையும் பாதுகாப்பையும் உணர்த்துதல்.",
            thuraiOrContextEn = "Affirming true friendship as the ultimate protective shield.",
            contextEn = "Opening couplet of Thirukkural's chapter on Friendship.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 79 - குறள் 781",
            contentStatus = "verified",
            keywordsTa = listOf("நட்பு", "தோழமை", "பாதுகாப்பு", "காப்பு", "பொருட்பால்"),
            keywordsEn = listOf("friendship", "protection", "shield", "society", "loyalty")
        ),
        LiteraryItem(
            id = "thirukkural_1101",
            workId = "thirukkural",
            workTitleTa = "திருக்குறள்",
            workTitleEn = "Thirukkural",
            poetTa = "திருவள்ளுவர்",
            poetEn = "Thiruvalluvar",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "காமத்துப்பால் - புணர்ச்சி மகிழ்தல்",
            meterTa = "குறள் வெண்பா",
            poemNumber = "குறள் 1101",
            titleTa = "கண்டுகேட்டு உண்டுயிர்த்து",
            titleEn = "All Five Senses of Delight",
            poemLinesTa = listOf(
                "கண்டுகேட்டு உண்டுயிர்த்து உற்றறியும் ஐம்புலனும்",
                "ஒண்டொடி கண்ணே உள."
            ),
            transliterationLines = listOf(
                "Kaṇdukēttu uṇduyirthu uṟṟaṟiyum aimpulanam",
                "Oṇdodi kaṇṇē uḷa."
            ),
            simpleMeaningTa = "கண்ணால் பார்த்தல், காதால் கேட்டல், நாவால் சுவைத்தல், மூக்கால் நுகர்தல், மெய்யால் தொட்டு உணர்தல் ஆகிய ஐந்து புலன்களின் இன்பங்களும் ஒளிவீசும் வளையல்களை அணிந்த என் காதலியிடம் ஒருங்கே உள்ளன.",
            detailedMeaningTa = "ஐம்புலன்களின் முழுமையான இன்ப வடிவமாகத் தன் தலைவியைப் போற்றி மகிழும் தலைவனின் காதல் கூற்று.",
            englishMeaning = "The fivefold senses of seeing, hearing, tasting, smelling, and touching—all these delights dwell combined in this radiant-braceleted maiden.",
            wordMeanings = listOf(
                VocabularyItem("உயிர்த்தல்", "நுகர்தல் / மூச்சுவிடுதல்", "Smelling fragrance / breathing", "தொழிற்பெயர்"),
                VocabularyItem("ஒண்டொடி", "ஒளிரும் வளையல் அணிந்தவள்", "Maiden adorned with luminous bangles", "அன்மொழித்தொகை")
            ),
            tinaiOrThemeTa = "காமத்துப்பால் (அன்பு)",
            tinaiOrThemeEn = "Love (Kamathuppal)",
            thuraiOrContextTa = "தலைவன் தலைவியிடம் ஐம்புலன் இன்பமும் ஒருங்கே அமைந்திருப்பதைக் கண்டு மகிழ்ந்தது.",
            thuraiOrContextEn = "The hero extols the divine joy of all five senses in his beloved.",
            contextEn = "Classic aesthetic ode from Thirukkural's Book of Love.",
            sourceCitationTa = "திருக்குறள் - அதிகாரம் 111 - குறள் 1101",
            contentStatus = "verified",
            keywordsTa = listOf("ஐம்புலன்", "காதல்", "ஒண்டொடி", "இன்பம்", "வள்ளுவர்"),
            keywordsEn = listOf("senses", "love", "bangles", "beauty", "delight")
        ),

        // ==================== NALADIYAR (3 Items) ====================
        LiteraryItem(
            id = "naladiyar_131",
            workId = "naladiyar",
            workTitleTa = "நாலடியார்",
            workTitleEn = "Naladiyar",
            poetTa = "சமண முனிவர்கள்",
            poetEn = "Jain Ascetic Poets",
            eraTa = "சங்க மருவிய காலம் (கி.பி. 5-7ம் நூற்றாண்டு)",
            eraEn = "Post-Sangam Era (5th-7th Century CE)",
            category = "pathinenkilkanakku",
            subCategory = "கல்வி அதிகாரம்",
            meterTa = "நேரிசை வெண்பா",
            poemNumber = "பாடல் 131",
            titleTa = "கல்வி கரையில கற்பவர் நாள்சில",
            titleEn = "Learning is Shoreless, Our Days Are Few",
            poemLinesTa = listOf(
                "கல்வி கரையில; கற்பவர் நாள்சில;",
                "மெல்ல நினைப்பின் பிணிபல; தெள்ளிதின்",
                "ஆராய்ந்து அமைவுடைய கற்பவே, நீர்ஒழியப்",
                "பால்உண் குருகின் தெரிந்து."
            ),
            transliterationLines = listOf(
                "Kalvi karaiyila; kaṟpavar nāḷsila;",
                "Mella ninaippin piṇibala; theḷḷidhin...",
                "Pāl-uṇ kurugin therindhu."
            ),
            simpleMeaningTa = "கற்க வேண்டிய கல்வியோ எல்லையற்ற கடற்கரை போன்றது; ஆயின் மனிதன் வாழும் வாழ்நாட்களோ மிகக் குறைவானவை; அதிலும் ஆராய்ந்து பார்த்தால் நோய்களும் இடர்களும் பல. எனவே, நீரைக் கலந்து வைத்தாலும் நீரை விடுத்துப் பாலை மட்டும் பிரித்துக் குடிக்கும் அன்னப் பறவை போல, நூல்களில் உள்ள சிறந்த நற்கருத்துக்களை மட்டும் ஆராய்ந்து கற்க வேண்டும்.",
            detailedMeaningTa = "அன்னப் பறவை உருவகத்தின் மூலம், அளவற்ற நூல்களிலிருந்து சாரமான நன்னெறிகளை மட்டுமே தேர்ந்தெடுத்துப் பயில வேண்டும் என உணர்த்தும் நாலடி வெண்பா.",
            englishMeaning = "Learning has no shore; the days of a learner are few; when gently weighed, illnesses and obstacles abound. Therefore, like the wise swan that separates and drinks only pure milk leaving the water behind, diligently choose and master only the essential virtues.",
            wordMeanings = listOf(
                VocabularyItem("கரையில", "எல்லையற்றவை", "Shoreless / Boundless", "குறிப்பு வினைமுற்று"),
                VocabularyItem("பிணி", "நோய் / இடர்கள்", "Illnesses / Hindrances", "பெயர்ச்சொல்"),
                VocabularyItem("குருகு", "அன்னப் பறவை / கொக்கு", "Swan bird", "பெயர்ச்சொல்"),
                VocabularyItem("தெள்ளிதின்", "தெளிவாக", "Clearly / With discernment", "வினையெச்சம்")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (கல்வி / ஞானம்)",
            tinaiOrThemeEn = "Ethics (Education / Wisdom)",
            thuraiOrContextTa = "மனித வாழ்வின் சுருக்கத்தையும், சிறந்த நன்னூல்களைத் தேர்ந்தெடுத்துக் கற்கும் அவசியத்தையும் கூறுதல்.",
            thuraiOrContextEn = "Urging scholars to filter knowledge and assimilate supreme virtues like the swan.",
            contextEn = "One of the most widely quoted verses on lifelong discerning scholarship.",
            sourceCitationTa = "நாலடியார் - பாடல் 131 (கல்வி அதிகாரம்)",
            sourceUrl = "https://www.tamildigitallibrary.in",
            relatedPoemIds = listOf("thirukkural_391", "naladiyar_1"),
            contentStatus = "verified",
            keywordsTa = listOf("கல்வி", "அன்னம்", "வாழ்நாள்", "ஞானம்", "நாலடியார்"),
            keywordsEn = listOf("education", "swan", "wisdom", "discernment", "time")
        ),
        LiteraryItem(
            id = "naladiyar_1",
            workId = "naladiyar",
            workTitleTa = "நாலடியார்",
            workTitleEn = "Naladiyar",
            poetTa = "சமண முனிவர்கள்",
            poetEn = "Jain Ascetic Poets",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "செல்வ நிலையாமை",
            meterTa = "நேரிசை வெண்பா",
            poemNumber = "பாடல் 1",
            titleTa = "அறுசுவை உண்டி அமர்ந்தில்லாள் ஊட்ட",
            titleEn = "Impermanence of Earthly Riches",
            poemLinesTa = listOf(
                "அறுசுவை உண்டி அமர்ந்தில்லாள் ஊட்ட,",
                "மறுசிகை நீட்டிய மன்னரும், கூற்றம்",
                "தெறுசுடர்க் கால்பற்றிக் கொண்டக்கால், போய்த்",
                "தம்உடம்பு அன்றித் தமர்இலரே!"
            ),
            transliterationLines = listOf(
                "Aṟusuvai uṇdi amarndhillāḷ ūtta,",
                "Maṟusigai nīttiya mannarum, kūṟṟam...",
                "Tham-udambu andṟith thamar-ilarē!"
            ),
            simpleMeaningTa = "அறுசுவை உணவை அன்பான மனைவி பரிமாற உண்ட பெருவேந்தர்களும், இறுதிக்காலம் வந்தடையும் போது, தங்களது உடம்பைத் தவிர மற்ற சொந்த பந்தங்கள் எவரையும் தம்மோடு கொண்டு செல்ல முடியாது; எனவே செல்வம் நிலையற்றது.",
            detailedMeaningTa = "உலகச் செல்வமும் அதிகாரமும் நிலையற்றவை; நற்செயல்களே என்றும் நிலைக்கும் எனப் புகட்டும் சமண மெய்யியல் பாடல்.",
            englishMeaning = "Even mighty emperors once fed six delicacies by adoring queens—when the hour of departure arrives, have no kin beside them except their own decaying mortal frame.",
            wordMeanings = listOf(
                VocabularyItem("அறுசுவை", "ஆறு வகை சுவைகள்", "Six tastes", "பண்பு"),
                VocabularyItem("மறுசிகை", "அடுத்த கவளம் உணவு", "Another morsel of food", "பெயர்"),
                VocabularyItem("தமர்", "சுற்றத்தார் / உறவினர்", "Relatives / Companions", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "அறத்துப்பால் (வாழ்க்கை / ஞானம்)",
            tinaiOrThemeEn = "Ethics (Life / Wisdom)",
            thuraiOrContextTa = "செல்வத்தின் நிலையாமையை உணர்த்தி அறவழியில் நடக்க வலியுறுத்துதல்.",
            thuraiOrContextEn = "Contemplating the transient nature of mortal riches and royal pomp.",
            contextEn = "Opening poem of Naladiyar on the impermanence of mortal life.",
            sourceCitationTa = "நாலடியார் - பாடல் 1",
            contentStatus = "verified",
            keywordsTa = listOf("செல்வம்", "நிலையாமை", "மன்னர்", "அறம்", "வாழ்க்கை"),
            keywordsEn = listOf("impermanence", "wealth", "kings", "ethics", "life")
        ),
        LiteraryItem(
            id = "naladiyar_206",
            workId = "naladiyar",
            workTitleTa = "நாலடியார்",
            workTitleEn = "Naladiyar",
            poetTa = "சமண முனிவர்கள்",
            poetEn = "Jain Ascetic Poets",
            eraTa = "சங்க மருவிய காலம்",
            eraEn = "Post-Sangam Era",
            category = "pathinenkilkanakku",
            subCategory = "நட்பு",
            meterTa = "நேரிசை வெண்பா",
            poemNumber = "பாடல் 206",
            titleTa = "பெரியவர் கேண்மை பிறைபோல",
            titleEn = "Friendship of the Great Grows Like the Waxing Moon",
            poemLinesTa = listOf(
                "பெரியவர் கேண்மை பிறைபோல நாளும்",
                "வரிசை வரிசையா நந்தும்; வரிசையால்",
                "வானூர் மதியம்போல் வைகலும் தேயுமே,",
                "தானே சிறியார் தொடர்பு."
            ),
            transliterationLines = listOf(
                "Periyavar kēṇmai piṟaipōla nāḷum",
                "Varisai varisaiyā nandhum; varisaiyāl...",
                "Thānē siṟiyār thodarbu."
            ),
            simpleMeaningTa = "சான்றோராகிய பெரியவர்களின் நட்பு வளர்பிறை போல நாளுக்கு நாள் வளர்ந்து சிறக்கும்; நற்குணமில்லாத சிறியவர்களின் தொடர்போ பௌர்ணமி நிலவு போலத் தோன்றி நாளுக்கு நாள் தேய்ந்து மறைந்துவிடும்.",
            detailedMeaningTa = "வளர்பிறை மற்றும் தேய்பிறை உவமைகளின் மூலம் உயர்ந்த நட்பிற்கும் தாழ்ந்த நட்பிற்கும் உள்ள வேற்றுமையை விளக்கும் பாடல்.",
            englishMeaning = "The friendship of noble souls waxes day by day like the crescent moon; but association with the shallow starts full and continuously wanes like the waning moon.",
            wordMeanings = listOf(
                VocabularyItem("கேண்மை", "நட்பு / உறவு", "Noble friendship", "பெயர்ச்சொல்"),
                VocabularyItem("நந்தும்", "வளரும் / பெருகும்", "Will grow / wax", "வினைமுற்று"),
                VocabularyItem("சிறியார்", "கீழோர் / அற்ப குணமுடையோர்", "Shallow petty individuals", "பெயர்ச்சொல்")
            ),
            tinaiOrThemeTa = "பொருட்பால் (நட்பு / அறம்)",
            tinaiOrThemeEn = "Ethics (Friendship / Virtue)",
            thuraiOrContextTa = "சான்றோரின் நற்பண்பு மிக்க நட்பின் சிறப்பை எடுத்துரைத்தல்.",
            thuraiOrContextEn = "Contrasting the noble enduring friendship with fickle companionships.",
            contextEn = "Celebrated comparison between the waxing and waning moon.",
            sourceCitationTa = "நாலடியார் - பாடல் 206",
            contentStatus = "verified",
            keywordsTa = listOf("நட்பு", "பிறை", "நிலவு", "சான்றோர்", "நாலடியார்"),
            keywordsEn = listOf("friendship", "crescent", "moon", "waxing", "virtue")
        )
    )
}
