#  Java Assignment – Inventory System using Collections & Design Patterns

##  Overview
This project implements an Inventory Management System in Java using:

- Java Collections Framework
- Design Patterns:
  - Singleton Pattern
  - Adapter Pattern

It demonstrates how modern systems can integrate legacy code while maintaining a structured and scalable design.

---

##  Features

- Manage products using ArrayList
- Add and store different product types
- Integrate legacy systems using Adapter Pattern
- Ensure single instance of inventory using Singleton Pattern
- Traverse products using Iterator

---

##  Project Structure

id="p9k2wd"  Assignment-8 │ ├── Main.java               # Main driver program ├── InventoryManager.java  # Singleton class for managing inventory ├── Product.java           # Product interface ├── NewProduct.java        # New product implementation ├── LegacyItem.java        # Existing legacy class ├── ProductAdapter.java    # Adapter class

---

##  Technologies Used

- Java
- Java Collections (ArrayList, Iterator)
- OOP Concepts
- Design Patterns

---

##  Design Patterns Used

###  Singleton Pattern
- Implemented in InventoryManager
- Ensures only one instance of inventory exists

###  Adapter Pattern
- Implemented using ProductAdapter
- Converts LegacyItem into Product interface
- Allows integration of old code with new system

---

##  How It Works

1. Create an inventory using Singleton instance
2. Add:
   - New products (NewProduct)
   - Legacy items via adapter (ProductAdapter)
3. Store all products in an ArrayList
4. Use Iterator to traverse and display product details

---

##  How to Run

1. Compile all files:
   bash    javac *.java    

2. Run the program:
   bash    java Main    

---

##  Sample Output

id="z8q4lm" New Product -> Name: Laptop New Product -> Name: Smartphone Legacy Item -> ID: 101, Description: Old Keyboard Legacy Item -> ID: 102, Description: Old Mouse

---

##  Learning Outcomes

- Understanding Java Collections (ArrayList, Iterator)
- Implementing Singleton Pattern
- Applying Adapter Pattern
- Integrating legacy systems with modern design
- Writing modular and scalable Java code

---

##  Author

- Kruti Dixit  
---

##  Note

This assignment demonstrates how collections and design patterns can be used together to build efficient and maintainable systems.

-
