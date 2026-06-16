# Crypto Trading Assistant

A crypto market analysis assistant built with Java, Spring Boot, Spring AI, and the Binance API.
The assistant uses Claude Sonnet from Anthropic to generate structured market reports, answer trading-related questions,
and fetch live market data from Binance through tool calling.

Built as a companion project for the Medium article:
**[AI-Powered Trading Assistant with Spring AI and Binance API](https://medium.com/@meryemarroussi/ai-powered-trading-assistant-with-spring-ai-and-binance-api-4bd444a4bbfb)**

---

## Features

- Conversational AI assistant scoped to cryptocurrency markets and trading
- Two interaction modes: blocking (Ask) and streaming (Stream) via Server-Sent Events
- Live market data from Binance through Spring AI tool calling:
  - OHLC candlestick data (`/api/v3/klines`)
  - 24-hour rolling statistics (`/api/v3/ticker/24hr`)
  - Real-time price (`/api/v3/ticker/price`)
- Conversation memory with a sliding window of 10 messages
- System prompt loaded from a classpath resource for clean separation of concerns
- Embedded Thymeleaf frontend with markdown rendering

---

## Tech Stack

| Layer        | Technology                        |
|--------------|-----------------------------------|
| Language     | Java 25                           |
| Framework    | Spring Boot 4.1.0                 |
| AI           | Spring AI 2.0.0-RC2               |
| Model        | Claude Sonnet 4.6 (Anthropic)     |
| Market Data  | Binance REST API                  |
| Frontend     | Thymeleaf + marked.js             |
| Build        | Gradle                            |

---

## Project Structure

```
src/main/
├── java/com/crypto/assistant/
│   ├── AssistantApplication.java
│   ├── binance/
│   │   ├── BinanceClient.java          # RestClient wrapper for Binance API
│   │   ├── BinanceTools.java           # Spring AI @Tool definitions
│   │   └── model/
│   │       ├── Candle.java             # OHLC candlestick record
│   │       ├── TickerStats.java        # 24hr statistics record
│   │       └── TickerPrice.java        # Current price record
│   ├── controller/
│   │   ├── ChatController.java         # Serves the Thymeleaf frontend
│   │   └── ClaudeController.java       # REST endpoints /ask and /stream
│   └── service/
│       └── ClaudeService.java          # ChatClient orchestration
└── resources/
    ├── application.properties
    ├── prompts/
    │   └── system-prompt.st            # System prompt for Claude
    └── templates/
        └── index.html                  # Chat UI
```

---

## Prerequisites

- Java 25
- A valid [Anthropic API key](https://console.anthropic.com)
- Internet access to reach the Binance public REST API (no API key required)

---

## Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/your-username/trading-assistant.git
cd trading-assistant
```

**2. Set your Anthropic API key**

```bash
export ANTHROPIC_API_KEY=sk-ant-...
```

**3. Run the application**

```bash
./gradlew bootRun
```

**4. Open the assistant**

Navigate to `http://localhost:8080` in your browser.

---

## Usage

Type any question or request into the text area and press Enter.

Use the toggle to switch between two modes:

- **Ask**: sends a single request and displays the full response once it is complete.
- **Stream**: opens a Server-Sent Events connection and renders the response token by token as Claude generates it.

Example requests:

```
What is the current price of BTC?
Generate a full market report for ETH/USDT over the last 7 days.
Analyze the price action and volume for SOL/USDT using 4-hour candles.
What does a volume spike in a downtrend typically indicate?
Explain what RSI is and how traders use it.
```

---

## Configuration

All configuration lives in `src/main/resources/application.properties`.

| Property                                                    | Description                            |
|-------------------------------------------------------------|----------------------------------------|
| `spring.ai.anthropic.api-key`                               | Anthropic API key (reads from env var) |
| `spring.ai.anthropic.chat.model`                            | Claude model to use                    |
| `binance.base-url`                                          | Binance API base URL                   |
| `logging.level.org.springframework.ai.chat.client.advisor`  | Advisor debug logging                  |

To change the assistant's behavior, tone, or scope, edit `src/main/resources/prompts/system-prompt.st` directly. No Java code changes are required.

---
