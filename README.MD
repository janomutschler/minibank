# MiniBank (Java OOP Practice)

A small console-based banking system built to practice core Java OOP concepts for my university course.

## Description

This is my first project in Java.  
I previously worked with C/C++, and built this project to understand how object-oriented programming is implemented in Java.

The application allows creating and managing bank accounts via a simple CLI.

## Features

- Create savings and checking accounts
- Deposit and withdraw money
- Transfer between accounts (checking only)
- Monthly interest for savings accounts
- Account statistics tracking
- Basic error handling with custom exceptions

## Tech / Concepts Used

- Classes & inheritance
- Abstract classes & interfaces
- Access modifiers
- Exception handling
- Static members
- Collections (`ArrayList`)

## Run

```bash
javac -d out $(find src -name "*.java")
java -cp out app.Main