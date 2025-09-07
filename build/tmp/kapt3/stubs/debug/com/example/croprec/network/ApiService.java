package com.example.croprec.network;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003H'\u00a8\u0006\u000b"}, d2 = {"Lcom/example/croprec/network/ApiService;", "", "getMarket", "Lretrofit2/Call;", "Lcom/example/croprec/model/MarketResponse;", "commodity", "", "district", "getRecommendations", "", "Lcom/example/croprec/model/Recommendation;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.GET(value = "v1/recommendations")
    @org.jetbrains.annotations.NotNull()
    public abstract retrofit2.Call<java.util.List<com.example.croprec.model.Recommendation>> getRecommendations();
    
    @retrofit2.http.GET(value = "v1/market")
    @org.jetbrains.annotations.NotNull()
    public abstract retrofit2.Call<com.example.croprec.model.MarketResponse> getMarket(@retrofit2.http.Query(value = "commodity")
    @org.jetbrains.annotations.NotNull()
    java.lang.String commodity, @retrofit2.http.Query(value = "district")
    @org.jetbrains.annotations.NotNull()
    java.lang.String district);
}