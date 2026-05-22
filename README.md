# Multi-Asset Trading Simulator

A JavaFX desktop application that simulates trading across multiple asset classes. Built as an assignment for my OOP course. 

## Features

* **Live Market Table** — Browse available assets with current price, asset type, volatility rate, and 24h price change
* **Portfolio Tracker** — See your holdings, quantity owned, buying price, and total value in real time
* **Buy \& Sell** — Select any asset from the market, enter a quantity, and execute the trade
* **Next Day Simulation** — Advances the market by one day, with each asset type fluctuating according to its own volatility model
* **Profit/Loss Tracking** — Displays total portfolio profit or loss based on your average purchase price

## Asset Types

|Type|Volatility|
|-|-|
|Cryptocurrency|±8% daily|
|Stock|±4% daily|
|Commodity|±3% daily|
|Forex|±1% daily|

## Tech Stack

* Java 17
* JavaFX (FXML + Controller pattern)
* Maven

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA (or any Maven-compatible IDE)
3. Run `Launcher.java`

Starting balance is $100,000. Select an asset from the market table to buy, or select a holding in your portfolio to sell.

## Project Structure

```
src/main/java/
├── models/         # Asset, Stock, CryptoCurrency, Forex, Commodity
├── logic/          # Market, Portfolio, Holding
├── users/          # User, Trader
└── TradingController.java
```

## Learnings And Reflections

This project was an important learning experience for me. While the original vision was more ambitious, I learned that designing ideas is often easier than implementing them cleanly in code.



Some parts of the project are imperfect, and there are several features and architectural improvements I would approach differently now. However, building this simulator helped me better understand Object-Oriented Programming, GUI development, project structure, debugging, and the challenges of turning concepts into working software.



Rather than aiming for perfection, I chose to complete and publish the project as a record of my growth as a developer.

