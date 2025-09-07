package com.example.croprec

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.croprec.model.MarketResponse
import com.example.croprec.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MarketActivity : AppCompatActivity() {
    private lateinit var marketText: TextView
    private val BASE_URL = "https://api.example.com/" // replace with your backend

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_market)

        marketText = findViewById(R.id.marketText)
        val fetchBtn = findViewById<Button>(R.id.fetchMarketButton)
        fetchBtn.setOnClickListener { fetchMarket() }
    }

    private fun fetchMarket() {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(ApiService::class.java)
        val call = service.getMarket("maize", "Nashik")
        call.enqueue(object : Callback<MarketResponse> {
            override fun onResponse(call: Call<MarketResponse>, response: Response<MarketResponse>) {
                if (response.isSuccessful) {
                    val m = response.body()!!
                    marketText.text = "${'$'}{m.commodity} • ${'$'}{m.district}\n₹${'$'}{m.modal_price} / ${'$'}{m.unit}"
                } else {
                    marketText.text = "Server error: ${'$'}{response.code()}"
                }
            }

            override fun onFailure(call: Call<MarketResponse>, t: Throwable) {
                marketText.text = "Failed: ${'$'}{t.localizedMessage}"
            }
        })
    }
}
