package com.example.stock_tracker.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class StockClient {

    private final WebClient webClient;

    public StockClient(WebClient webClient) {
        this.webClient = webClient;
    }

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    public AlphaVantageResponse getStockQuote(String symbol) {
        return webClient.get()
    }

}
