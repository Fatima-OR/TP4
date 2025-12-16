package com.example.tp4

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private val fileName = "monFichier.txt"
    private lateinit var editText: EditText
    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editText = findViewById(R.id.editText)
        textView = findViewById(R.id.textView)
        val buttonCreate: Button = findViewById(R.id.buttonCreate)
        val buttonRead: Button = findViewById(R.id.buttonRead)
        val buttonDelete: Button = findViewById(R.id.buttonDelete)

        buttonCreate.setOnClickListener {
            createFile()
        }

        buttonRead.setOnClickListener {
            readFile()
        }

        buttonDelete.setOnClickListener {
            deleteFile()
        }
    }

    private fun createFile() {
        val fileContent = editText.text.toString()
        try {
            openFileOutput(fileName, Context.MODE_PRIVATE).use {
                it.write(fileContent.toByteArray())
            }
            editText.text.clear()
            Toast.makeText(this, "Fichier créé/mis à jour avec succès", Toast.LENGTH_SHORT).show()
            textView.text = "Fichier '$fileName' créé/mis à jour."
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Erreur lors de la création du fichier", Toast.LENGTH_SHORT).show()
            textView.text = "Erreur: ${e.message}"
        }
    }

    private fun readFile() {
        try {
            val content = openFileInput(fileName).bufferedReader().useLines { lines ->
                lines.fold("") { some, text ->
                    "$some\n$text"
                }
            }
            textView.text = content
            Toast.makeText(this, "Fichier lu avec succès", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Fichier non trouvé ou erreur de lecture", Toast.LENGTH_SHORT).show()
            textView.text = "Le fichier '$fileName' n'existe pas."
        }
    }

    private fun deleteFile() {
        val file = File(filesDir, fileName)
        if (file.exists()) {
            if (deleteFile(fileName)) {
                Toast.makeText(this, "Fichier supprimé avec succès", Toast.LENGTH_SHORT).show()
                textView.text = "Fichier '$fileName' supprimé."
            } else {
                Toast.makeText(this, "Erreur lors de la suppression du fichier", Toast.LENGTH_SHORT).show()
                textView.text = "Impossible de supprimer le fichier '$fileName'."
            }
        } else {
            Toast.makeText(this, "Le fichier n'existe pas", Toast.LENGTH_SHORT).show()
            textView.text = "Le fichier '$fileName' n'existe pas."
        }
    }
}
