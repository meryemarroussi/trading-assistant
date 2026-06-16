package com.crypto.assistant.binance.model;

import java.math.BigDecimal;

/**
 * Represents a single OHLC candlestick from the Binance klines endpoint.
 * Binance returns klines as a JSON array of arrays, each element mapped by index.
 *
 * Index mapping:
 *  0  - open time (epoch ms)
 *  1  - open price
 *  2  - high price
 *  3  - low price
 *  4  - close price
 *  5  - volume
 *  6  - close time (epoch ms)
 *  7  - quote asset volume
 *  8  - number of trades
 *  9  - taker buy base asset volume
 *  10 - taker buy quote asset volume
 *  11 - ignore
 */
public record Candle(
        long openTime,
        BigDecimal open,
        BigDecimal high,
        BigDecimal low,
        BigDecimal close,
        BigDecimal volume,
        long closeTime,
        BigDecimal quoteAssetVolume,
        int numberOfTrades
) {}
