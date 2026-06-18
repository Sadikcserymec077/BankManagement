
<div align="center">

# 🏦 Bank Management System

### *A Console-Based Java Banking Application*

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Object%20Oriented-blue?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)

> **A clean, secure, and fully functional bank management application built using core Java concepts including Object-Oriented Programming, encapsulation, and interactive console I/O.**

</div>

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Features](#-features)
- [Project Structure](#-project-structure)
- [Class Design](#-class-design)
- [How It Works](#-how-it-works)
- [Getting Started](#-getting-started)
- [Sample Output](#-sample-output)
- [Concepts Used](#-concepts-used)
- [Author](#-author)

---

## 🧾 About the Project

The **Bank Management System** is a console-based Java application that simulates real-world banking operations. Built as a learning project, it demonstrates the power of **Object-Oriented Programming (OOP)** in Java by separating concerns into well-defined classes.

The system features a **PIN-based login mechanism** to secure access, ensuring only authenticated users can perform transactions. Users can deposit money, withdraw funds, view their balance, and display full account details — all from a simple, interactive menu.

This project was developed as part of a **Java programming journey** to reinforce core concepts such as:
- Class design and instantiation
- Encapsulation with private fields
- Method-based interactions
- Console-driven user input using `Scanner`

---

## ✨ Features

| Feature | Description |
|---|---|
| 🔐 **Secure PIN Login** | Users must enter the correct 4-digit PIN to access the system |
| 💰 **Check Balance** | Instantly view the current account balance |
| ➕ **Deposit Money** | Add funds to your account with real-time balance update |
| ➖ **Withdraw Money** | Withdraw funds with balance validation and overdraft protection |
| 📋 **Account Details** | Display full account info: number, holder name, and balance |
| 🔄 **Menu Loop** | Continuous operation until the user chooses to exit |
| ❌ **Input Validation** | Handles invalid deposit/withdrawal amounts and incorrect PINs |

---

## 📁 Project Structure

```
Bank-Project/
│
├── 📄 BankAccount.java     # Core account model — fields, constructor, and all banking methods
├── 📄 BankApp.java         # Main entry point — handles user interaction and menu loop
├── 📦 BankAccount.class    # Compiled bytecode for BankAccount
└── 📦 BankApp.class        # Compiled bytecode for BankApp
```

---

## 🏗️ Class Design

### `BankAccount.java` — The Model Class

This class encapsulates all account data and banking logic using **private fields** (encapsulation), keeping data safe from direct external access.

```java
class BankAccount {
    private int accountNumber;        // Unique account ID
    private String accountHolderName; // Name of the account holder
    private int pin;                  // Secure PIN (private — never exposed)
    private double balance;           // Current account balance
}
```

**Methods:**

| Method | Return Type | Description |
|---|---|---|
| `BankAccount(...)` | Constructor | Initializes all account fields |
| `login(int enteredPin)` | `boolean` | Validates PIN — returns `true` on success |
| `checkBalance()` | `void` | Prints the current balance |
| `deposit(double amt)` | `void` | Adds valid amount to balance |
| `withdraw(double amount)` | `void` | Deducts amount with overdraft protection |
| `displayAccountDetails()` | `void` | Prints account number, name, and balance |

---

### `BankApp.java` — The Main Application

This is the **driver class** that creates a `BankAccount` object, handles the PIN login, and runs the menu-driven loop using `Scanner` for user input.

```java
BankAccount account = new BankAccount(1001, "Rahul", 1234, 5000.0);
```

The `switch` statement routes user choices to the appropriate banking method, keeping the flow clean and readable.

---

## ⚙️ How It Works

```
        ┌─────────────────────────────────────┐
        │      Welcome to kodnest bank!        │
        │          Enter PIN: ****             │
        └────────────────┬────────────────────┘
                         │
              ┌──────────▼──────────┐
              │   PIN Correct?       │
              └──┬───────────────┬──┘
                 │ YES           │ NO
                 ▼               ▼
        ┌────────────────┐   ┌────────────────┐
        │  Show Menu     │   │  Invalid PIN!  │
        │  1. Balance    │   │  Access Denied │
        │  2. Deposit    │   └────────────────┘
        │  3. Withdraw   │
        │  4. Details    │
        │  5. Exit       │
        └────────────────┘
               │
        ┌──────▼────────────────────────────────────┐
        │  Loop continuously until user chooses Exit │
        └────────────────────────────────────────────┘
```

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 8+** installed on your machine
- A terminal / command prompt

### Compile and Run

```bash
# Step 1: Navigate to the project directory
cd Bank-Project

# Step 2: Compile both Java files
javac BankAccount.java BankApp.java

# Step 3: Run the application
java BankApp
```

> 💡 **Default Credentials:**
> - Account Number: `1001`
> - Account Holder: `Rahul`
> - PIN: `1234`
> - Starting Balance: `₹5000.00`

---

## 🖥️ Sample Output

```
Welcome to kodnest bank!
Enter Pin
1234
Login successful!

1. Check Balance
2. Deposit
3. Withdraw
4. Display Account Details
5. Exit
Enter your choice
1
Balance : 5000.0

Enter your choice
2
Enter amount to deposit
150000
Amount Deposited Successfully
Updated Balance: 155000.0

Enter your choice
3
Enter amount to withdraw
15000
Amount Withdrawn Successfully
Updated Balance: 140000.0

Enter your choice
4
Account Number: 1001
Account Holder Name: Rahul
Remaining Balance: 140000.0

Enter your choice
5
Thank you for using our bank!
```

---

## 📚 Concepts Used

This project is built entirely with **core Java** and demonstrates the following concepts:

- ✅ **Object-Oriented Programming (OOP)** — Classes, objects, and methods
- ✅ **Encapsulation** — `private` fields with public method access
- ✅ **Constructors** — Parameterized constructor for initializing account data
- ✅ **Control Flow** — `if-else`, `switch`, `while(true)` loop
- ✅ **Scanner (I/O)** — Reading user input from the console
- ✅ **Data Types** — `int`, `double`, `String`, `boolean`
- ✅ **Method Design** — Single-responsibility methods for each banking operation
- ✅ **Input Validation** — Boundary checks for deposits, withdrawals, and PIN

---

## 👨‍💻 Author

<div align="center">

**Mohammed Sadiq**

*Java Developer | KodNest Trainee*

[![GitHub](https://img.shields.io/badge/GitHub-Sadikcserymec077-181717?style=for-the-badge&logo=github)](https://github.com/Sadikcserymec077)

---

*⭐ If you found this project helpful, please give it a star!*

</div>
