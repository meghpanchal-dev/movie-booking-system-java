# 🎬 Movie Booking System (Java)

A console-based movie ticket booking system built using Java with layered architecture and core OOP principles.

## 🚀 Features

- 🎥 Movies — Add, delete, and manage movies and shows  
- 🎟️ Booking — Seat selection, ticket generation, cancellation  
- 👤 Customer — Book and cancel tickets  
- 🛠️ Admin — Manage movies, shows, and view bookings  
- 💾 Persistence — Save bookings to file (`bookings.txt`)  

## 🧠 OOP Concepts Used

| Concept           | Where |
|------------------|------|
| Inheritance      | `Customer`, `Admin` extend `User` |
| Polymorphism     | `bookTicket()` implemented via `Bookable` interface |
| Abstraction      | Interface-based design (`Bookable`) |
| Encapsulation    | Private fields with getters |
| Layered Design   | `model`, `service`, `util`, `user` packages |


## 📁 Project Structure
```
movie-booking-system-java/
└── src/
├── main/ → Entry point (Main.java)
├── model/ → Movie, Show, Seat, Booking
├── service/ → BookingService, Bookable interface
├── user/ → User, Customer, Admin
└── util/ → FileHandler (file operations)
```

## ▶️ How to Run

```bash
javac -d . src/main/Main.java
java main.Main
```

## Default Admin Credentials
```
Password: root
```
