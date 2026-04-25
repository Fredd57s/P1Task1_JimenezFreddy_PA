# Social Media Reporting & Notification System

This repository contains a Spring Boot backend application designed for managing social media reports and notifications. The project serves as a practical demonstration of core Spring Framework concepts, including Dependency Injection (IoC), Global Exception Handling, and HTTP Interceptors.

##  Key Features

### 1. Dependency Injection & IoC
The system follows the **Dependency Inversion Principle (DIP)** to achieve loose coupling.
* **Abstractions**: Uses a `NotificationService` interface.
* **Implementations**: Includes both `PushNotificationServiceImpl` and `SmsNotificationServiceImpl`.
* **Injection Strategy**: Utilizes **Constructor Injection** in the `SocialMediaReportService` to ensure mandatory dependencies are provided and to facilitate unit testing with mocks.

### 2. Robust Exception Handling
The application implements a centralized error management strategy to ensure clean and secure API responses.
* **Global Exception Handler**: Annotated with `@ControllerAdvice` to intercept exceptions across all controllers.
* **Custom Exceptions**: Includes `ReportNotFoundException` (mapped to HTTP 404) and `InvalidReportDataException` (mapped to HTTP 400).
* **Standardized Responses**: All errors return a consistent `ErrorInfo` JSON object containing the URL, a sanitized error message, and a timestamp.

### 3. HTTP Interceptors (Middleware)
A `CustomRequestInterceptor` is registered to manage the request/response lifecycle:
* **Pre-Handle**: Validates **Authentication** (Bearer Token) and performs **Logging** of the request URI.
* **Post-Handle**: Injects security-related headers into the response.
* **After-Completion**: Calculates and logs the **Performance Timing** (execution time in ms).

##  Tech Stack
* **Java 21**
* **Spring Boot**
* **Maven** (Dependency Management)

## Project Structure
```text
src/main/java/com/task/P1Task1_JimenezFreddy/
├── config/             # Web configuration and Interceptor registration
├── controller/         # REST Controllers (API Endpoints)
├── exception/          # Custom exceptions and Global Handler
├── interceptor/        # HTTP Interceptor logic
├── model/              # Data models (Records)
└── service/            # Business logic and Interfaces
    └── impl/           # Service implementations 
```

## How to Run
-------------
1. Clone the repository:
   ```bash
   git clone [https://github.com/tu-usuario/P1Task1_JimenezFreddy.git](https://github.com/tu-usuario/P1Task1_JimenezFreddy.git)

## How to Run
-------------
1.  Bashgit clone \[https://github.com/tu-usuario/P1Task1\_JimenezFreddy.git\](https://github.com/tu-usuario/P1Task1\_JimenezFreddy.git)
    
2.  Open the project in **IntelliJ IDEA**.
    
3.  Ensure you have **JDK 21** configured.
    
4.  Run the application via P1Task1JimenezFreddyApplication.java.
    
5.  The server will start at http://localhost:8080.
    

## Testing the API
------------------
You can test the endpoints using **Postman**. Remember to include the Authorization: Bearer header to pass the interceptor security check.

*   **Process Report**: POST /api/reports/process
    
*   **Get Report by ID**: GET /api/reports/{id}
    
## Author
---------

*   **Freddy Jimenez** - Ingeniería en Tecnolgías dela Información (7th Semester) - Ecuador