package com.crypto.assistant.binance;

import com.crypto.assistant.binance.model.Candle;
import com.crypto.assistant.binance.model.TickerPrice;
import com.crypto.assistant.binance.model.TickerStats;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BinanceTools {

    private final BinanceClient binanceClient;

    public BinanceTools(BinanceClient binanceClient) {
        this.binanceClient = binanceClient;
    }

    @Tool(description = """
            Fetches OHLC (Open, High, Low, Close) candlestick data for a cryptocurrency trading pair from Binance.
            Use this tool when the user asks to analyze price action, generate a market report, identify trends,
            detect patterns such as breakouts or consolidations, or interpret candlestick data over a given period.
            Returns a list of candles including open, high, low, close prices, volume, and number of trades per interval.
            """)
    public List<Candle> getCandles(
            @ToolParam(description = "The trading pair symbol in Binance format, e.g. BTCUSDT, ETHUSDT, SOLUSDT.") String symbol,
            @ToolParam(description = "The candle interval. Supported values: 1m, 3m, 5m, 15m, 30m, 1h, 2h, 4h, 6h, 8h, 12h, 1d, 3d, 1w, 1M.") String interval,
            @ToolParam(description = "The number of candles to retrieve. Use 24 for the last 24 hours on 1h interval, 7 for the last 7 days on 1d interval. Maximum is 1000.") int limit
    ) {
        return binanceClient.getCandles(symbol, interval, limit);
    }

    @Tool(description = """
            Fetches 24-hour rolling statistics for a cryptocurrency trading pair from Binance.
            Use this tool when the user asks about recent price performance, daily price change, percentage change,
            daily high and low, or total trading volume over the last 24 hours.
            Returns price change, percentage change, high, low, last price, base volume, and quote volume.
            """)
    public TickerStats getTicker24hr(
            @ToolParam(description = "The trading pair symbol in Binance format, e.g. BTCUSDT, ETHUSDT, SOLUSDT.") String symbol
    ) {
        return binanceClient.getTicker24hr(symbol);
    }

    @Tool(description = """
            Fetches the latest real-time price for a cryptocurrency trading pair from Binance.
            Use this tool when the user asks for the current price of a specific asset,
            or when a report needs a real-time price reference to anchor the analysis.
            """)
    public TickerPrice getCurrentPrice(
            @ToolParam(description = "The trading pair symbol in Binance format, e.g. BTCUSDT, ETHUSDT, SOLUSDT.") String symbol
    ) {
        return binanceClient.getCurrentPrice(symbol);
    }
}
