# 🚚 Premium Real-time Delivery Tracking System

A sophisticated, full-stack real-time logistics tracking application featuring a premium Glassmorphism UI, dual-layer data persistence, and server-side geofencing.

![UI Preview](https://github.com/iam-ssrivastav/realtime-delivery-tracking/raw/main/src/main/resources/static/preview.png) *(Note: Placeholder for preview)*

## 🌟 Key Features

- **💎 Premium Glassmorphism UI**: High-end visual design with semi-transparent panels, backdrop filters, and subtle micro-animations.
- **📍 Real-time Tracking**: Live agent movement broadcasted via WebSockets (STOMP/SockJS).
- **💾 Dual-Layer Persistence**:
    - **PostgreSQL**: Stores full historical movement data for audit and reporting.
    - **Redis**: Caches the "Latest State" for high-performance, millisecond-latency retrieval.
- **🛡️ Fail-safe Integration**: Resilient backend logic that continues tracking even if auxiliary services (like Redis) are temporarily down.
- **🌐 Server-side Geofencing**: Automatic distance calculation and geofence breach alerts (300m radius).
- **🗺️ Interactive Map**: Powered by Leaflet.js with dark-mode tiles, breadcrumb trails, and pulsing destination markers.
- **📊 Live Event stream**: Real-time console on the dashboard showing system signals and delivery status.

## 🛠️ Tech Stack

- **Backend**: Java 17+, Spring Boot 3.2.2
- **Persistence**: Spring Data JPA (Postgres), Spring Data Redis
- **Messaging**: Spring WebSocket (STOMP)
- **Frontend**: Vanilla JS, Leaflet.js (Mapping), CSS3 (Glassmorphism + Animations)
- **Styling**: Google Fonts (Outfit), Custom CSS design system

## 🚀 Getting Started

### Prerequisites

- **PostgreSQL**: Database named `postgres` (or as configured in `application.properties`)
- **Redis**: Running on `localhost:6379`
- **Maven**: For dependency management

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/iam-ssrivastav/realtime-delivery-tracking.git
   cd realtime-delivery-tracking
   ```

2. **Configure Database**
   Update `src/main/resources/application.properties` with your credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Dashboard**
   Open `http://localhost:8080/index.html` in your browser.

## 📜 Architecture Overview

The system utilizes a "Speed vs History" approach:
1. When a location update arrives via WebSocket:
2. It is immediately pushed to **PostgreSQL** for a permanent audit trail.
3. It is simultaneously cached in **Redis** with a fail-safe wrapper.
4. The backend calculates the distance to the destination; if within 300m, a server-side alert is logged.
5. The combined update is broadcast to all subscribed clients.

## 🤝 Contributing

Feel free to fork this project and submit PRs. For major changes, please open an issue first to discuss what you would like to change.

---
Created with ❤️ by [iam-ssrivastav](https://github.com/iam-ssrivastav)
