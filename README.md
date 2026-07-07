# Car Rental System

A simple Java-based Car Rental Management System that allows users to manage car rentals, customers, and track rental transactions.

## Features

- **Car Management**: Add and manage a fleet of vehicles with details like brand, model, and daily rental price
- **Customer Management**: Register and manage customer information
- **Rental Management**: Rent cars to customers and track rental duration and costs
- **Car Availability**: Track which cars are available or currently rented
- **Rental History**: Maintain records of all rental transactions

## Project Structure

```
Car Rental System/
├── src/
│   ├── Main.java          # Entry point with sample data
│   ├── Car.java           # Car class with properties and methods
│   ├── Customer.java      # Customer class
│   ├── Rental.java        # Rental transaction class
│   └── RentalSystem.java  # Main rental system logic
├── README.md              # This file
└── Car Rental System.iml  # IntelliJ IDEA project file
```

## Classes Overview

### Car
- Manages car details: ID, brand, model, and daily rental rate
- Tracks availability status (rented/available)
- Methods: `rent()`, `creturn()`, `isAvailable()`

### Customer
- Stores customer information and booking details

### Rental
- Records rental transactions
- Stores: car, customer, rental duration, and total rental price

### RentalSystem
- Core system managing cars, customers, and rentals
- Features interactive menu for users to:
  - View available cars
  - Rent a car
  - Return a car
  - View rental history

### Main
- Application entry point
- Pre-loads sample cars (Mahindra Thar, Suzuki Wagon-R, Audi A4 Sedan)
- Launches the interactive menu

## Available Cars

| ID | Brand | Model | Price/Day |
|----|-------|-------|-----------|
| 1 | Mahindra | Thar | ₹1500 |
| 2 | Suzuki | Wagon-R | ₹800 |
| 3 | Audi | A4 Sedan | ₹2000 |

## How to Run

1. **Compile the project:**
   ```bash
   javac src/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp src Main
   ```

3. **Follow the interactive menu** to:
   - View available cars
   - Rent a car (provide car ID, customer details, and rental duration)
   - Return a car
   - View rental summaries

## Future Enhancements

- Add database integration for persistent data storage
- Implement payment processing
- Add user authentication
- Generate rental invoices
- Add search and filter functionality
- Implement late return charges

## Requirements

- Java 8 or higher
- IntelliJ IDEA (optional, for development)

## Author

Created as a simple car rental management system project.

## License

Open source - feel free to use and modify as needed.

