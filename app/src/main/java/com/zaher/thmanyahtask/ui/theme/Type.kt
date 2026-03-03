package com.zaher.thmanyahtask.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.zaher.thmanyahtask.R

// 1. Define the custom Font Family from your .otf files
val IBMPlexSansArabic = FontFamily(
    Font(R.font.ibm_plex_sans_arabic_thin, FontWeight.Thin),
    Font(R.font.ibm_plex_sans_arabic_extra_light, FontWeight.ExtraLight),
    Font(R.font.ibm_plex_sans_arabic_light, FontWeight.Light),
    Font(R.font.ibm_plex_sans_arabic_regular, FontWeight.Normal),
    Font(R.font.ibm_plex_sans_arabic_text, FontWeight.Medium),
    Font(R.font.ibm_plex_sans_arabic_medium, FontWeight.Medium),
    Font(R.font.ibm_plex_sans_arabic_semi_bold, FontWeight.SemiBold),
    Font(R.font.ibm_plex_sans_arabic_bold, FontWeight.Bold)
)

// 2. Map every semantic style to use your font family
val Typography = Typography(
    displayLarge = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Thin, fontSize = 57.sp),
    displayMedium = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.ExtraLight, fontSize = 45.sp),
    displaySmall = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Light, fontSize = 36.sp),
    
    headlineLarge = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Bold, fontSize = 32.sp),
    headlineMedium = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Bold, fontSize = 28.sp),
    headlineSmall = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
    
    titleLarge = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.SemiBold, fontSize = 22.sp),
    titleMedium = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Medium, fontSize = 16.sp),
    titleSmall = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Medium, fontSize = 14.sp),
    
    bodyLarge = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Normal, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Normal, fontSize = 14.sp),
    bodySmall = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Light, fontSize = 12.sp),
    
    labelLarge = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Medium, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Medium, fontSize = 12.sp),
    labelSmall = TextStyle(fontFamily = IBMPlexSansArabic, fontWeight = FontWeight.Medium, fontSize = 11.sp)
)