# 📈 Stock Tracker API

A comprehensive real-time stock tracking application built with Spring Boot that provides live stock data, historical analysis, and portfolio management capabilities.

![Java](https://img.shields.io/badge/Java-25-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen?style=flat-square&logo=spring)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=flat-square&logo=postgresql)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-red?style=flat-square&logo=apache-maven)

## 🚀 Features

### Core Functionality
- **Real-time Stock Quotes** - Get live stock prices and market data
- **Historical Data Analysis** - Access up to 30 days of historical stock data
- **Company Overview** - Detailed company information and financial metrics
- **Favorite Stocks Management** - Save and track your preferred stocks
- **Live Portfolio Tracking** - Monitor all favorite stocks with real-time prices

### Technical Highlights
- **RESTful API Design** - Clean, intuitive REST endpoints
- **Reactive Programming** - WebFlux integration for non-blocking operations
- **Caching Strategy** - Optimized performance with Spring Cache
- **Database Integration** - PostgreSQL with JPA/Hibernate
- **External API Integration** - Alpha Vantage financial data provider
- **Error Handling** - Comprehensive exception management
- **Data Validation** - Request validation and sanitization

## 🛠️ Technology Stack

### Backend
- **Java 25** - Latest Java features and performance improvements
- **Spring Boot 3.5.6** - Enterprise-grade application framework
- **Spring WebFlux** - Reactive web framework for scalability
- **Spring Data JPA** - Database abstraction and ORM
- **Spring Cache** - Performance optimization through caching

### Database
- **PostgreSQL** - Robust relational database
- **Supabase** - Cloud database hosting

### External Services
- **Alpha Vantage API** - Real-time and historical stock market data

### Development Tools
- **Maven** - Dependency management and build automation
- **Lombok** - Code generation for cleaner Java code
- **Spring Boot DevTools** - Enhanced development experience

## 📋 API Endpoints

### Stock Data
```http
GET /api/v1/stocks/{symbol}
```
Get current stock price and basic information

```http
GET /api/v1/stocks/{symbol}/overview
```
Get detailed company overview and financial metrics

```http
GET /api/v1/stocks/{symbol}/history?days=30
```
Get historical stock data (default: 30 days)

### Favorites Management
```http
POST /api/v1/stocks/favorites
```
Add a stock to favorites list

```http
GET /api/v1/stocks/favorites
```
Get all favorite stocks with live prices

## 🏗️ Architecture

### Project Structure
```
src/main/java/com/example/stock_tracker/
├── client/          # External API clients
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── exception/      # Custom exception handling
├── model/          # JPA entities
├── repository/     # Data access layer
└── service/        # Business logic layer
```

### Key Design Patterns
- **Repository Pattern** - Data access abstraction
- **DTO Pattern** - Clean data transfer between layers
- **Builder Pattern** - Immutable object construction
- **Dependency Injection** - Loose coupling and testability
- **Service Layer** - Business logic separation

## 🚦 Getting Started

### Prerequisites
- Java 25+
- Maven 3.6+
- PostgreSQL database
- Alpha Vantage API key

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/stock-tracker.git
   cd stock-tracker
   ```

2. **Configure database**
   Update `application.properties` with your database credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/stocktracker
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Set up Alpha Vantage API**
   Get your free API key from [Alpha Vantage](https://www.alphavantage.co/support/#api-key) and update:
   ```properties
   alpha.vantage.api.key=YOUR_API_KEY
   ```

4. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## 📊 Usage Examples

### Get Stock Quote
```bash
curl -X GET "http://localhost:8080/api/v1/stocks/AAPL"
```

Response:
```json
{
  "symbol": "AAPL",
  "price": 175.25,
  "lastUpdated": "2024-01-15"
}
```

### Add to Favorites
```bash
curl -X POST "http://localhost:8080/api/v1/stocks/favorites" \
  -H "Content-Type: application/json" \
  -d '{"symbol": "TSLA"}'
```

### Get Historical Data
```bash
curl -X GET "http://localhost:8080/api/v1/stocks/GOOGL/history?days=7"
```

## 🔧 Configuration

### Application Properties
Key configuration options in `application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://your-db-url
spring.jpa.hibernate.ddl-auto=update

# API Configuration  
alpha.vantage.base.url=https://www.alphavantage.co/query
alpha.vantage.api.key=your-api-key

# Caching
spring.cache.type=simple
```

## 🧪 Testing

Run the test suite:
```bash
mvn test
```

The project includes:
- Unit tests for service layer
- Integration tests for API endpoints
- Mock testing for external API calls

## 📈 Performance Features

- **Caching**: Stock quotes are cached to reduce API calls and improve response times
- **Reactive Programming**: Non-blocking I/O for better scalability
- **Connection Pooling**: Optimized database connections
- **Lazy Loading**: Efficient data fetching strategies

## 🔒 Security Considerations

- Input validation and sanitization
- SQL injection prevention through JPA
- API rate limiting considerations
- Secure credential management

## 🚀 Future Enhancements

- [ ] Real-time WebSocket stock updates
- [ ] Advanced portfolio analytics
- [ ] Stock alerts and notifications
- [ ] Technical indicators calculation
- [ ] User authentication and authorization
- [ ] Mobile app integration
- [ ] Docker containerization
- [ ] Comprehensive testing coverage

## 📝 Development Highlights

This project demonstrates proficiency in:

- **Enterprise Java Development** - Modern Spring Boot application architecture
- **API Design** - RESTful services following best practices
- **Database Design** - Relational database modeling and optimization
- **External Integration** - Third-party API consumption and error handling
- **Performance Optimization** - Caching strategies and reactive programming
- **Clean Code** - SOLID principles and design patterns
- **Modern Java Features** - Records, builders, and functional programming

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📧 Contact

**Your Name** - your.email@example.com

Project Link: [https://github.com/yourusername/stock-tracker](https://github.com/yourusername/stock-tracker)

---

⭐ **Star this repository if you found it helpful!**


