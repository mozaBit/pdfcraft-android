package io.github.artcraftandroid.pdfcraft.ui

import io.github.artcraftandroid.pdfcraft.ui.viewer.languageIndex
import io.github.artcraftandroid.pdfcraft.ui.viewer.pickLanguage
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ReadAloudLanguageTest {
    private val langs = listOf(Locale("deu", "DEU"), Locale("eng", "GBR"), Locale("eng", "USA"), Locale("fra", "FRA"))

    @Test
    fun twoLetterLocaleFindsItsThreeLetterTwin() {
        assertEquals(2, languageIndex(langs, Locale.US))
    }

    @Test
    fun sameLanguageWhenTheCountryIsMissing() {
        assertEquals(1, languageIndex(langs, Locale("en", "AU")))
    }

    @Test
    fun missingLanguage() {
        assertEquals(-1, languageIndex(langs, Locale.JAPAN))
    }

    private val voices = listOf(Locale("ara"), Locale("eng"), Locale("fra"))

    @Test
    fun paragraphIsReadInItsOwnLanguage() {
        assertEquals(voices[2], pickLanguage("Bonjour à tous", listOf("fr" to 0.9f, "en" to 0.1f), voices))
        assertEquals(voices[1], pickLanguage("Hello everyone", listOf("en" to 0.8f), voices))
    }

    @Test
    fun arabicIsKnownByItsLetters() {
        assertEquals(voices[0], pickLanguage("مرحبا", emptyList(), voices))
        assertEquals(voices[0], pickLanguage("مرحبا PDF", listOf("fa" to 0.6f), voices))
    }

    @Test
    fun unsureOrUnvoicedLanguageIsLeftAlone() {
        assertNull(pickLanguage("12.3", emptyList(), voices))
        assertNull(pickLanguage("Menu", listOf("en" to 0.3f, "fr" to 0.3f), voices))
        assertNull(pickLanguage("Guten Morgen", listOf("de" to 0.9f), voices))
        assertNull(pickLanguage("مرحبا", emptyList(), langs))
    }
}
