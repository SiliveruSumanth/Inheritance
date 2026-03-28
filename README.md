# Inheritance in Java

## Overview

Inheritance is a core concept in Object-Oriented Programming (OOP) where one class (subclass) acquires the properties and behaviors of another class (superclass).

It helps in:

* Reusing existing code instead of rewriting it
* Creating a clear class hierarchy
* Enabling polymorphism (same method, different behavior)

At its core, inheritance represents an **IS-A relationship**:

* A Dog **is an** Animal
* A Car **is a** Vehicle

---

## Key Concepts

* **Superclass (Parent Class):** The class whose properties are inherited
* **Subclass (Child Class):** The class that inherits
* **extends keyword:** Used to inherit a class
* **implements keyword:** Used to inherit interfaces

---

## Types of Inheritance in Java

### 1. Single Inheritance

One subclass inherits from one superclass.

👉 When to use:

* When there is a clear, simple parent-child relationship

👉 Examples:

* Dog → Animal
* Car → Vehicle

---

### 2. Multilevel Inheritance

A chain of inheritance where a class inherits from a subclass, forming multiple levels.

👉 When to use:

* When behavior is built step-by-step

👉 Examples:

* Animal → Mammal → Dog
* Vehicle → FourWheeler → Car

---

### 3. Hierarchical Inheritance

Multiple subclasses inherit from a single superclass.

👉 When to use:

* When multiple classes share common behavior

👉 Examples:

* Dog, Cat, Cow → Animal
* Car, Bus → Vehicle

---

### 4. Multiple Inheritance (via Interfaces)

A class inherits from multiple sources using interfaces.

👉 Important:
Java does NOT support multiple inheritance with classes — only with interfaces.

👉 When to use:

* When a class needs capabilities from multiple unrelated sources

👉 Examples:

* FlyingCar → Fly + Drive
* AmphibiousVehicle → LandVehicle + WaterVehicle

---

### 5. Hybrid Inheritance

Combination of two or more types of inheritance (usually involves interfaces).

👉 When to use:

* Complex systems needing both hierarchy and multiple capabilities

👉 Examples:

* Vehicle → Car (single) + Car implements GPS (interface)
* Bus extends Vehicle + implements Fare

---

## What a Subclass Can Do

* Use parent class methods directly
* Override methods to change behavior
* Add new fields and methods
* Call parent constructor

---

## Advantages

* Code reusability
* Better organization
* Supports polymorphism
* Reduces redundancy

---

## Disadvantages

* Tight coupling between classes
* Harder to modify base class
* Can increase system complexity

---

## Comparison Table

| Type                   | Structure                      | Supported in Java            | Uses Interfaces | Complexity | Real Use Case Example     |
| ---------------------- | ------------------------------ | ---------------------------- | --------------- | ---------- | ------------------------- |
| Single Inheritance     | One parent → One child         | ✅ Yes                        | ❌ No            | Low        | Dog → Animal              |
| Multilevel Inheritance | Chain (A → B → C)              | ✅ Yes                        | ❌ No            | Medium     | Vehicle → Car → SportsCar |
| Hierarchical           | One parent → Multiple children | ✅ Yes                        | ❌ No            | Medium     | Animal → Dog, Cat         |
| Multiple               | Multiple parents → One child   | ❌ (classes) / ✅ (interfaces) | ✅ Yes           | High       | Fly + Drive → FlyingCar   |
| Hybrid                 | Combination of types           | ✅ (via interfaces)           | ✅ Yes           | High       | Vehicle + GPS + Fare      |

---

## Final Takeaway

* Use inheritance only when there is a **clear IS-A relationship**
* Avoid overusing it — deep hierarchies create complexity
* Prefer **interfaces** when combining behaviors

👉 If you misuse inheritance, your design becomes rigid and hard to maintain.
👉 If you use it correctly, your code becomes clean and reusable.
