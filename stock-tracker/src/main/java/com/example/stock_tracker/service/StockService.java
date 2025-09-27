package com.example.stock_tracker.service;

import com.example.stock_tracker.client.StockClient;
import com.example.stock_tracker.dto.StockResponse;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final StockClient stockClient;

    public StockService(StockClient stockClient) {
        this.stockClient = stockClient;
    }

    public StockResponse getStockForSymbol(final String stockSymbol) {
        stockClient.getStockQuote(stockSymbol);

        return new StockResponse();

    }
}
