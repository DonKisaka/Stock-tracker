package com.example.stock_tracker.service;

import com.example.stock_tracker.client.StockClient;
import com.example.stock_tracker.dto.*;
import com.example.stock_tracker.exception.FavoriteAlreadyExistsException;
import com.example.stock_tracker.model.FavoriteStock;
import com.example.stock_tracker.repository.FavoriteStockRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockService {

    private final StockClient stockClient;
    private final FavoriteStockRepository favoriteStockRepository;

    public StockService(StockClient stockClient, FavoriteStockRepository favoriteStockRepository) {
        this.stockClient = stockClient;
        this.favoriteStockRepository = favoriteStockRepository;
    }

    @Cacheable(value = "stocks", key = "#stockSymbol")
    public StockResponse getStockForSymbol(final String stockSymbol) {
      final AlphaVantageResponse response = stockClient.getStockQuote(stockSymbol);

        return StockResponse.builder()
                .symbol(response.globalQuote().symbol())
                .price(Double.parseDouble(response.globalQuote().price()))
                .lastUpdated(response.globalQuote().lastTradingDay())
                .build();

    }

    public StockOverviewResponse getStockOverviewForSymbol(final String symbol) {
        return  stockClient.getStockOverview(symbol);
    }

    public List<DailyStockResponse> getHistory(String symbol, int days) {
       StockHistoryResponse response = stockClient.getStockHistory(symbol);

       return response.timeSeries().entrySet().stream()
               .limit(days)
               .map( entry -> {
                   var date = entry.getKey();
                   var daily = entry.getValue();
                   return new DailyStockResponse(
                           date,
                           Double.parseDouble(String.valueOf(daily.open())),
                           Double.parseDouble(String.valueOf(daily.close())),
                           Double.parseDouble(String.valueOf(daily.high())),
                           Double.parseDouble(String.valueOf(daily.low())),
                           Long.parseLong(String.valueOf(daily.volume()))
                   );
               })
               .collect(Collectors.toList());
    }

    @Transactional
    public FavoriteStock addFavorite(final String symbol) {
        if (favoriteStockRepository.existsBySymbol(symbol)) {
            throw new FavoriteAlreadyExistsException(symbol);
        }

        FavoriteStock favoriteStock = new FavoriteStock();
        favoriteStock.setSymbol(symbol);

        return favoriteStockRepository.save(favoriteStock);
    }

    public List<StockResponse> getFavoritesWithLivePrices() {
        List<FavoriteStock> favorites = favoriteStockRepository.findAll();

        return favorites.stream()
                .map(favorite -> getStockForSymbol(favorite.getSymbol()))
                .collect(Collectors.toList());
    }
}

