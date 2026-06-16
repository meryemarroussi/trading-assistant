package com.crypto.assistant.binance.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Represents the latest price for a symbol
 * returned by GET /api/v3/ticker/price.
 */
public record TickerPrice(

        @JsonProperty("symbol")
        String symbol,

        @JsonProperty("price")
        BigDecimal price
) {}
