# 📘 OSM Kafka Service — Spring Boot + Kafka + MySQL

A production-ready event-driven microservice built with **Spring Boot**, **Apache Kafka**, and **MySQL**.  
This project demonstrates clean event-driven architecture using Kafka Producers & Consumers.

---

## 🚀 Tech Stack

| Component | Technology |
|----------|------------|
| Backend | Spring Boot 4 |
| Messaging | Apache Kafka |
| Serialization | JSON (Jackson + Spring Kafka) |
| Database | MySQL |
| Build Tool | Maven + Maven Wrapper |
| Language | Java 17+ |

---

## 📂 Project Structure
```
osm-kafka-service/
├── src/
│ ├── main/
│ │ ├── java/com/springboot/osm/...
│ │ └── resources/application.properties
│ ├── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
├── .gitignore
└── README.md
```


---

## ⚙️ Configuration

### 🔐 Environment Variables (Recommended)

Create a `.env` file or export env variables:
```
DB_URL=jdbc:mysql://localhost:xxxx/db?useSSL=false&serverTimezone=UTC
DB_USER=root
DB_PASSWORD=your-password
KAFKA_BOOTSTRAP=localhost:yyyy
```


## Running the Application
#### 1. Start Kafka locally
```
brew services start kafka
brew services start zookeeper
```

#### 2. Start the Spring Boot App
```
./mvnw spring-boot:run
```

## Test the API
#### Create User
```
POST http://localhost:xxxx/User/create
Content-Type: application/json

{
  "name": "Shubham",
  "email": "test@example.com"
}
```
✔ User saved to MySQL  
✔ Event published to Kafka  
✔ Consumer receives event
<br><br>
  
#### Create Product
```
POST http://localhost:xxxx/product/create
Content-Type: application/json

{
  "name": "Iphone 17 pro",
  "price": "150000",
  "stock": "3"
}
```
✔ Product saved to MySQL
<br><br>


#### Create Order
```
POST http://localhost:xxxx/User/create
Content-Type: application/json

{
  "userId": "1",
  "productId": "2",
  "quantity": "1"
}
```

✔ Order saved to MySQL  
✔ Event published to Kafka  
✔ Consumer receives event
<br><br>

## ⭐ Author

Shubham Sangawat



