package com.crypto.assistant.binance.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Represents the 24-hour rolling statistics for a symbol
 * returned by GET /api/v3/ticker/24hr.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record TickerStats(

        @JsonProperty("symbol")
        String symbol,

        @JsonProperty("priceChange")
        BigDecimal priceChange,

        @JsonProperty("priceChangePercent")
        BigDecimal priceChangePercent,

        @JsonProperty("highPrice")
        BigDecimal highPrice,

        @JsonProperty("lowPrice")
        BigDecimal lowPrice,

        @JsonProperty("lastPrice")
        BigDecimal lastPrice,

        @JsonProperty("volume")
        BigDecimal volume,

        @JsonProperty("quoteVolume")
        BigDecimal quoteVolume,

        @JsonProperty("count")
        long numberOfTrades
) {}
