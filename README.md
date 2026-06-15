Java Spring Boot Kafka Demo

A simple event-driven application built with Spring Boot and Apache Kafka.

Overview

This project demonstrates how to:

Produce messages to Kafka topics
Consume messages from Kafka topics
Expose REST endpoints for publishing events
Run Kafka locally using Docker
Build event-driven microservices with Spring Boot
Architecture
Client
|
v
REST API
|
v
Kafka Producer
|
v
Kafka Topic
|
v
Kafka Consumer
Tech Stack
Java 17+
Spring Boot 3.x
Spring Kafka
Apache Kafka
Docker & Docker Compose
Maven
Project Structure
src/main/java/com/example/demo

├── controller
│   └── MessageController.java
├── producer
│   └── MessageProducer.java
├── consumer
│   └── MessageConsumer.java
├── config
│   └── KafkaTopicConfig.java
└── KafkaDemoApplication.java
Prerequisites
Java 17+
Maven 3.9+
Docker Desktop

Verify installation:

java -version
mvn -version
docker --version
Running Kafka

Start Kafka:

docker compose up -d

Check running containers:

docker ps

Stop Kafka:

docker compose down
Application Configuration

Example application.yml:

spring:
kafka:
bootstrap-servers: localhost:9092

    consumer:
      group-id: demo-group
      auto-offset-reset: earliest

    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
Running the Application

Start the application:

mvn spring-boot:run

Or build and run:

mvn clean package

java -jar target/kafka-demo.jar
API Endpoints
Send Message
POST /messages?message=HelloKafka

Example:

curl -X POST \
"http://localhost:8080/messages?message=HelloKafka"

Response:

Message sent
Kafka Topics
Topic	Purpose
messages-topic	General messaging
orders-topic	Order events
notifications-topic	Notification events
Example Message Flow
Client sends request to REST API
Producer publishes event to Kafka
Kafka stores event in topic
Consumer receives event
Application processes event
Local Development

Run Kafka:

docker compose up -d

Run Spring Boot:

mvn spring-boot:run

Send test message:

curl -X POST \
"http://localhost:8080/messages?message=test"
Testing

Run all tests:

mvn test

Run integration tests:

mvn verify
Docker

Build image:

docker build -t kafka-demo .

Run container:

docker run -p 8080:8080 kafka-demo
Future Improvements
JSON message serialization
Avro schemas
Schema Registry
Retry mechanism
Dead Letter Topics (DLT)
Kafka Streams
Monitoring with Prometheus and Grafana
Kubernetes deployment
Contributing
Fork the repository
Create a feature branch
Commit changes
Open a pull reques

### Real-World Use Cases
E-commerce orders
Payment processing
Inventory updates
User activity events
Notification systems
Microservice communication
Event-driven architectures