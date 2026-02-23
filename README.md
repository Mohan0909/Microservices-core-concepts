# 🚀 Kafka Producer–Consumer Microservice Demo

## 📌 Overview

This project demonstrates **asynchronous communication between microservices** using **Apache Kafka** and **Spring Boot**.

It consists of:

* **Kafka Producer Service** → Publishes Course events
* **Kafka Consumer Service** → Consumes and processes Course events

The system simulates real-time event streaming where structured JSON messages are transmitted via Kafka topics.

---

## 🧩 Services Included

### 🔹 Producer Service

Publishes Course data to Kafka topic.

**Base URL**

```
http://localhost:8081
```

**Responsibilities**

* Accept Course payload via REST API
* Serialize object → JSON
* Publish to Kafka topic

---

### 🔹 Consumer Service

Consumes Course events from Kafka.

**Base URL**

```
http://localhost:8083
```

**Responsibilities**

* Listen to Kafka topic
* Deserialize JSON → Object
* Store latest event in memory
* Expose API to fetch consumed data

---

## 🏗️ Architecture Flow

1. Client sends Course data → Producer API
2. Producer publishes event → Kafka Topic
3. Kafka Broker stores message
4. Consumer listens to topic
5. Consumer processes & exposes data via REST

---

## 📡 Kafka Topic Details

| Property         | Value            |
| ---------------- | ---------------- |
| Topic Name       | `mohan`          |
| Consumer Group   | `mohan-group2`   |
| Bootstrap Server | `localhost:9092` |

---

## 📂 Project Structure

```
producer/
 ├── controller/
 ├── service/
 ├── entity/
 └── config/

consumer/
 ├── controller/
 ├── service/
 ├── entity/
 └── config/
```

---

## 🧱 Course Event Payload

```json
{
  "courseId": 101,
  "title": "Kafka for Beginners",
  "trainer": "Mohan",
  "price": 4999.0
}
```

---

# 🔹 Producer API

## ➤ Publish Course Event

**Endpoint**

```
POST /kafka/publish
```

**Full URL**

```
http://localhost:8081/kafka/publish
```

**Request Body**

```json
{
  "courseId": 101,
  "title": "Kafka Mastery",
  "trainer": "Mohan",
  "price": 5999.0
}
```

**Functionality**

* Sends Course event to Kafka topic `mohan`

---

# 🔹 Consumer API

## ➤ Get Last Consumed Course

**Endpoint**

```
GET /kafka/get-course
```

**Full URL**

```
http://localhost:8083/kafka/get-course
```

**Response Example**

```json
{
  "courseId": 101,
  "title": "Kafka Mastery",
  "trainer": "Mohan",
  "price": 5999.0
}
```

Returns the **latest consumed message** from Kafka.

---

## ⚙️ Kafka Configuration

### Producer

```
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.producer.key-serializer=StringSerializer
spring.kafka.producer.value-serializer=JsonSerializer
```

---

### Consumer

```
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=mohan-group2

spring.kafka.consumer.key-deserializer=StringDeserializer
spring.kafka.consumer.value-deserializer=JsonDeserializer

spring.kafka.consumer.properties.spring.json.trusted.packages=*
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.enable-auto-commit=true
```

---

## ▶️ How to Run

### 1️⃣ Start Zookeeper

```
zookeeper-server-start.bat config/zookeeper.properties
```

### 2️⃣ Start Kafka

```
kafka-server-start.bat config/server.properties
```

### 3️⃣ Run Applications

Run in order:

1. Producer Service
2. Consumer Service

---

## 🧪 Testing Flow

1. Send POST request → Producer
2. Check Consumer logs
3. Call GET API → Consumer
4. View consumed Course data

---

## 📜 Key Features

* Event-driven communication
* JSON message streaming
* Producer–Consumer pattern
* Topic-based messaging
* Real-time data transfer
* Loose coupling between services

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Kafka
* Apache Kafka
* Maven
* Lombok

---

## 🎯 Learning Outcomes

* Understand Kafka architecture
* Implement Producer & Consumer
* Configure JSON serialization
* Manage consumer groups
* Build event-driven microservices

---

## 👨‍💻 Author

**Mohan Krishna**
Spring Boot | Microservices | Kafka | Backend Developer
