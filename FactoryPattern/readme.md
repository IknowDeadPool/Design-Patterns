# Factory Method & Abstract Factory – Practical Implementation Guide

This README explains **when to use**, **what problem is solved**, and **how to implement**
the **Factory Method** and **Abstract Factory** design patterns using a **clear 4-step process**.
This is intended as a **mental checklist + interview reference**, not code documentation.

---

##  Factory Method Pattern

###  Problem Statement
You have **one type of product** with **multiple variations**, and you want to:
- Avoid hardcoded object creation (`new`)
- Eliminate `if / else` or `switch`
- Allow new product types without modifying existing code

**Examples**
- Vehicle → TwoWheeler, FourWheeler  
- Notification → Email, SMS, Push  
- Payment → Card, UPI, Wallet  

---

###  Solution Idea
Delegate object creation to **specialized factory subclasses**.
The client works with **abstractions**, and **polymorphism** decides which object is created.

The client:
- Knows which factory it is using
- Does **not** know which concrete object is created

---

###  4-Step Process (Factory Method)

#### **Step 1: Identify the Product**
Create a common interface or abstract class that represents the product.

> _“What is the object I want to create?”_

---

#### **Step 2: Create Concrete Products**
Implement the product interface for each variation.

> _“What are the different versions of this product?”_

---

#### **Step 3: Define the Factory Method**
Create a factory interface or abstract class that declares **one factory method**
returning the product type.

> _“Who is responsible for creating the product?”_

---

#### **Step 4: Implement Concrete Factories**
Create one factory per product variant.
Each factory decides **which concrete object** to instantiate using polymorphism.

> _“Which subclass decides which object gets created?”_

---

###  Mental Model
> **Factory Method = One product, many variants, creation decided by subclasses**

---

##  Abstract Factory Pattern

###  Problem Statement
You need to create **multiple related objects** that must belong to the **same family**.

You want to:
- Ensure product compatibility
- Prevent mixing products from different families
- Switch entire families at runtime

**Examples**
- UI Toolkit → Button + Checkbox + TextField (Windows vs Mac)
- Vehicle System → Vehicle + Engine + Tyre
- Cloud Provider → Storage + Compute + Network (AWS vs Azure)

---

###  Solution Idea
Create a **super factory** that produces a **family of related objects**.
Each concrete factory represents **one family**, ensuring consistency across all products.

The client:
- Selects one factory
- Automatically receives a compatible product family

---

###  4-Step Process (Abstract Factory)

#### **Step 1: Identify Product Families**
List all related products that must be created together.
Each product gets its own interface.

> _“Which objects must always be used together?”_

---

#### **Step 2: Create Concrete Product Families**
For each family, implement **all product interfaces**.
Each family represents one consistent variant.

> _“What does a complete family look like?”_

---

#### **Step 3: Define the Abstract Factory**
Create a factory interface that declares **multiple factory methods**,
one for each product type.

> _“Who creates the entire family of products?”_

---

#### **Step 4: Implement Concrete Factories**
Create one factory per family.
Each factory must only create products belonging to its own family.

> _“Which factory guarantees family consistency?”_

---

###  Mental Model
> **Abstract Factory = Multiple related products grouped as families**

---

##  Relationship Between the Two Patterns

- **Factory Method** creates a **single product**
- **Abstract Factory** creates **multiple related products**
- Abstract Factory is often implemented using **multiple Factory Methods**
- They are **distinct GoF patterns**, not extensions of one another

---

##  Pattern Selection Guide

| Scenario | Recommended Pattern |
|--------|---------------------|
| One product, many variants | Factory Method |
| Multiple related products | Abstract Factory |
| Enforce family consistency | Abstract Factory |
| Simple extensibility | Factory Method |

---

##  Key Takeaway
- Use **Factory Method** to delegate creation of a single product
- Use **Abstract Factory** to enforce consistency across product families
- Prefer abstractions and polymorphism over conditionals

---


