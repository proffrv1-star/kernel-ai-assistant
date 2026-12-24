package com.kernel.ai.core.voice

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class WakeWordUtilsTest {
    @Test
    fun `containsWakePhrase matches legacy Hey Jandal variants`() {
        assertTrue("Hey Jandal".containsWakePhrase())
        assertTrue("hi, jandal".containsWakePhrase())
        assertTrue("hey handel".containsWakePhrase())
    }

    @Test
    fun `containsWakePhrase matches Russian persona names`() {
        assertTrue("Тор".containsWakePhrase())
        assertTrue("Привет, Тор".containsWakePhrase())
        assertTrue("Китти, Китти, привет".containsWakePhrase())
        assertTrue("привет Китти".containsWakePhrase())
    }

    @Test
    fun `containsWakePhrase rejects embedded name fragments`() {
        assertFalse("мотор".containsWakePhrase())
        assertFalse("торжество".containsWakePhrase())
        assertFalse("котти".containsWakePhrase())
        assertFalse("привет".containsWakePhrase())
        assertFalse("".containsWakePhrase())
    }
}
