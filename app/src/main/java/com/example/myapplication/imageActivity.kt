package com.example.myapplication

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File

class imageActivity : AppCompatActivity() {

    private lateinit var imgPhoto: ImageView
    private lateinit var imageFile: File

    // Camera launcher
    private val cameraLauncher =
        registerForActivityResult(
            ActivityResultContracts.TakePicture()
        ) { success ->

            if (success) {

                // Display captured image
                imgPhoto.setImageURI(Uri.fromFile(imageFile))

                Toast.makeText(
                    this,
                    "Image Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

            } else {
                Toast.makeText(
                    this,
                    "Image Capture Cancelled",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image)

        val btnCapture = findViewById<Button>(R.id.btnCapture)
        imgPhoto = findViewById(R.id.imgPhoto)

        // Display previously saved image
        imageFile = File(filesDir, "images/captured.jpg")

        if (imageFile.exists()) {
            imgPhoto.setImageURI(Uri.fromFile(imageFile))
        }

        // Capture button click
        btnCapture.setOnClickListener {

            val folder = File(filesDir, "images")

            if (!folder.exists()) {
                folder.mkdirs()
            }

            // Create image file
            imageFile = File(folder, "captured.jpg")

            // Get URI using FileProvider
            val imageUri = FileProvider.getUriForFile(
                this,
                "$packageName.provider",
                imageFile
            )

            // Open camera
            cameraLauncher.launch(imageUri)
        }
    }
}