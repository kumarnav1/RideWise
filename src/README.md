# RideWise — Modular Ride-Sharing System

## Overview
RideWise is a modular console-based ride-booking system built using Java and Low-Level Design (LLD) principles.

The project demonstrates:
- OOP concepts
- SOLID principles
- Strategy Pattern
- Layered architecture
- Dependency Injection
- Repository Pattern
- Separation of concerns

---

# Features

## Rider Features
- Register Rider
- Get Rider by ID

## Driver Features
- Register Driver
- View Available Drivers
- Update Driver Availability

## Ride Features
- Request Ride
- Match Driver using Strategy
- Complete Ride
- View All Rides

## Fare Features
- Calculate Fare using Strategy
- Generate Fare Receipt

---

# SOLID Principles Used

## SRP (Single Responsibility Principle)
Each class has one responsibility.

Examples:
- RiderService → rider operations
- DriverService → driver operations
- RideService → ride workflow
- FareStrategy → fare calculation logic

---

## OCP (Open Closed Principle)
New strategies can be added without modifying existing business flow.

Examples:
- New FareStrategy
- New RideMatchingStrategy

---

## LSP (Liskov Substitution Principle)
Any strategy implementation can replace another implementation.

Examples:
- NearestDriverStrategy
- LeastActiveDriverStrategy

---

## ISP (Interface Segregation Principle)
Small-focused interfaces are used.

Examples:
- RideMatchingStrategy
- FareStrategy

---

## DIP (Dependency Inversion Principle)
RideService depends on abstractions instead of concrete classes.

Example:
RideMatchingStrategy
FareStrategy

---

# Design Patterns Used

## Strategy Pattern
Used for:
- Driver matching
- Fare calculation

Strategies:
- NearestDriverStrategy
- LeastActiveDriverStrategy
- DefaultFareStrategy
- PeakHourFareStrategy

---

## Repository Pattern
Used for:
- RiderRepository
- DriverRepository
- RideRepository

Repositories handle storage logic.

---

# Project Structure

src/
│
├── app/
│   └── Main.java
│
├── model/
│   ├── Rider.java
│   ├── Driver.java
│   ├── Ride.java
│   ├── FareReceipt.java
│   ├── RideStatus.java
│   └── VehicleType.java
│
├── repository/
│   ├── RiderRepository.java
│   ├── DriverRepository.java
│   └── RideRepository.java
│
├── strategy/
│   ├── RideMatchingStrategy.java
│   ├── NearestDriverStrategy.java
│   ├── LeastActiveDriverStrategy.java
│   ├── FareStrategy.java
│   ├── DefaultFareStrategy.java
│   └── PeakHourFareStrategy.java
│
└── service/
    ├── RiderService.java
    ├── DriverService.java
    └── RideService.java

---

# Main Workflow

User
↓
Main/App
↓
RideService
↓
DriverService
↓
RideMatchingStrategy
↓
RideRepository
↓
Ride Created
↓
FareStrategy
↓
FareReceipt

---

# How to Run

## Step 1: Open terminal

## Step 2: Go to src directory

cd src

## Step 3: Compile project

javac app/Main.java

## Step 4: Run project

java app.Main

---

# Console Menu

1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

---

# Sample Flow

## Add Rider
Enter rider details.

## Add Driver
Enter driver details.

## Request Ride
- Select rider
- Enter distance
- Driver gets assigned automatically

## Complete Ride
- Enter ride ID
- Fare gets calculated
- Receipt gets generated

---

# Future Improvements

- Real distance calculation
- Database integration
- REST APIs
- Spring Boot integration
- Authentication
- Payment support
- Rating system
- Surge pricing
- Thread safety
- Microservices support

---

# LLD Framework Used

1. Find nouns → Classes
2. Find actions → Services
3. Find changing logic → Strategies
4. Find states → Enums
5. Find storage → Repositories
6. Connect relationships
7. Find orchestrator service
8. Inject strategies
9. Connect repositories
10. Walk complete flow


