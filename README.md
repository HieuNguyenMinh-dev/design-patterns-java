# Design Patterns in Java

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Maven](https://img.shields.io/badge/Maven-3.x-blue?style=for-the-badge&logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Patterns](https://img.shields.io/badge/Patterns-4-purple?style=for-the-badge)

A comprehensive collection of classic **Gang of Four (GoF)** design patterns implemented in pure Java 17. Each pattern is demonstrated with a real-world use case to make the concepts practical and easy to understand.

---

## Patterns Implemented

### 1. Strategy Pattern
**Category:** Behavioral

Defines a family of algorithms, encapsulates each one, and makes them interchangeable. The Strategy pattern lets the algorithm vary independently from the clients that use it.

**Use case:** Payment processing with multiple payment methods (Credit Card, PayPal).

```java
PaymentContext context = new PaymentContext(new CreditCardPayment("1234-5678-9012-3456", "John Doe", "123"));
context.executePayment(99.99);

context.setStrategy(new PaypalPayment("john@example.com"));
context.executePayment(49.99);
```

---

### 2. Observer Pattern
**Category:** Behavioral

Defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

**Use case:** Event-driven order notifications where multiple listeners react to order creation.

```java
EventPublisher publisher = new EventPublisher();
publisher.subscribe("ORDER_CREATED", new EmailNotificationListener());

publisher.publish("ORDER_CREATED", new OrderCreatedEvent("ORD-001", "customer@email.com", 150.00));
```

---

### 3. Factory Method Pattern
**Category:** Creational

Defines an interface for creating an object, but lets subclasses decide which class to instantiate.

**Use case:** Notification system that creates different notification types (Email, SMS) based on channel.

```java
Notification emailNotif = NotificationFactory.create("EMAIL");
emailNotif.send("user@example.com", "Welcome to our platform!");

Notification smsNotif = NotificationFactory.create("SMS");
smsNotif.send("+1234567890", "Your OTP is 123456");
```

---

### 4. Decorator Pattern
**Category:** Structural

Attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

**Use case:** Logging system where a timestamp decorator wraps a console logger to add timestamps.

```java
Logger logger = new TimestampLoggerDecorator(new ConsoleLogger());
logger.log("Application started");
// Output: [2024-01-15 10:30:45] Application started
```

---

## Project Structure

```
design-patterns-java/
├── pom.xml
└── src/main/java/com/minhieu/patterns/
    ├── strategy/
    │   ├── PaymentStrategy.java
    │   ├── CreditCardPayment.java
    │   ├── PaypalPayment.java
    │   └── PaymentContext.java
    ├── observer/
    │   ├── EventPublisher.java
    │   ├── EventListener.java
    │   ├── OrderCreatedEvent.java
    │   └── EmailNotificationListener.java
    ├── factory/
    │   ├── NotificationFactory.java
    │   ├── Notification.java
    │   ├── EmailNotification.java
    │   └── SmsNotification.java
    └── decorator/
        ├── Logger.java
        ├── ConsoleLogger.java
        └── TimestampLoggerDecorator.java
```

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Build
```bash
mvn clean compile
```

---

## Key Takeaways

| Pattern | Type | Problem Solved |
|---------|------|----------------|
| Strategy | Behavioral | Avoid conditional logic for interchangeable algorithms |
| Observer | Behavioral | Decouple event producers from consumers |
| Factory | Creational | Decouple object creation from usage |
| Decorator | Structural | Add behavior to objects without modifying their class |

---

## Author

**Minh Hieu Nguyen**
- GitHub: [@MinhHieuNguyen0210](https://github.com/MinhHieuNguyen0210)
