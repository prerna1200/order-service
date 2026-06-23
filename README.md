Order Service

Overview  
This is a Spring Boot microservice that handles customer orders. It communicates with the Restaurant Service to fetch menu data.

Description  
The service allows users to place orders. Before saving an order, it calls the Restaurant Service using REST API.

Features
- Place new orders
- Store order details
- Communicate with another microservice

Technologies Used
- Spring Boot
- Spring Data JPA
- H2 Database
- REST API
- RestTemplate

API Endpoints

POST /orders  
Used to place a new order

Example request  
{
"itemName": "Pizza",
"quantity": 2
}

How it Works

1. Order request is received
2. Order Service calls Restaurant Service
3. Menu data is fetched
4. Order is saved in database

How to Run

1. Make sure Restaurant Service is running
2. Run Order Service
3. Use curl or API tool to send request

Port  
This service runs on port 8080

Conclusion  
This service handles ordering functionality and demonstrates communication between microservices.