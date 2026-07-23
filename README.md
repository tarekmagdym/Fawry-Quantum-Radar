# Fawry Quantum Radar

A simple Java project that simulates a traffic radar system.

## Rules

- Truck speed must not exceed 60 km/h.
- Private car speed must not exceed 80 km/h.
- Bus speed must not exceed 70 km/h.
- Seatbelt must be fastened.

If a car breaks one or more rules, the system creates a fine with all violations and the total amount.

## Project Structure

```
src
├── Main.java
├── model
├── radar
├── rules
└── service
```

## How to Run

Open the project in VS Code or any Java IDE, then run `Main.java`.

## Notes

- The project is built using simple OOP concepts.
- New rules can be added by creating a new class that implements the `Rule` interface.