package config

import `interface`.NoteAPI
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api-add-text-note-6a5cde23b157.herokuapp.com/"

    val noteApi: NoteAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NoteAPI::class.java)
    }
}