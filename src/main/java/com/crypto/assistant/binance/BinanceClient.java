package com.crypto.assistant.binance;

import com.crypto.assistant.binance.model.Candle;
import com.crypto.assistant.binance.model.TickerPrice;
import com.crypto.assistant.binance.model.TickerStats;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class BinanceClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public BinanceClient(@Value("${binance.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Fetches OHLC candlestick data for a symbol and interval.
     *
     * @param symbol   trading pair, e.g. BTCUSDT
     * @param interval candle interval, e.g. 1m, 15m, 1h, 4h, 1d
     * @param limit    number of candles to retrieve (max 1000)
     */
    public List<Candle> getCandles(String symbol, String interval, int limit) {
        String raw = restClient.get()
                .uri("/api/v3/klines?symbol={symbol}&interval={interval}&limit={limit}",
                        symbol, interval, limit)
                .retrieve()
                .body(String.class);

        List<Candle> candles = new ArrayList<>();
        try {
            JsonNode root = objectMapper.readTree(raw);
            if (root != null && root.isArray()) {
                for (JsonNode node : root) {
                    candles.add(new Candle(
                            node.get(0).asLong(),
                            new BigDecimal(node.get(1).asText()),
                            new BigDecimal(node.get(2).asText()),
                            new BigDecimal(node.get(3).asText()),
                            new BigDecimal(node.get(4).asText()),
                            new BigDecimal(node.get(5).asText()),
                            node.get(6).asLong(),
                            new BigDecimal(node.get(7).asText()),
                            node.get(8).asInt()
                    ));
                }
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse Binance klines response", e);
        }
        return candles;
    }

    /**
     * Fetches 24-hour rolling statistics for a symbol.
     *
     * @param symbol trading pair, e.g. ETHUSDT
     */
    public TickerStats getTicker24hr(String symbol) {
        return restClient.get()
                .uri("/api/v3/ticker/24hr?symbol={symbol}", symbol)
                .retrieve()
                .body(TickerStats.class);
    }

    /**
     * Fetches the latest price for a symbol.
     *
     * @param symbol trading pair, e.g. SOLUSDT
     */
    public TickerPrice getCurrentPrice(String symbol) {
        return restClient.get()
                .uri("/api/v3/ticker/price?symbol={symbol}", symbol)
                .retrieve()
                .body(TickerPrice.class);
    }
}
