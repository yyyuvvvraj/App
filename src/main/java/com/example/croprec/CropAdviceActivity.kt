package com.example.croprec

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.croprec.model.Recommendation
import com.example.croprec.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*

class CropAdviceActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var tts: TextToSpeech
    private lateinit var resultText: TextView
    private val BASE_URL = "https://api.example.com/" // replace with your backend

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crop_advice)

        tts = TextToSpeech(this, this)
        resultText = findViewById(R.id.resultText)

        val fetchButton = findViewById<Button>(R.id.fetchButton)
        fetchButton.setOnClickListener { fetchRecommendations() }
    }

    private fun fetchRecommendations() {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(ApiService::class.java)
        val call = service.getRecommendations()

        call.enqueue(object : Callback<List<Recommendation>> {
            override fun onResponse(call: Call<List<Recommendation>>, response: Response<List<Recommendation>>) {
                if (response.isSuccessful) {
                    val list = response.body() ?: emptyList()
                    val text = if (list.isEmpty()) "No recommendations" else list.joinToString("\n") { "${it.crop} — ₹${'$'}{it.profit_inr}" }
                    resultText.text = text
                    val names = list.joinToString(", ") { it.crop }
                    if (names.isNotEmpty()) speakOut("Recommended crops: $names")
                } else {
                    resultText.text = "Server error: ${'$'}{response.code()}"
                }
            }

            override fun onFailure(call: Call<List<Recommendation>>, t: Throwable) {
                resultText.text = "Failed to fetch: ${'$'}{t.localizedMessage}"
            }
        })
    }

    private fun speakOut(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tts1")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("en", "IN")
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}
