package com.mustafa.uservault.domain.model

enum class Language(val code: String, val displayName: String) {
    ENGLISH("en", "English"),
    ARABIC("ar", "العربية");

    companion object {
        fun fromCode(code: String?): Language {
            return entries.find { it.code == code } ?: ENGLISH
        }
    }
}