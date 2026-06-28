package `interface`


import request.NoteRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface NoteAPI {

    @POST("insert-note")
    suspend fun insertNote(
        @Body note: NoteRequest
    ): Response<Unit>
}