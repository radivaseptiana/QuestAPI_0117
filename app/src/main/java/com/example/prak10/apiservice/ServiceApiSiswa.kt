package com.example.prak10.apiservice

import com.example.prak10.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): Response<Void>

    @GET("bacateman.php/{id}")
    suspend fun getSiswa(@Query("id") id: Int): DataSiswa

    @Put("editTM.php/{id}")
    suspend fun editSatuSiswa(@Query("id") id: Int, @Body dataSiswa: DataSiswa):retrofit2.Response<Void>))

    @Delete("deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(Query("id") id: Int): retrofit2.Response<Void>
}