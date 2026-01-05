# Subscription Management System (Console - Java)

A simple Java console application demonstrating **OOP principles**, **state management**, and **business rule enforcement**.

## 🚀 Features
- Create subscriptions
- Pause, resume, cancel subscriptions
- State-based business rule validation
- Console-based menu system

## 🧠 Concepts Used
- Object-Oriented Programming (OOP)
- Enum-based state management
- Service–Entity separation
- Business rule validation without exceptions
- Clean boolean-based flow control

## 🧱 Architecture
- **Main** → Controller (Console)
- **SubscriptionManager** → Service layer
- **Subscription** → Entity
- **SubscriptionStatus** → State enum

## 🔒 Business Rules
- Cancelled subscriptions cannot be reactivated
- Expired subscriptions cannot be modified
- Only active subscriptions can be paused
- Only paused subscriptions can be resumed

## ▶️ How to Run
1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `Main.java`
4. Use the console menu to test scenarios

## 📌 Notes
This project is intentionally kept simple to focus on **core backend logic** rather than UI or frameworks.


## 🖥 Sample Output

1 - Add Subscription
2 - Pause Subscription
3 - Resume Subscription
4 - Cancel Subscription
5 - List Subscriptions
0 - Exit

Subscription added.
Subscription paused.
Subscription resumed.
