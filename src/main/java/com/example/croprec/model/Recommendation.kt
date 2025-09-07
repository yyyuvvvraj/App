package com.example.croprec.model

data class Recommendation(
    val crop: String,
    val expected_yield_t_ha: Double?,
    val expected_price_inr_qtl: Int?,
    val profit_inr: Int?,
    val sustainability: Int?
)
