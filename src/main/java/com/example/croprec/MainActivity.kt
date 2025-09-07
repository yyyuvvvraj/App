package com.example.croprec

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cropAdvice = findViewById<CardView>(R.id.cardCropAdvice)
        val diagnoseLeaf = findViewById<CardView>(R.id.cardDiagnoseLeaf)
        val marketPrices = findViewById<CardView>(R.id.cardMarketPrices)

        cropAdvice.setOnClickListener {
            startActivity(Intent(this, CropAdviceActivity::class.java))
        }

        diagnoseLeaf.setOnClickListener {
            startActivity(Intent(this, DiagnoseLeafActivity::class.java))
        }

        marketPrices.setOnClickListener {
            startActivity(Intent(this, MarketActivity::class.java))
        }
    }
}
