package com.kernel.ai.core.voice

/** Copy for the "Распознавать речь через интернет" switch, shared by setup and Settings > Voice (#1936, #1937). */
object OnlineSpeechCopy {
    const val TITLE = "Распознавать речь через интернет"
    const val LINE = "Передаёт ваш голос сервису распознавания речи телефона (обычно Google)."
    const val EXPLANATION =
        "Выключено: голосовой ввод остаётся на телефоне. Включено: VIER использует распознавание речи Android, которое " +
            "обычно точнее. Если локальное распознавание для вашего " +
            "языка доступно, сначала используется оно, а при неудаче — сервис распознавания телефона (обычно Google). " +
            "В остальных случаях, а также для голосовой активации и команд будильника, VIER сразу " +
            "использует этот сервис. Он может передавать аудио за пределы телефона."
}

/**
 * The online speech switch is shown under an engine row only when that row is the selected engine and the
 * engine is Automatic or Android native (the only engines it affects).
 */
fun onlineSpeechToggleVisible(selected: VoiceInputEngine, row: VoiceInputEngine): Boolean =
    row == selected && (row == VoiceInputEngine.Auto || row == VoiceInputEngine.AndroidNative)
