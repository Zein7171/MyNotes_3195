package com.example.responsi

object NoteRepository {
    val notes = ArrayList<Note>()

    init {
        notes.add(Note("Catatan Penting", "Jangan lupa membeli bahan makanan dan menyelesaikan tugas kuliah.", "Normal"))
        notes.add(Note("Ide Proyek", "Membuat aplikasi pengelola waktu dengan integrasi kalender.", "Tinggi"))
    }

    fun addNote(note: Note) {
        notes.add(note)
    }
}