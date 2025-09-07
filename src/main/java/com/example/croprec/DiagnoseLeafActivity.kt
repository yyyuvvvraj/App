package com.example.croprec

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class DiagnoseLeafActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView

    private val takePhotoLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
        bitmap?.let {
            imageView.setImageBitmap(it)
            // TODO: upload to backend diagnose endpoint or save locally for sync
            AlertDialog.Builder(this).setTitle("Image").setMessage("Photo captured (demo). Save/Upload to backend.").setPositiveButton("OK", null).show()
        }
    }

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            imageView.setImageURI(it)
            AlertDialog.Builder(this).setTitle("Image").setMessage("Image selected (demo). Save/Upload to backend.").setPositiveButton("OK", null).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_diagnose_leaf)

        imageView = findViewById(R.id.imageView)
        val takeBtn = findViewById<Button>(R.id.btnTakePhoto)
        val chooseBtn = findViewById<Button>(R.id.btnChoosePhoto)

        takeBtn.setOnClickListener { takePhotoLauncher.launch(null) }
        chooseBtn.setOnClickListener { pickImageLauncher.launch("image/*") }
    }
}
