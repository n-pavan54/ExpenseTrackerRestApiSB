Expense Tracker REST API 💰
A full-stack Expense Tracker application built with Spring Boot (REST API) and React (frontend).

📋 Table of Contents
Overview
Tech Stack
Features
Project Structure
Prerequisites
Setup & Installation
API Endpoints
Sample Requests
Configuration
🚀 Overview
This application allows users to manage their daily expenses. The backend exposes REST APIs built with Spring Boot, while the frontend is a React application that consumes these APIs.

Expense Fields:

Field	Type	Example
title	String	Office Lunch
description	String	Team lunch at Italian restaurant
amount	Long	24575
category	String	enjoy
paymentMode	String	upi
expenseDate	Date	2025-01-10
merchantName	String	Olive Garden
location	String	New York
🛠 Tech Stack
Backend:

Java 17+
Spring Boot 3.x
Spring Data JPA
MySQL / H2 Database
Maven
Frontend:

React 18
Axios / Fetch API
Bootstrap / Tailwind (UI)
✨ Features
➕ Create a new expense
📖 Get all expenses
🔍 Get expense by ID
🏷️ Get expenses by category
✏️ Update an existing expense
❌ Delete an expense
📁 Project Structure
expense-tracker/
├── backend/
│   └── src/main/java/com/example/expensetracker/
│       ├── controller/
│       │   └── ExpenseController.java
│       ├── model/
│       │   └── ExpenseTracker.java
│       ├── repository/
│       │   └── ExpenseTrackerRepository.java
│       ├── service/
│       │   └── ExpenseTrackerService.java
│       └── ExpenseTrackerApplication.java
│   └── src/main/resources/
│       └── application.properties
├── frontend/
│   └── src/
│       ├── components/
│       ├── App.js
│       └── index.js
└── README.md
✅ Prerequisites
Make sure you have the following installed:

JDK 17 or above → Download
Maven → Download
Node.js & npm → Download
MySQL (or H2 in-memory DB) → Download
⚙️ Setup & Installation
1️⃣ Clone the repository
git clone https://github.com/your-username/expense-tracker.git
cd expense-tracker
2️⃣ Backend Setup (Spring Boot)
cd backend
Configure the database in src/main/resources/application.properties:

server.port=9090

# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=root
spring.datasource.password=yourpassword

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
💡 Set the port to 9090 (or update your React API calls to match 8080).

Run the backend:

mvn spring-boot:run
Backend will start at: http://localhost:9090

3️⃣ Frontend Setup (React)
cd frontend
npm install
npm start
Frontend will start at: http://localhost:3000

🔗 API Endpoints
Base URL: http://localhost:9090/expense

Method	Endpoint	Description
POST	/expense/create	Create a new expense
GET	/expense/getexpenses	Get all expenses
GET	/expense/getexpense/{expenseId}	Get expense by ID
GET	/expense/getexpense/cat/{category}	Get expenses by category
PUT	/expense/update/{expenseId}	Update an expense by ID
DELETE	/expense/del/{expenseId}	Delete an expense by ID
GET	/expense/hello	Test endpoint
📬 Sample Requests
➕ Create Expense
curl -X POST http://localhost:9090/expense/create \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Office Lunch",
    "description": "Team lunch at Italian restaurant",
    "amount": 24575,
    "category": "enjoy",
    "paymentMode": "upi",
    "expenseDate": "2025-01-10",
    "merchantName": "Olive Garden",
    "location": "New York"
  }'
✏️ Update Expense (ID: 1)
curl -X PUT http://localhost:9090/expense/update/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Team Dinner",
    "description": "Updated team dinner",
    "amount": 30000,
    "category": "enjoy",
    "paymentMode": "card",
    "expenseDate": "2025-01-10",
    "merchantName": "Olive Garden",
    "location": "New York"
  }'
🗑️ Delete Expense (ID: 1)
curl -X DELETE http://localhost:9090/expense/del/1
🌐 CORS Configuration
Since the React app (localhost:3000) and Spring Boot (localhost:9090) run on different ports, add CORS support in the controller:

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/expense")
public class ExpenseController { ... }
Or globally via a config class:

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE");
            }
        };
    }
}
🧪 Testing
Use Postman or Thunder Client to test the APIs, or run:

# Verify backend is running
curl http://localhost:9090/expense/hello
# → "SpringBoot is Esay When you understand core java"
