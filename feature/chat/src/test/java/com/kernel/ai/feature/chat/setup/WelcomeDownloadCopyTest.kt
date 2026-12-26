package com.kernel.ai.feature.chat.setup

import com.kernel.ai.core.inference.download.KernelModel
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

/** Third welcome row (#1936, owner decision on #1957): size while a download is left, "Чат готов" when none is. */
class WelcomeDownloadCopyTest {

    @Test
    fun `a download still needed keeps the spec title and names the size`() {
        val bytes = KernelModel.GEMMA_4_E4B.approxSizeBytes

        val copy = welcomeDownloadCopy(bytes)

        assertEquals("Для чата нужно один раз загрузить модель", copy.title)
        assertEquals("Около ${formatSetupBytes(bytes)}. На шаге 3 можно выбрать Wi-Fi или мобильную сеть.", copy.body)
        assertEquals(WelcomeDownloadIcon.Download, copy.icon)
    }

    @Test
    fun `nothing left to download makes the title Chat is ready with no body and a check icon`() {
        val copy = welcomeDownloadCopy(0L)

        assertEquals("Чат готов", copy.title)
        assertNull(copy.body)
        assertEquals(WelcomeDownloadIcon.Ready, copy.icon)
    }
}
