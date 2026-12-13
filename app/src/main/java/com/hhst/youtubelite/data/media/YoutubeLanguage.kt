package com.hhst.youtubelite.data.media

import java.util.Locale

/** Device language for YouTube metadata. This is independent of the app UI and the account region. */
internal object YoutubeLanguage {
    @Volatile
    var current = "en"
        private set

    fun follow(deviceLocale: Locale?) {
        val locale = deviceLocale ?: Locale.ROOT
        current = when (val code = locale.language) {
            "", "und" -> "en"
            "zh" -> when {
                locale.script == "Hans" -> "zh-CN"
                locale.country == "HK" -> "zh-HK"
                locale.script == "Hant" || locale.country in setOf("TW", "MO") -> "zh-TW"
                else -> "zh-CN"
            }
            "iw" -> "he"
            "in" -> "id"
            else -> code
        }
    }
}
