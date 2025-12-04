package com.hana.posttest_p7

import java.io.Serializable

data class Book(
    val number: Int,
    val title: String?,
    val originalTitle: String?,
    val releaseDate: String?,
    val cover: String?,
    val description: String?,
    val pages: Int?
): Serializable
