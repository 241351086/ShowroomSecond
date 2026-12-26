package com.project.showroomsecond

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Kendaraan(
    val name: String,
    val description: String,
    val photo: Int
) : Parcelable
