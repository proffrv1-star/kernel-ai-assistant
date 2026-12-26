package com.kernel.ai.feature.chat

/**
 * Russian themed loading messages for VIER.
 *
 * Model loading uses 3-step narrative sequences. Call [randomTheme] on each init to pick a theme,
 * then display step 1, 2, 3 sequentially as the engine warms up.
 *
 * Tone: casual and playful.
 */
internal object LoadingMessages {

    /** Each theme is a Triple of (step1, step2, step3) strings. */
    val themes: List<Triple<String, String, String>> = listOf(
        // 🏗️ Digital Construction
        Triple(
            "Собираем разбежавшиеся пиксели…",
            "Строим логический мост…",
            "Завершаем настройку интерфейса.",
        ),
        // 💎 Gemologist (Gemma Theme)
        Triple(
            "Подготавливаем веса модели…",
            "Настраиваем нейросеть…",
            "Последние штрихи.",
        ),
        // 🍳 Kernel Kitchen
        Triple(
            "Разогреваем графический процессор…",
            "Подготавливаем данные…",
            "Обрабатываем токены.",
        ),
        // 💾 Retro Hardware
        Triple(
            "Настраиваем антенны…",
            "Загружаем данные…",
            "Проверяем экран.",
        ),
        // 🧙 Techno-Wizard
        Triple(
            "Произносим заклинание запуска…",
            "Вызываем скрытые слои…",
            "Оживляем кремний.",
        ),
        // 🦆 Duck Pond
        Triple(
            "Собираем уток…",
            "Выстраиваем их в ряд…",
            "Раздаём маленькие шляпы.",
        ),
        // 🛸 Sci-Fi Reboot
        Triple(
            "Калибруем конденсаторы…",
            "Перенаправляем питание…",
            "Включаем гипердвигатель.",
        ),
        // 🖖 Chief Engineer (Star Trek)
        Triple(
            "Настраиваем кристаллы…",
            "Стабилизируем ядро…",
            "Проверяем системы.",
        ),
        // 🚀 Transporter Room
        Triple(
            "Запускаем буферы…",
            "Компенсируем помехи…",
            "Материализуем нейросеть.",
        ),
        // 📡 Sensor Sweep
        Triple(
            "Настраиваем датчики…",
            "Фильтруем помехи…",
            "Ловим сигнал ТОР.",
        ),
        // ⚕️ Sickbay
        Triple(
            "Проверяем системы…",
            "Калибруем датчики…",
            "Активируем нейронные связи.",
        ),
        // 🧊 Borg Collective
        Triple(
            "Подготавливаем локальные данные…",
            "Синхронизируем систему…",
            "Завершаем загрузку.",
        ),
        // 🪐 Technobabble Special
        Triple(
            "Настраиваем фазы…",
            "Проверяем питание…",
            "Запускаем логические модули.",
        ),
        // 🥝 Kiwi Warmup
        Triple(
            "Освежаем знания…",
            "Проверяем готовность…",
            "Подготавливаем словарь.",
        ),
        // 🧠 Neural Wrangling
        Triple(
            "Настраиваем нейронные веса…",
            "Собираем идеи…",
            "Набираемся энергии.",
        ),
        // ☕ Flat White Fuel
        Triple(
            "Заряжаемся энергией…",
            "Настраиваем модель…",
            "Ещё немного.",
        ),
        // 🍪 Biscuit Break
        Triple(
            "ИИ делает короткую паузу…",
            "Приводим систему в порядок…",
            "Снова в строю.",
        ),
    )

    /** Shown when something goes sideways — Scotty/McCoy energy. */
    val errorMessages: List<String> = listOf(
        "Не всё получилось. Попробуем ещё раз!",
        "Делаю всё возможное!",
    )

    /** Short messages shown in the typing indicator while the model is streaming a response. */
    val generating: List<String> = listOf(
        "Уже работаю…",
        "Обдумываю…",
        "Обрабатываю запрос…",
        "Анализирую…",
        "Готовлю ответ…",
        "Думаю…",
    )

    /** Picks a random 3-step theme for this loading session. */
    fun randomTheme(): Triple<String, String, String> = themes.random()

    /** Picks a random generating message for the typing indicator. */
    fun randomGenerating(): String = generating.random()

    /** Picks a random error fallback quip. */
    fun randomError(): String = errorMessages.random()
}
