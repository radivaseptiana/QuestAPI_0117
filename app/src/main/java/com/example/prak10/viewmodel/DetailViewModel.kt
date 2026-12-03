@file:OptIn(InternalSerializationApi::class)

package com.example.prak10.viewmodel

sealed interface StatusUIDetail {
    data class Success(val satusiswa: DetailSiswa) : StatusUIDetail)
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

