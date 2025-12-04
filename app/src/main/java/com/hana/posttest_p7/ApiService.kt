package com.hana.posttest_p7

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("en/books")
    fun getBooks(): Call<List<Book>>
//    tapi bagian post dan put nya ngga bisa dipakai kak hehe(delete kan mmg tidak perlu). kalau saya cari" katanya karena ngga ada izin untuk pakai post/put dr yang punya gitu
    @POST("en/books")
    fun addBook(@Body book: Book): Call<Book>

    @PUT("en/books/{id}")
    fun updateBook(@Path("id") id: Int, @Body book: Book): Call<Book>
}