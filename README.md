<div align="center">

# 💰 FINOVA

### College Club & Event Budget Management System

**Smart Fund Management. Transparent Spending. Better Accountability.**

A Java-based financial management system that simplifies how colleges manage club funds, sponsor contributions, event budgets, and expenses through a centralized, role-based platform.

<br>

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-Database%20Connectivity-blue?style=for-the-badge)
![Application](https://img.shields.io/badge/Application-Console%20Based-7B68EE?style=for-the-badge)

<br>

</div>

---

## 📌 Overview

Managing finances across multiple college clubs, events, and student teams can become complicated without a proper tracking system.

**Finova** provides a centralized solution where financial activities are managed through three levels of access:

- **Central Admin:** Manages college clubs, users, and central accounts.
- **Faculty Head:** Oversees club finances, team wallets, and sponsor contributions.
- **Student Club Head:** Handles budget allocation, vendor payments, and event expenses.

The application maintains separate Main Fund and Event Team wallets, records financial transactions, tracks sponsor contributions, and ensures controlled budget allocation through database-backed operations.

## ✨ Key Features

| Feature | Description |
|---|---|
| 🔐 Role-Based Authentication | Separate login and access for Central Admin, Faculty Head, and Student Club Head. |
| 🏛️ Club Management | Register and manage college clubs and their financial accounts. |
| 🤝 Sponsor Management | Record sponsor contributions with unique transaction reference IDs. |
| 💸 Budget Allocation | Transfer funds from the Main Fund to individual Event Team wallets. |
| 🧾 Expense Management | Process vendor payments and generate expense receipts. |
| ⚡ Multithreaded Processing | Handle multiple expense claims using a Producer–Consumer approach. |
| 📂 CSV Integration | Import planned expenses and export transaction audit reports. |
| 📊 Financial Reports | View team-wise balances and monthly spending summaries. |
| 🔒 Account Security | Track failed login attempts and manage account status. |
| 💾 Database Transactions | Maintain financial consistency through JDBC transactions and row-level locking. |

## 👥 User Roles & Responsibilities

Finova follows a three-tier hierarchy to ensure controlled access to financial operations.

| Role | Responsibilities |
|---|---|
| Central Admin | Register clubs, manage users, and oversee central accounts. |
| Faculty Head | Manage club finances, create team wallets, and record sponsor contributions. |
| Student Club Head | Allocate budgets, process vendor payments, and manage event expenses. |

## 🛠️ Tech Stack

<div align="center">

| Technology | Purpose |
|:---:|---|
| ☕ Java (JDK 17+) | Core application development |
| 🐬 MySQL 8.0+ | Relational database |
| 🔌 JDBC | Database connectivity |
| 📦 MySQL Connector/J | MySQL JDBC driver |
| 📄 CSV | Data import and export |
| 🧵 Java Multithreading | Concurrent expense claim processing |

</div>

### Core Java Concepts Used

- Object-Oriented Programming (OOP)
- Classes, Objects, Inheritance, and Abstraction
- Interfaces and Polymorphism
- Collections Framework
- Exception Handling and Custom Exceptions
- Multithreading and Synchronization
- Producer–Consumer Problem
- File Handling

## 🏗️ System Architecture

Finova follows a layered architecture to separate user interaction, business logic, database operations, and data management.

```text
              USER
                |
                ▼
       PRESENTATION LAYER
       (Console Menus & Login)
                |
                ▼
          SERVICE LAYER
      (Business Logic & Validation)
                |
          ┌─────┴─────┐
          ▼           ▼
       DAO LAYER   CONCURRENCY
      (JDBC CRUD)  (Expense Claims)
          |           |
          ▼           ▼
          MYSQL DATABASE
                |
                ▼
          FILE HANDLING
          (CSV Import/Export)
```

### Architecture Components

| Layer | Responsibility |
|---|---|
| Presentation | Handles console menus, user input, and role-based navigation. |
| Service | Manages authentication, budget allocation, sponsor contributions, and expenses. |
| DAO | Performs database operations using JDBC. |
| Model | Represents users, clubs, accounts, roles, and transactions. |
| Database | Stores financial records using MySQL. |
| Concurrency | Processes multiple expense claims using a Producer–Consumer model. |

## ⚡ Multithreading – Producer–Consumer Implementation

One of Finova's important implementations is concurrent expense claim processing.

Instead of processing every expense claim independently in a sequential manner, Finova uses a Producer–Consumer approach.

- **Producer:** Submits expense claims to the processing queue.
- **Queue:** Temporarily stores pending expense claims.
- **Consumer:** Retrieves and processes claims.
- **Synchronization:** Helps coordinate access to shared resources.

This demonstrates practical usage of Java multithreading, thread coordination, and synchronized operations.

## 🗄️ Database Design

Finova uses MySQL for persistent storage of financial information.

### Primary Database Tables

| Table | Purpose |
|---|---|
| `clubs` | Stores registered college club information. |
| `users` | Maintains user details, roles, and login status. |
| `club_accounts` | Stores Main Fund and Event Team wallet balances. |
| `transactions` | Maintains sponsor contributions, budget transfers, and expense records. |

### Transaction Management & Security

- JDBC transactions for maintaining consistency during financial operations.
- Row-level locking for critical balance updates.
- Unique transaction references to prevent duplicate sponsor entries.
- Failed-login tracking and account blocking.
- SHA-256 hashing for stored passwords.

## 📂 Project Structure

```text
Finova/
│
├── src/
│   ├── main/
│   │   └── Finova.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   ├── Club.java
│   │   ├── ClubAccount.java
│   │   ├── MainClubAccount.java
│   │   ├── EventSubAccount.java
│   │   └── TransactionRecord.java
│   │
│   ├── service/
│   │   ├── FinovaService.java
│   │   ├── InMemoryLedgerStore.java
│   │   └── Spendable.java
│   │
│   ├── dao/
│   │   ├── ClubDAO.java
│   │   ├── AccountDAO.java
│   │   └── TransactionDAO.java
│   │
│   ├── database/
│   │   └── DBConnection.java
│   │
│   ├── concurrency/
│   │   ├── ExpenseClaimManager.java
│   │   ├── ExpenseClaimTask.java
│   │   ├── ClaimProducer.java
│   │   ├── ClaimQueue.java
│   │   └── BatchClaimRunner.java
│   │
│   ├── repository/
│   │   └── Repository.java
│   │
│   ├── exception/
│   │   └── Custom Exceptions
│   │
│   ├── io/
│   │   ├── CsvImporter.java
│   │   └── CsvExporter.java
│   │
│   └── util/
│       ├── InputValidator.java
│       └── ReceiptFormatter.java
│
├── sql/
│   └── finova_schema.sql
│
├── data/
│   └── planned_expenses.csv
│
├── lib/
│   └── mysql-connector-j.jar
│
├── config.properties
└── README.md
```

## 🚀 Getting Started

Follow these steps to run Finova locally.

### 1. Prerequisites

Make sure you have installed:

- Java Development Kit (JDK 17 or newer)
- MySQL Server 8.0 or newer
- MySQL Workbench
- MySQL Connector/J
- Git

### 2. Clone the Repository

```bash
git clone https://github.com/Janhavi-Pandey/Finova.git
cd Finova
```

### 3. Set Up the Database

1. Open MySQL Workbench.
2. Connect to your local MySQL server.
3. Open the SQL script:

```text
sql/finova_schema.sql
```

4. Execute the script to create the required database and tables.

### 4. Configure Database Credentials

Set your database connection details using environment variables.

**Windows PowerShell:**

```powershell
$env:FINOVA_DB_URL="jdbc:mysql://localhost:3306/finova?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"

$env:FINOVA_DB_USER="root"

$env:FINOVA_DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

Replace the password with your local MySQL password.

### 5. Run the Application

Open the project in your preferred Java IDE.

- Ensure JDK 17 or newer is configured.
- Add the MySQL Connector/J JAR from the `lib` folder to the project classpath.
- Configure the database connection.
- Run the main class:

```text
main.Finova
```

## 🖥️ Application Workflow

1. Launch the Finova application.
2. Select the required role from the main menu.
3. Log in using the corresponding credentials.
4. Access the operations available to that role.
5. Manage club funds, sponsor contributions, and event budgets.
6. Process expense claims and vendor payments.
7. View financial summaries and export transaction reports.

## 🎯 Project Objectives

- Simplify financial management across college clubs.
- Improve transparency in sponsor contributions and fund allocation.
- Maintain accurate records of transactions and expenses.
- Demonstrate practical implementation of Java OOP, JDBC, and multithreading.
- Ensure controlled access through role-based authentication.

## 🔮 Future Enhancements

- Web-based dashboard for financial monitoring.
- Graphical representation of club-wise expenses.
- Automated budget alerts and notifications.
- Advanced financial analytics and reporting.
- Enhanced password security using modern password-hashing algorithms.

## 👩‍💻 Project Information

| Detail | Information |
|---|---|
| Project Name | Finova |
| Category | Java Application / Financial Management System |
| Language | Java |
| Database | MySQL |
| Interface | Console-Based |
| Repository | [Janhavi-Pandey/Finova](https://github.com/Janhavi-Pandey/Finova) |

---

<div align="center">

### 💙 Built to make college finance management simpler and more transparent.

**FINOVA — Manage Funds. Track Expenses. Stay Accountable.**

</div>
