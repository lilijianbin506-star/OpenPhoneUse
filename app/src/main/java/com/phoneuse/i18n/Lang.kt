package com.phoneuse.i18n

import android.os.LocaleList
import java.util.Locale

/**
 * The app supports English, Simplified Chinese, and Korean.
 * Chinese is used when the device language is Simplified Chinese.
 */
object Lang {

    @Volatile
    var korean: Boolean = isKorean(Locale.getDefault())

    @Volatile
    var chinese: Boolean = isChinese(Locale.getDefault())

    /** Follows the first system language. */
    fun update(locales: LocaleList) {
        val locale = locales.takeIf { !it.isEmpty }
            ?.get(0) ?: Locale.getDefault()

        korean = isKorean(locale)
        chinese = isChinese(locale)
    }

    fun isKorean(locale: Locale): Boolean =
        locale.language == "ko"

    fun isChinese(locale: Locale): Boolean {
        if (locale.language != "zh") return false

        if (locale.script.isNotEmpty()) {
            return locale.script.equals("Hans", ignoreCase = true)
        }

        return locale.country !in setOf("TW", "HK", "MO")
    }

    /** The language's English name. */
    val name: String
        get() = when {
            chinese -> "Simplified Chinese"
            korean -> "Korean"
            else -> "English"
        }

    /** Language tag for the model. */
    val tag: String
        get() = when {
            chinese -> "zh-CN"
            korean -> "ko"
            else -> "en"
        }
}

/** English or Korean. */
fun tr(en: String, ko: String): String =
    when {
        Lang.chinese -> en
        Lang.korean -> ko
        else -> en
    }

/** English, Simplified Chinese, or Korean. */
fun tr(en: String, zh: String, ko: String): String =
    when {
        Lang.chinese -> zh
        Lang.korean -> ko
        else -> en
    }
