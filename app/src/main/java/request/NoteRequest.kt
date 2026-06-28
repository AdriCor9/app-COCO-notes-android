package request

data class NoteRequest(
    val user: String,
    val titulo: String,
    val descripcion: String,
    val color: String
)