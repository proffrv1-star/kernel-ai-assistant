package com.kernel.ai.feature.chat.setup

import com.kernel.ai.feature.chat.formatBytesShort

/** Keep the existing size calculation, using Russian unit labels throughout setup. */
internal fun formatSetupBytes(bytes: Long): String = formatBytesShort(bytes)
    .replace(" GB", " ГБ")
    .replace(" MB", " МБ")
    .replace(" B", " Б")
