package com.example

import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.repository.TamilLiteratureRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class BilingualSearchUnitTest {

    private lateinit var repository: TamilLiteratureRepository

    @Before
    fun setUp() {
        repository = TamilLiteratureRepository()
    }

    @Test
    fun testEnglishSearchLove() {
        val results = repository.searchLiterature("love")
        assertTrue("Searching 'love' should return matching literature items", results.isNotEmpty())
        assertTrue("Results for 'love' should include Kuruntokai or Akam poetry",
            results.any { it.workId == "kurunthokai" || it.tinaiOrThemeTa.contains("அகம்") || it.tinaiOrThemeEn.contains("Akam") || it.tinaiOrThemeEn.contains("Love") }
        )
    }

    @Test
    fun testTamilSearchAnbu() {
        val results = repository.searchLiterature("அன்பு")
        assertTrue("Searching 'அன்பு' should return matching literature items", results.isNotEmpty())
        assertTrue("Results for 'அன்பு' should include love/virtue poetry",
            results.any { it.tinaiOrThemeTa.contains("அன்பு") || it.poemLinesTa.any { line -> line.contains("அன்பு") } || it.workId == "kurunthokai" }
        )
    }

    @Test
    fun testEnglishLiteraryWorkSearchThirukkural() {
        val results = repository.searchLiterature("Thirukkural")
        assertTrue("Searching 'Thirukkural' should return Thirukkural verses", results.isNotEmpty())
        assertTrue("All returned items should be from Thirukkural", results.all { it.workId == "thirukkural" })
    }

    @Test
    fun testTamilLiteraryWorkSearchThirukkural() {
        val results = repository.searchLiterature("திருக்குறள்")
        assertTrue("Searching 'திருக்குறள்' should return Thirukkural verses", results.isNotEmpty())
        assertTrue("All returned items should be from Thirukkural", results.all { it.workId == "thirukkural" })
    }

    @Test
    fun testEnglishThemeSearchNature() {
        val results = repository.searchLiterature("Nature")
        assertTrue("Searching 'Nature' should return landscape / nature poetry", results.isNotEmpty())
        assertTrue("Results should include landscape poetry",
            results.any { it.tinaiOrThemeTa.contains("குறிஞ்சி") || it.tinaiOrThemeTa.contains("முல்லை") || it.tinaiOrThemeTa.contains("நெய்தல்") || it.tinaiOrThemeEn.contains("Nature") || it.tinaiOrThemeEn.contains("Landscape") }
        )
    }

    @Test
    fun testTamilThemeSearchIyarkai() {
        val results = repository.searchLiterature("இயற்கை")
        assertTrue("Searching 'இயற்கை' should return landscape / nature poetry", results.isNotEmpty())
        assertTrue("Results should include landscape poetry",
            results.any { it.tinaiOrThemeTa.contains("குறிஞ்சி") || it.tinaiOrThemeTa.contains("முல்லை") || it.tinaiOrThemeTa.contains("நெய்தல்") || it.tinaiOrThemeTa.contains("இயற்கை") }
        )
    }

    @Test
    fun testSearchByAuthor() {
        val resultsAvvaiyar = repository.searchLiterature("ஔவையார்")
        assertTrue("Searching 'ஔவையார்' should return Avvaiyar's poems", resultsAvvaiyar.isNotEmpty())
        assertTrue("Results should match poet ஔவையார் / அவ்வையார்",
            resultsAvvaiyar.any { it.poetTa.contains("அவ்வையார்") || it.poetTa.contains("ஔவையார்") }
        )

        val resultsValluvar = repository.searchLiterature("திருவள்ளுவர்")
        assertTrue("Searching 'திருவள்ளுவர்' should return Thiruvalluvar's poems", resultsValluvar.isNotEmpty())
    }

    @Test
    fun testCombinedFilters() {
        val sangamLove = repository.searchLiterature(
            query = "love",
            categoryFilter = "sangam",
            themeFilter = "theme_love"
        )
        assertTrue("Combined filters (query='love', category='sangam', theme='theme_love') should return matching items", sangamLove.isNotEmpty())
    }

    @Test
    fun testContentStatusFilter() {
        val verifiedOnly = repository.searchLiterature(statusFilter = "verified")
        assertTrue("Verified filter should return verified items", verifiedOnly.isNotEmpty())
        assertTrue("All items must be verified", verifiedOnly.all { it.contentStatus == "verified" })
    }

    @Test
    fun testNoResultsState() {
        val nonExistent = repository.searchLiterature("xyzq123nonexistentword")
        assertEquals(0, nonExistent.size)
    }

    @Test
    fun testBilingualPlaceholdersAndStrings() {
        assertEquals("Search Tamil Literature...", AppStrings.tr(AppLanguage.EN, "search_placeholder"))
        assertEquals("தமிழ் இலக்கியத்தைத் தேடுங்கள்...", AppStrings.tr(AppLanguage.TA, "search_placeholder"))
        assertEquals("No literature found.", AppStrings.tr(AppLanguage.EN, "no_results_title"))
        assertEquals("இலக்கியம் எதுவும் கிடைக்கவில்லை.", AppStrings.tr(AppLanguage.TA, "no_results_title"))
    }
}
