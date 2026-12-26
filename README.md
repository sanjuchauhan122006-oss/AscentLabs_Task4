# Task 4 - Mess Bill Splitter

This project is part of my Java Programming Internship at Ascent Labs.

## About the Project

The Mess Bill Splitter is a Java-based application that manages shared expenses among a group of members. It calculates the total expenses, individual share, outstanding balances and payment settlements.

## Features

- Register multiple members.
- Record expenses with payer name, amount and purpose.
- Display expense history.
- Calculate total expenses and individual shares.
- Calculate individual balances.
- Determine who should pay whom.
- Validate member names and expense amounts.

## Concepts Used and Their Implementation

### 1. Classes and Objects
The Expense class is used to represent individual expenses containing payer name, amount and purpose.

### 2. Constructors
Constructors are used to initialize expense details when an Expense object is created.

### 3. ArrayList
ArrayList is used to dynamically store member names and expense objects.

### 4. HashMap
HashMap is used to store member names as keys and their respective balances as values.

### 5. Scanner Class
Scanner is used to accept member details and expense information from the user.

### 6. Loops
For loops are used to register members, record expenses and calculate balances. Nested loops are used to match members who owe money with members who should receive money.

### 7. Conditional Statements
If-else statements are used to validate inputs and determine whether a member needs to pay or receive money.

### 8. Methods
The settlePayments() method separates the payment settlement logic from the main method, improving code readability.

### 9. Math.min()
This method determines the payment amount based on the outstanding balances of two members.

### 10. Formatted Output
The printf() method is used to display monetary values up to two decimal places.

## Tools Used

- Java
- Visual Studio Code
- Git and GitHub

## What I Learned

Through this task, I practiced Java Collections, Object-Oriented Programming, modular programming, expense calculation and payment settlement logic.

## Future Improvements

- Add exception handling for invalid numeric inputs.
- Improve currency rounding accuracy.
- Store expense records in a database.
- Develop a graphical user interface.

## Developed By

Sanju Chauhan