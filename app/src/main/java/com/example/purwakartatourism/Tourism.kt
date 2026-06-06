package com.example.purwakartatourism

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Tourism(
    val name: String,
    val description: String,
    val photo: Int,
    val location: String,
    val mapsLink: String
) : Parcelable