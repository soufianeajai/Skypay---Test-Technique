# SkyPay Banking Service - Technical Test

A Spring Boot application that implements basic banking operations including deposits, withdrawals, and account statement generation with comprehensive error handling and validation.

## 🚀 Technologies Used

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Web MVC**
- **Spring Boot Validation**
- **Lombok** - For reducing boilerplate code
- **JUnit 5** - For unit testing
- **Mockito** - For mocking in tests
- **AssertJ** - For fluent assertions
- **Maven** - For dependency management and build automation

## 🏗️ Project Structure

```
BankingService/
├── src/
│   ├── main/
│   │   ├── java/com/skypay/bankingservice/
│   │   │   ├── BankingServiceApplication.java        # Main application class
│   │   │   ├── controllers/
│   │   │   │   └── AccountController.java            # REST API endpoints
│   │   │   ├── services/
│   │   │   │   ├── AccountService.java               # Service interface
│   │   │   │   └── Account.java                      # Service implementation
│   │   │   ├── models/
│   │   │   │   └── Transaction.java                  # Transaction entity
│   │   │   ├── dtos/
│   │   │   │   └── TransactionRequestDto.java        # Request DTO
│   │   │   ├── exceptions/
│   │   │   │   ├── InvalidAmountException.java       # Custom exceptions
│   │   │   │   └── InsufficientBalanceException.java
│   │   │   └── advices/
│   │   │       ├── GlobalExceptionHandler.java       # Global error handling
│   │   │       ├── GlobalResponseWrapper.java        # Response wrapper
│   │   │       ├── ApiResponse.java                  # Standardized responses
│   │   │       └── ApiError.java                     # Error response structure
│   │   └── resources/
│   │       └── application.properties                # Application configuration
│   └── test/
│       └── java/com/skypay/bankingservice/
│           ├── BankingServiceApplicationTests.java   # Integration tests
│           └── services/
│               └── AccountServiceTest.java           # Unit tests
└── pom.xml                                          # Maven configuration
```

## 🔧 Core Features

### 1. Account Operations
- **Deposit**: Add money to account with positive amount validation
- **Withdraw**: Remove money from account with balance verification
- **Balance Tracking**: Real-time balance calculation
- **Transaction History**: Complete audit trail of all operations

### 2. RESTful API Endpoints
```http
POST /api/v1/account/deposit
POST /api/v1/account/withdraw
GET  /api/v1/account/statement
```

### 3. Error Handling
- **InvalidAmountException**: Thrown for negative or zero amounts
- **InsufficientBalanceException**: Thrown when withdrawal exceeds balance
- **Global Exception Handler**: Centralized error response management
- **Validation**: Input validation with descriptive error messages

### 4. Response Structure
All API responses follow a consistent structure:
```json
{
  "data": {},
  "error": null,
  "success": true,
  "timestamp": "2025-12-15T10:30:00",
  "path": "/api/v1/account/deposit"
}
```

## 🧪 Testing

### Test Coverage
The project includes comprehensive unit tests covering:

#### AccountServiceTest
- ✅ **deposit_ShouldIncreaseBalanceAndRecordTransaction**: Verifies successful deposits
- ✅ **deposit_ShouldThrowException_WhenAmountIsNegative**: Validates negative amount handling
- ✅ **withdraw_ShouldDecreaseBalanceAndRecordTransaction**: Verifies successful withdrawals
- ✅ **withdraw_ShouldThrowInsufficientBalanceException**: Validates insufficient balance handling
- ✅ **printStatement_ShouldPrintCorrectlyFormattedStatement**: Verifies statement formatting
