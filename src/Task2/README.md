# 🚖 Taxi Ticket Application

A simple Java program that simulates a taxi service using Object-Oriented Programming (OOP).  
This project includes classes to store ticket information, calculate travel details, and show trip data.

---

## 📂 Project Structure

```
src/
└── Task2/
    ├── MainApp.java
    ├── TaxiTicket.java
    └── TicketInfo.java
```

---

## 💡 Features
- Create and display taxi ticket information
- Show trip details (start, destination, price)
- Display estimated travel duration and taxi status
- Demonstrate OOP concepts such as class, object, method, and record

---

## 🧠 Concepts Used
- **Encapsulation** — data is stored in objects  
- **Composition** — `TaxiTicket` contains a `TicketInfo` object  
- **Record** — `TicketInfo` uses Java Record to store fixed data  
- **Method Interaction** — `MainApp` calls methods from other classes

---

## 🧰 How to Run
1. Open the project in **IntelliJ IDEA**, **Eclipse**, or **VS Code**.
2. Make sure all files are inside the same package `Task2`.
3. Run the `MainApp.java` file.

### 🖥️ Command Line
If running from terminal:
```bash
javac Task2/*.java
java Task2.MainApp
```

---

## 📝 Example Output
```
=== TAXI TICKET DETAIL ===
Passenger Name : Alice
From           : Downtown
To             : Airport
Price          : $50.0
Distance       : 30.0 km
Speed          : 60.0 km/h
===========================
Status: Taxi is moving.
Route: Downtown → Airport
Estimated Duration: 30.0 minutes
Speed decreased by 20.0 km/h. Current speed: 40.0 km/h
Speed increased by 15.0 km/h. Current speed: 55.0 km/h
```

---

## 📖 JavaDoc
To generate the documentation in HTML format:

```bash
javadoc -d doc Task2/*.java
```

Then open:
```
doc/index.html
```

---

## 👨‍💻 Author
**Your Name**  
Date: October 27, 2025  
Course: Object-Oriented Programming (OOP)
