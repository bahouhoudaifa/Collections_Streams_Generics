# 📘 Java Collections and Generics – Practical Work (TP)

---
### 👤 By: Houdaifa Bahou

---


## 🚀 Project Overview

This project is a hands-on activity designed to demonstrate fundamental concepts in **Java Collections Framework (Lists, Maps, Sets, Streams)** and **Generics**.

The implementation is structured into two main parts: managing different data structures and creating reusable, type-safe code using Generics (similar to a basic Service/DAO pattern).

## 🛠️ Technologies Used

* **Language:** Java 
* **Concepts:**
    * `List` (ArrayList)
    * `Map` (HashMap)
    * `Set` (HashSet)
    * Streams API
    * Generic Classes (`<T>`)
    * Generic Interfaces (`IService<T>`)

## 📂 Project Structure

The project code is organized into several classes to reflect the structure of the TP:

| Component                   | Description |
|:----------------------------| :--- |
| `Product.java`              | Business object for product management.
| `ProductManagementApp.java` | Main application for List operations (Part I.1).
| `GradesManagement.java`     | Application for Map operations (Part I.2). 
| `groupManagement.java`      | Application for Set operations (Part I.3). 
| `GenericStorage.java`       | **Generic Class** implementation (`<T>`).
| `Application.java`          | Comprehensive test class for `GenericStorage` (`Integer`, `String`, `Double`).
| `IMetier.java`              | **Generic Interface** defining CRUD methods (`<T>`). 
| `MetierProduitImpl.java`   | Implementation of `IMetier<Product>`. 
| `ApplicationProduit.java`   | Menu-driven application for the generic service (Part II.2).

## I. Collections & Streams Execution

This section demonstrates the execution of the List, Map, and Set operations using the Java Collections Framework and Streams.

### 1. Product Management (List Operations)

Shows adding, removing, updating, and searching elements in an `ArrayList<Product>`.

**Execution Screenshot:**
![Exercise 1 Execution](Images/img1.png)

### 2. Grade Management (Map & Lambda Operations)

Demonstrates using a `HashMap<String, Double>` to manage grades, calculating statistics (Max, Min, Avg), and iterating with Lambda expressions.

**Execution Screenshot:**
![Exercise 1 Execution](Images/img2.png)

### 3. Group Management (Set Operations)

Illustrates the use of `HashSet<String>` to find the **Union** and **Intersection** of two student groups.

**Execution Screenshot:**
![Exercise 1 Execution](Images/img3.png)

## II. Generics Implementation and Testing

This section focuses on the implementation and testing of the Generic components, emphasizing type safety and code reuse.

### 1. Generic Class Test (`GenericStorage<T>`)

The `Application.java` test class validates the generic `GenericStorage` implementation using multiple types (`Integer`, `String`, `Double`), confirming all methods (`add`, `get`, `remove`, `getSize`) work correctly.

**Execution Screenshot:**
![Exercise 2 Execution](Images/img4.png)

### 2. Generic Service Application (`IMetier<T>`)

The `ApplicationProduit.java` provides a console menu demonstrating how the `MetierProduitImpl` uses the generic `IMetier<Product>` interface to manage products through a simple CRUD (Create, Read, Update, Delete) interface.

**Execution Screenshot (Menu Interaction):**
![Exercise 2 Execution](Images/img5.png)
![Exercise 2 Execution](Images/img6.png)
![Exercise 2 Execution](Images/img7.png)
![Exercise 2 Execution](Images/img8.png)
---
