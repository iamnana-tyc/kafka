# Kafka Practice Project

## 📌 Description

This project is a hands-on implementation of **Apache Kafka** using Spring Boot to understand how event-driven communication works in distributed systems.

It demonstrates how services communicate **asynchronously** via Kafka instead of direct HTTP calls, enabling loose coupling and scalability.

The system consists of:

* **Producer Service** – publishes rider location events
* **Consumer Service** – listens and processes events from Kafka topics

This project focuses not just on “making Kafka work”, but on understanding how Kafka behaves in real-world scenarios, including configuration, serialization, and runtime behavior.

---

## 🚀 Features

* Kafka Producer using `KafkaTemplate`
* Kafka Consumer using `@KafkaListener`
* JSON-based message exchange (serialization/deserialization)
* Custom event payload (`RiderLocation`)
* Multiple consumers with different **consumer groups**
* Error handling using `ErrorHandlingDeserializer`
* Topic creation via Spring (`NewTopic`)
* Manual topic management via Kafka CLI
* Docker-based Kafka & Zookeeper setup

---

## 🧠 Key Kafka Concepts Demonstrated

### 1. Asynchronous Communication

Instead of tightly coupled REST calls:

```
Service A → Service B
```

Kafka enables:

```
Producer → Kafka Topic → Consumer
```

This decouples services and allows them to evolve independently.

---

### 2. Producer → Topic → Consumer Flow

* Producer sends messages to a topic (`my-topic-new`)
* Kafka stores and distributes messages
* Consumer groups subscribe and process events

---

### 3. Consumer Groups & Message Distribution

The project uses multiple listeners:

```java
@KafkaListener(topics = "my-topic", groupId = "my-new-group")
@KafkaListener(topics = "my-topic", groupId = "my-new-group1")
```

This demonstrates:

* Each **consumer group receives all messages independently**
* Kafka supports **horizontal scaling** by distributing messages within a group

---

### 4. JSON Serialization & Deserialization

* Producer uses `JsonSerializer`
* Consumer uses `JsonDeserializer` (via `ErrorHandlingDeserializer`)

This enables seamless conversion:

```
Java Object → JSON → Java Object
```

---

### 5. Fault Tolerance in Consumers

The use of:

```
ErrorHandlingDeserializer
```

ensures that:

* Consumers do not crash on malformed messages
* Errors can be handled gracefully

---

### 6. DTO-Based Messaging (Data Contracts)

Messages are exchanged using a `RiderLocation` object.

This highlights an important concept:

> Producer and Consumer must agree on the **data contract**

In this project, the class is duplicated in both services, which works but introduces tight coupling.

---

## ⚠️ Important Learning: Topic Management & Configuration Drift

During development, topics were created in multiple ways:

* Programmatically using Spring (`NewTopic`)
* Manually using Kafka CLI
* Automatically by Kafka (auto-topic creation)

### 🔍 Key Insight

The producer sends messages to:

```
my-topic-new
```

But the application also defines:

```
my-new-topic
```

Kafka allows this because:

* Topics are independent of application code
* Producers can send to any existing topic
* Kafka may auto-create topics if enabled

### ⚠️ Why this matters

This leads to **configuration drift**, where:

* Code defines one topic
* Runtime uses another

#### Impact:

* Partition configuration may not be applied
* Scaling assumptions may be incorrect
* Behavior differs across environments

### ✅ Takeaway

Kafka does not enforce strict coupling between:

* Producer code
* Topic definitions
* Runtime infrastructure

This is powerful, but requires careful management in real systems.

---

## 🔑 Additional Observations & Learnings

### Partitioning & Message Keys

Currently, messages are sent without a key:

```java
kafkaTemplate.send("my-topic-new", location);
```

This means:

* Messages are distributed randomly across partitions
* No ordering guarantee per rider

In real systems, a key (e.g., `riderId`) should be used.

---

### Infrastructure Awareness

Kafka topics were inspected using:

```
kafka-topics --list --bootstrap-server localhost:9092
```

This reinforces that Kafka is stateful and behavior depends on runtime environment.

---

### Serialization Pitfalls

During development, issues like missing dependencies and class mismatches occurred.

This highlights that:

* Serialization is critical in Kafka systems
* Producer and Consumer must align in configuration and structure

---

## 🏗️ Architecture Overview

```
[REST API]
     ↓
[Producer Service]
     ↓
[Kafka Topic]
     ↓
[Consumer Service(s)]
```

---

## 🔧 API Endpoint

Trigger event publishing:

```
POST http://localhost:8080/api/send?message=Hello
```

---

## 🐳 Kafka Setup (Docker)

Kafka and Zookeeper are started using Docker containers.

Example:

```bash
docker run -d --name zookeeper \
-p 2181:2181 \
-e ZOOKEEPER_CLIENT_PORT=2181 \
-e ZOOKEEPER_TICK_TIME=2000 \
confluentinc/cp-zookeeper:7.5.0

docker run -d --name kafka \
-p 9092:9092 \
-e KAFKA_BROKER_ID=1 \
-e KAFKA_ZOOKEEPER_CONNECT=localhost:2181 \
-e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
-e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
confluentinc/cp-kafka:7.5.0
```

## 🎯 Key Takeaways

* Kafka enables event-driven architecture
* Services become loosely coupled
* Topics act as a communication layer
* Consumer groups enable scalability
* Misconfiguration can lead to hidden runtime issues
* Understanding Kafka requires both code and infrastructure awareness


## 🧑‍💻 Author

This project was built as a practical exercise to understand Kafka fundamentals and real-world event-driven architecture.
