@file:OptIn(InternalSerializationApi::class)

package com.example.prak10.viewmodel

sealed interface StatusUIDetail {
    data class Success(val satusiswa: DetailSiswa) : StatusUIDetail)
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle,private val repositoryDataSiswa: RepositoryDataSiswa) : ViewModel() {
    private val idSiswa: int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])
    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set
    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelscope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                StatusUIDetail.Success(repositoryDataSiswa.getSatuSiswa(idSiswa))
        }
        catch (e: IOException) {
            StatusUIDetail.Error
        }
        catch (e: HttpException) {
            StatusUIDetail.Error
        }
        }
    }

    @SupperessLint("Suspiciousindentation")
    suspend fun hapusSatuSiswa() {
        val resp: Response<Void> = repositoryDataSiswa.hapusSatuSiswa(idSiswa)
        if (resp.isSuccessful) {
            println("Sukses Hapus Data : ${resp.message()}")
            }
        else {
            println("Gagal Hapus Data : ${resp.errorBody()}")
        }
    }
}
