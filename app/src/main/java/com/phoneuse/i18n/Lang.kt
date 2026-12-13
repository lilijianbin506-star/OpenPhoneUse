package com.phoneuse.i18n

import android.os.LocaleList
import java.util.Locale

/**
 * App language: English, Korean, and Simplified Chinese.
 */
object Lang {
    @Volatile
    var korean: Boolean = isKorean(Locale.getDefault())

    @Volatile
    var chinese: Boolean = isChinese(Locale.getDefault())

    /** Follows the first system language. */
    fun update(locales: LocaleList) {
        val locale = locales.takeIf { !it.isEmpty }?.get(0)
            ?: Locale.getDefault()

        korean = isKorean(locale)
        chinese = isChinese(locale)
    }

    fun isKorean(locale: Locale): Boolean =
        locale.language == "ko"

    fun isChinese(locale: Locale): Boolean =
        locale.language == "zh"

    /** Language name for AI instructions. */
    val name: String
        get() = when {
            chinese -> "Chinese"
            korean -> "Korean"
            else -> "English"
        }

    /** Language tag for AI instructions. */
    val tag: String
        get() = when {
            chinese -> "zh-CN"
            korean -> "ko"
            else -> "en"
        }
}

/** Original English/Korean translation function. */
fun tr(en: String, ko: String): String =
    if (Lang.korean) ko else en

/** English/Korean/Chinese translation function. */
fun tr(en: String, ko: String, zh: String): String =
    when {
        Lang.chinese -> zh
        Lang.korean -> ko
        else -> en
    }
