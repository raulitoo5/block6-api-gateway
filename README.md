# Block6 – API Gateway 🌐

## Description
This project implements a simple **API Gateway** (`block6-api-gateway`) that connects to the microservice **block5-crud-validation**.  
The goal is to demonstrate two approaches for inter-service communication in a Spring Boot microservices architecture:

1. **RestTemplate**
2. **FeignClient**  

## Technologies Used 🛠️

 - Java 17
 - Spring Boot 3
 - Spring Web
 - Spring Cloud OpenFeign
 - H2 Database (for block5-crud-validation only)

## 📋 Prerequisites
Before running the project, make sure you have installed:
 - Java 17 or higher ✅
 - Maven ✅

## 💻 Installation
Clone the repositories

```
git clone <repository-url>
cd block5-crud-validation

git clone <repository-url>
cd block6-api-gateway
```

Build the project
block5-crud-validation:

``` sh
mvn clean install
```


Run the application
``` sh
mvn spring-boot:run
```

The application will start at:


http://localhost:8081


H2 Console (optional): http://localhost:8081/h2-console


## Architecture 🏗️

- **block5-crud-validation** runs on port **8081**.
- **block6-api-gateway** runs on port **8080**.
- The gateway acts as a client, forwarding requests to the CRUD service and returning the response.  

## Endpoints

### 1. RestTemplate Endpoint
- **GET /gateway/teacher-restTemplate/{id}**
- Calls internally: `GET http://localhost:8081/teachers/{id}`
- Returns `TeacherOutputDto` received from `block5-crud-validation`.

### 2. FeignClient Endpoint
- **GET /gateway/teacher-feign/{id}**
- Performs the same call using **FeignClient**.  

When we call an endpoint of this gateway controller, it internally calls the endpoint 
of the microservice (block5-crud-validation).