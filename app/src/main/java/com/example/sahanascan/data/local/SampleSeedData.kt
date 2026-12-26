package com.example.sahanascan.data.local

import com.example.sahanascan.data.model.ChecklistItem
import com.example.sahanascan.data.model.FormCategory
import com.example.sahanascan.data.model.FormFieldGuide
import com.example.sahanascan.data.model.FormTemplate

object SampleSeedData {
    val forms: List<FormTemplate> = listOf(
        FormTemplate(
            id = "nic_application",
            code = "DRP-NIC-01",
            titleEn = "NIC Application Form",
            titleSi = "ජාතික හැඳුනුම්පත් අයදුම්පත",
            titleTa = "தேசிய அடையாள அட்டை விண்ணப்பம்",
            category = FormCategory.GOVERNMENT,
            keywords = listOf("nic", "identity card", "drp", "citizenship", "birth certificate"),
            summaryEn = "Used to apply for a new Sri Lankan National Identity Card or replace a lost one.",
            summarySi = "නව ජාතික හැඳුනුම්පතක් ලබා ගැනීමට හෝ නැතිවූ එකක් වෙනුවට අයදුම් කිරීමට භාවිතා කරයි.",
            summaryTa = "புதிய தேசிய அடையாள அட்டைக்கு விண்ணப்பிக்க அல்லது தொலைந்த அட்டையை மாற்ற பயன்படுகிறது.",
            fields = listOf(
                FormFieldGuide(
                    id = "full_name",
                    label = "Full Name",
                    hintEn = "Write your full name exactly as on your birth certificate in block letters.",
                    hintSi = "උප්පැන්න සහතිකයේ ඇති ආකාරයටම කැපිටල් අකුරින් සම්පූර්ණ නම ලියන්න.",
                    hintTa = "பிறப்புச் சான்றிதழில் உள்ளவாறு முழுப் பெயரையும் பெரிய எழுத்துக்களில் எழுதுங்கள்.",
                    exampleValue = "KAMAL PERERA"
                ),
                FormFieldGuide(
                    id = "dob",
                    label = "Date of Birth",
                    hintEn = "Enter your birth date in DD/MM/YYYY format.",
                    hintSi = "ඔබේ උපන්දිනය දින/මාස/වර්ෂ ආකාරයට ලියන්න.",
                    hintTa = "உங்கள் பிறந்த தேதியை DD/MM/YYYY வடிவில் உள்ளிடவும்.",
                    exampleValue = "14/05/2003"
                ),
                FormFieldGuide(
                    id = "address",
                    label = "Permanent Address",
                    hintEn = "Write the address where you currently reside permanently.",
                    hintSi = "ඔබ දැනට ස්ථිරව පදිංචි ලිපිනය සඳහන් කරන්න.",
                    hintTa = "நீங்கள் தற்போது நிரந்தரமாக வசிக்கும் முகவரியை எழுதுங்கள்.",
                    exampleValue = "No. 12, Temple Road, Matara"
                )
            ),
            requiredDocs = listOf(
                ChecklistItem(
                    id = "nic_doc_1",
                    titleEn = "Certified Birth Certificate Copy",
                    titleSi = "සහතික කළ උප්පැන්න සහතික පිටපත",
                    titleTa = "உறுதிப்படுத்தப்பட்ட பிறப்புச் சான்றிதழ் நகல்"
                ),
                ChecklistItem(
                    id = "nic_doc_2",
                    titleEn = "ICAO Standard Photographs",
                    titleSi = "ICAO ප්‍රමිතියේ ඡායාරූප",
                    titleTa = "ICAO தரநிலை புகைப்படங்கள்"
                ),
                ChecklistItem(
                    id = "nic_doc_3",
                    titleEn = "Grama Niladhari Certification",
                    titleSi = "ග්‍රාම නිලධාරී සහතිකය",
                    titleTa = "கிராம சேவகர் சான்றிதழ்"
                )
            )
        ),
        FormTemplate(
            id = "bank_savings_open",
            code = "BNK-SAV-01",
            titleEn = "Savings Account Opening Form",
            titleSi = "ඉතුරුම් ගිණුම් ආරම්භක පෝරමය",
            titleTa = "சேமிப்புக் கணக்கு திறப்புப் படிவம்",
            category = FormCategory.BANKING,
            keywords = listOf("bank", "savings", "account opening", "kyc", "deposit"),
            summaryEn = "Standard form used at Sri Lankan banks to open an individual savings account.",
            summarySi = "පුද්ගලික ඉතුරුම් ගිණුමක් ආරම්භ කිරීම සඳහා බැංකුවල භාවිතා කරන පෝරමයයි.",
            summaryTa = "தனிநபர் சேமிப்புக் கணக்கைத் தொடங்க வங்கிகளில் பயன்படுத்தப்படும் படிவம்.",
            fields = listOf(
                FormFieldGuide(
                    id = "nic_number",
                    label = "NIC / Passport Number",
                    hintEn = "Enter your 12-digit new NIC or 9-digit old NIC with V/X.",
                    hintSi = "ඔබේ අංක 12 නව හැඳුනුම්පත් අංකය හෝ V/X සමඟ පැරණි අංකය ලියන්න.",
                    hintTa = "உங்கள் 12 இலக்க புதிய அடையாள அட்டை எண் அல்லது V/X உடன் பழைய எண்ணை எழுதுங்கள்.",
                    exampleValue = "200312345678"
                ),
                FormFieldGuide(
                    id = "income_source",
                    label = "Source of Funds",
                    hintEn = "Select Salary, Business, Student Allowance, or Family Support.",
                    hintSi = "වැටුප්, ව්‍යාපාර, ශිෂ්‍ය දීමනා හෝ පවුලේ සහයෝගය තෝරන්න.",
                    hintTa = "சம்பளம், வணிகம், மாணவர் உதவித்தொகை அல்லது குடும்ப ஆதரவைத் தேர்ந்தெடுக்கவும்.",
                    exampleValue = "Student Allowance"
                ),
                FormFieldGuide(
                    id = "mobile_no",
                    label = "Mobile Number (SMS Alerts)",
                    hintEn = "Provide an active local mobile number for OTP and alerts.",
                    hintSi = "OTP සහ SMS දැනුම්දීම් ලබා ගැනීමට ක්‍රියාකාරී දුරකථන අංකයක් දෙන්න.",
                    hintTa = "OTP மற்றும் அறிவிப்புகளுக்கு செயல்படும் தொலைபேசி எண்ணை வழங்கவும்.",
                    exampleValue = "0771234567"
                )
            ),
            requiredDocs = listOf(
                ChecklistItem(
                    id = "bnk_doc_1",
                    titleEn = "Valid NIC or Passport",
                    titleSi = "වලංගු ජාතික හැඳුනුම්පත හෝ ගමන් බලපත්‍රය",
                    titleTa = "செல்லுபடியாகும் தேசிய அடையாள அட்டை அல்லது கடவுச்சீட்டு"
                ),
                ChecklistItem(
                    id = "bnk_doc_2",
                    titleEn = "Proof of Address (Utility Bill)",
                    titleSi = "ලිපිනය තහවුරු කිරීමේ බිල්පතක්",
                    titleTa = "முகவரிச் சான்று (பயன்பாட்டு பில்)"
                )
            )
        )
    )
}