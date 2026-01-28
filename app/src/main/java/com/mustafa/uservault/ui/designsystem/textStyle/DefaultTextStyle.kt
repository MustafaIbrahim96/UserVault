package com.mustafa.uservault.ui.designsystem.textStyle

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


val DefaultTextStyle = UserVaultTextStyle(
    headline = SizedTextStyle(
        large = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 28.sp,
            lineHeight = 42.sp
        ),
        medium = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp,
            lineHeight = 36.sp
        ),
        small = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = 30.sp
        )
    ),
    title = SizedTextStyle(
        large = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = 30.sp
        ),
        medium = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            lineHeight = 28.sp
        ),
        small = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    ),
    body = SizedTextStyle(
        large = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            lineHeight = 28.sp
        ),
        medium = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        small = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 22.sp
        )
    ),
    label = SizedTextStyle(
        large = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        medium = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 22.sp
        ),
        small = TextStyle(
            fontFamily = popPins,
            fontWeight = FontWeight.Medium,
            fontSize = 10.sp,
            lineHeight = 16.sp
        )
    )
)