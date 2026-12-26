package com.example.sahanascan.data.model

enum class LanguageCode(val label: String) {
    EN("English"),
    SI("සිංහල"),
    TA("தமிழ்")
}

enum class FormCategory(val title: String) {
    GOVERNMENT("Government"),
    BANKING("Banking"),
    UTILITY("Utility")
}

data class FormFieldGuide(
    val id: String,
    val label: String,
    val hintEn: String,
    val hintSi: String,
    val hintTa: String,
    val required: Boolean = true,
    val exampleValue: String = ""
)

data class ChecklistItem(
    val id: String,
    val titleEn: String,
    val titleSi: String,
    val titleTa: String,
    val isChecked: Boolean = false
)

data class FormTemplate(
    val id: String,
    val code: String,
    val titleEn: String,
    val titleSi: String,
    val titleTa: String,
    val category: FormCategory,
    val keywords: List<String>,
    val summaryEn: String,
    val summarySi: String,
    val summaryTa: String,
    val fields: List<FormFieldGuide>,
    val requiredDocs: List<ChecklistItem>
)

data class SavedGuide(
    val formId: String,
    val savedAtMillis: Long,
    val selectedLanguage: LanguageCode
)