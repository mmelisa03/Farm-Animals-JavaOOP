# 🐮 Farm Animals — Java OOP Project

### Overview
**Farm Animals** is a simple Java console application that demonstrates the four main principles of **Object-Oriented Programming (OOP)** — **abstraction**, **inheritance**, **polymorphism**, and **encapsulation** — using a fun farm theme.  

This project was created as part of my software engineering learning journey to strengthen my understanding of OOP fundamentals and provide a clear, readable example for portfolio review.

---

### 🧩 Key Concepts Demonstrated

#### 🔹 Abstraction
- The abstract class `Animal` defines shared attributes (`name`) and methods like `eat()` and the abstract method `makeSound()`.  
- Each subclass (e.g., `Cow`, `Pig`, `Chicken`) implements `makeSound()` in its own way.

#### 🔹 Inheritance
- Each animal class extends the `Animal` class and inherits its fields and methods.

#### 🔹 Polymorphism
- In the `Farm.java` file, multiple `Animal` objects are stored in a single array.
- Each object calls its own version of `makeSound()` and `eat()` despite being referenced as `Animal`.

#### 🔹 Encapsulation
- The `name` field is private, accessed via the `getName()` method, protecting data within each object.

---

### 🐷 Example Output
# Farm-Animals-JavaOOP

Bessie says Moo!
Bessie is grazing on grass.

Porky says Oink!
Porky is eating from the trough.

Henrietta says Cluck!
Henrietta is eating. 


---

### ⚙️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/mmelisa03/Farm-Animals-JavaOOP.git
2. Open the folder in your Java IDE
3. Run the Farm.java file - it contains the main() method.

🧠 Technologies Used
Java 17
VS Code

📚 Learning Goals

Reinforce understanding of OOP concepts through practical application.
Practice writing clean, readable, and reusable Java code.
Demonstrate core backend fundamentals for entry-level software engineering roles

✨ Author
Melisa Edmunds
GitHub: mmelisa03
