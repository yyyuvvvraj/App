package com.example.croprec.network

import com.example.croprec.model.MarketResponse
import com.example.croprec.model.Recommendation
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("v1/recommendations")
    fun getRecommendations(): Call<List<Recommendation>>

    @GET("v1/market")
    fun getMarket(@Query("commodity") commodity: String, @Query("district") district: String): Call<MarketResponse>
}
