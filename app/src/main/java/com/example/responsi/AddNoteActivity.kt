package com.example.responsi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.responsi.databinding.ActivityAddNoteBinding

class AddNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString().trim()
        val content = binding.etContent.text.toString().trim()

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Judul dan Isi Catatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedId = binding.rgPriority.checkedRadioButtonId
        val priority = when (selectedId) {
            R.id.rb_high -> "Tinggi"
            R.id.rb_normal -> "Normal"
            R.id.rb_low -> "Rendah"
            else -> "Normal"
        }

        val newNote = Note(title, content, priority)
        NoteRepository.addNote(newNote)
        Toast.makeText(this, "Catatan berhasil disimpan!", Toast.LENGTH_SHORT).show()
        finish()
    }
}