package com.kernel.ai.core.voice

/**
 * Returns true when [this] transcript contains a supported wake name.
 *
 * The current acoustic ONNX candidate detector is still trained for "Hey Jandal";
 * these Russian names are accepted by the transcript verifier only. This does not
 * make the bundled acoustic model detect Tor/Kitty from microphone audio by itself.
 */
fun String.containsWakePhrase(): Boolean {
    val lower = lowercase()
    val legacyPattern = Regex("""\b(?:hey|hi|a)[,.]?\s*(?:jandal|jandel|handel|handal|hando|jando)\b""")
    val personaPattern = Regex("""(?<![\p{L}\p{N}])(?:тор|китти)(?![\p{L}\p{N}])""")
    return legacyPattern.containsMatchIn(lower) || personaPattern.containsMatchIn(lower)
}
