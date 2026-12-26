package com.kernel.ai.core.voice

import com.kernel.ai.core.voice.kokoro.KOKORO_LOW_MEMORY_MESSAGE

/** Card copy for each speech output engine, shared by setup step 2 and Settings > Voice (#1972). */
object VoiceOutputCopy {
    /** The sentence a voice sample speaks, shared by setup step 2 and Settings > Voice. */
    const val SAMPLE_TEXT = "Hi, this is VIER. This is how this voice sounds."

    /** Shown when a Kokoro sample cannot play for a reason other than free memory. */
    const val KOKORO_SAMPLE_FAILED_MESSAGE = "Не удалось воспроизвести образец Kokoro."

    /** Shown when the memory gate refuses a Kokoro sample while the chat model is loaded (#2586). */
    const val KOKORO_SAMPLE_MEMORY_MESSAGE = "Недостаточно свободной памяти для Kokoro при загруженной ИИ-модели."

    /** Shown when the memory gate refuses a Kokoro sample and the chat model is not loaded (#2586). */
    const val KOKORO_SAMPLE_MEMORY_IDLE_MESSAGE = "Сейчас недостаточно свободной памяти для Kokoro."

    /** True when [message] is the memory gate's refusal, not a model or file failure (#2586). */
    fun isKokoroMemoryRefusal(message: String?): Boolean = message == KOKORO_LOW_MEMORY_MESSAGE

    /**
     * The line a refused or failed Kokoro sample shows (#2586). A memory refusal names the cause, and says "while the AI
     * model is loaded" only when [aiModelLoaded]; any other failure keeps the generic line.
     */
    fun kokoroSampleFailure(message: String?, aiModelLoaded: Boolean): String = when {
        !isKokoroMemoryRefusal(message) -> KOKORO_SAMPLE_FAILED_MESSAGE
        aiModelLoaded -> KOKORO_SAMPLE_MEMORY_MESSAGE
        else -> KOKORO_SAMPLE_MEMORY_IDLE_MESSAGE
    }

    fun title(engine: VoiceOutputEngine): String = when (engine) {
        VoiceOutputEngine.AndroidTts -> "Встроенный голос телефона"
        VoiceOutputEngine.InflectMicroExperimental -> "Inflect Micro"
        VoiceOutputEngine.SherpaExperimental -> "Cori, естественный голос"
        VoiceOutputEngine.KokoroExperimental -> "Kokoro (экспериментальный)"
    }

    fun body(engine: VoiceOutputEngine): String = when (engine) {
        VoiceOutputEngine.AndroidTts -> "Не требует загрузки. Звучит менее естественно."
        VoiceOutputEngine.InflectMicroExperimental -> "Более качественный голос. Работает без интернета."
        VoiceOutputEngine.SherpaExperimental -> "Звучит естественно и работает без интернета. На старых телефонах может работать медленнее."
        VoiceOutputEngine.KokoroExperimental -> engine.description
    }
}
