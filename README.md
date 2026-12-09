# Finova – College Club & Event Budget Management System

Finova is a Java-based financial management application designed to simplify how colleges manage club funds, event budgets, sponsor contributions, and expenses through a centralized and role-based system.

## Overview

Managing finances across multiple college clubs and event teams can become difficult without proper tracking and accountability. Finova addresses this by providing a structured system where administrators, faculty heads, and student club heads can manage financial activities according to their roles.

The application maintains separate Main Fund and Event Team wallets, records financial transactions, tracks sponsor contributions, and ensures controlled budget allocation through database-backed operations.

## Demo

- **Application Type:** Java Console Application
- **Database:** MySQL
- **Interface:** Role-based Console Menus

## Key Features

- **Role-Based Authentication:** Separate access for Central Admin, Faculty Head, and Student Club Head.
- **Club Management:** Register college clubs and manage their financial accounts.
- **Sponsor Management:** Record sponsor contributions and grants with unique transaction reference IDs.
- **Budget Allocation:** Transfer funds from the Main Fund to individual Event Team wallets.
- **Expense Management:** Process vendor payments and generate expense receipts.
- **Concurrent Processing:** Handle multiple expense claims using multithreading and a producer-consumer approach.
- **CSV Integration:** Import planned expenses and export transaction audit reports.
- **Financial Reports:** View team-wise balances and monthly spending summaries.
- **Account Security:** Manage account status and failed-login attempts.

## Tech Stack

- **Programming Language:** Java (JDK 17+)
- **Database:** MySQL 8.0+
- **Database Connectivity:** JDBC
- **Database Driver:** MySQL Connector/J
- **Programming Concepts:** Object-Oriented Programming, Multithreading, Exception Handling, Collections
- **File Handling:** CSV Import and Export

## Architecture

Finova follows a layered architecture that separates user interaction, business logic, database operations, and data management.

- **Presentation Layer:** Handles console menus, user input, and role-based navigation.
- **Service Layer:** Manages authentication, budget allocation, sponsor contributions, and expense operations.
- **DAO Layer:** Performs database operations for clubs, accounts, and transactions using JDBC.
- **Model Layer:** Represents users, clubs, accounts, roles, and transaction records.
- **Database Layer:** Stores financial information and maintains transaction consistency using MySQL.
- **Concurrency Layer:** Processes multiple expense claims using a producer-consumer model.

## Project Structure

```text
Finova/
├── src/
│   ├── main/
│   │   └── Finova.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Club.java
│   │   ├── ClubAccount.java
│   │   ├── MainClubAccount.java
│   │   ├── EventSubAccount.java
│   │   └── TransactionRecord.java
│   ├── service/
│   │   ├── FinovaService.java
│   │   ├── InMemoryLedgerStore.java
│   │   └── Spendable.java
│   ├── dao/
│   │   ├── ClubDAO.java
│   │   ├── AccountDAO.java
│   │   └── TransactionDAO.java
│   ├── database/
│   │   └── DBConnection.java
│   ├── concurrency/
│   │   ├── ExpenseClaimManager.java
│   │   ├── ExpenseClaimTask.java
│   │   ├── ClaimProducer.java
│   │   ├── ClaimQueue.java
│   │   └── BatchClaimRunner.java
│   ├── repository/
│   │   └── Repository.java
│   ├── exception/
│   │   └── Custom Exceptions
│   ├── io/
│   │   ├── CsvImporter.java
│   │   └── CsvExporter.java
│   └── util/
│       ├── InputValidator.java
│       └── ReceiptFormatter.java
├── sql/
│   └── finova_schema.sql
├── data/
│   └── planned_expenses.csv
├── lib/
│   └── mysql-connector-j-26.10.0.jar
└── README.md
```

## Core Components

| Component | Responsibility |
|---|---|
| Finova.java | Main application entry point and console menus |
| FinovaService.java | Authentication and financial business logic |
| ClubDAO.java | Club and user database operations |
| AccountDAO.java | Account creation and balance management |
| TransactionDAO.java | Financial transaction management |
| DBConnection.java | Establishes MySQL database connectivity |
| ExpenseClaimManager.java | Coordinates concurrent expense claims |
| ClaimQueue.java | Manages the expense claim processing queue |
| CsvImporter.java | Imports planned expenses from CSV files |
| CsvExporter.java | Exports transaction audit reports |
| InputValidator.java | Validates user input |
| ReceiptFormatter.java | Formats expense receipts |

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or newer)
- MySQL Server 8.0 or newer
- MySQL Workbench
- MySQL Connector/J

### Installation

1. Clone the repository:

   ```bash
   git clone <repository-url>
   cd Finova
   ```

2. Create the database:

   Open MySQL Workbench and execute the SQL script:

   ```text
   sql/finova_schema.sql
   ```

3. Configure database credentials using environment variables:

   ```powershell
   $env:FINOVA_DB_URL="jdbc:mysql://localhost:3306/finova?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
   $env:FINOVA_DB_USER="root"
   $env:FINOVA_DB_PASSWORD="YOUR_MYSQL_PASSWORD"
   ```

4. Compile the project and run the main class `main.Finova` using JDK 17 and the MySQL Connector/J library.

## Usage

1. Launch the Finova application.
2. Select the required role from the main menu.
3. Log in using the corresponding credentials.
4. Central Admin can register clubs and manage accounts.
5. Faculty Heads can create team wallets and record sponsor contributions.
6. Student Club Heads can allocate budgets, process vendor payments, and manage expenses.
7. View financial summaries and export transaction reports.

**Default Admin Credentials:**
- Username: `admin`
- Password: `admin123`

## Database

Finova uses MySQL to maintain persistent financial records.

The database includes four primary tables:

- **clubs:** Stores registered college club information.
- **users:** Maintains user details, roles, and login status.
- **club_accounts:** Stores Main Fund and Event Team wallet balances.
- **transactions:** Maintains sponsor contributions, budget transfers, and expense records.

## Security & Transaction Management

- Uses JDBC transactions to maintain consistency during financial operations.
- Implements row-level locking for critical balance updates.
- Prevents duplicate sponsor references through unique transaction IDs.
- Maintains failed-login counters and account blocking.
- Uses SHA-256 hashing for stored passwords.

## Team

- **Project Name:** Finova
- **Project Category:** Java Application / Financial Management System