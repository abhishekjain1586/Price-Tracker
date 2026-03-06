# Price Tracker

A modern Android application built with Jetpack Compose that provides real-time stock price tracking using WebSockets.

## 🚀 Features

- **Real-time Updates**: Live stock price updates using WebSocket technology.
- **Comprehensive Feed**: Track a variety of popular stocks including AAPL, GOOG, TSLA, AMZN, and more.
- **Detailed View**: Tap on any stock to see detailed information and price history.
- **Modern UI**: Built entirely with Jetpack Compose for a smooth and responsive user experience.
- **Clean Architecture**: Follows SOLID principles and Clean Architecture for maintainability and testability.

## 🛠 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking**: [OkHttp](https://square.github.io/okhttp/) (WebSockets)
- **Serialization**: [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization)
- **Asynchronous Programming**: [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)
- **Navigation**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- **Architecture**: MVVM with Clean Architecture (Domain, Data, and UI layers)

## 🏗 Project Structure

The project is organized into three main layers:

- **`domain`**: Contains the business logic, entity models (`Stock`), and repository interfaces.
- **`data`**: Handles data sourcing, including the `WebSocketService` implementation and repository concrete classes.
- **`ui`**: Contains the Compose UI components, ViewModels, and navigation logic.

---

*Note: This app uses `wss://ws.postman-echo.com/raw` for demonstration purposes to simulate real-time data flow.*
