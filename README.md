# Library Management System

A Java-based Library Management System developed as a capstone project. The application manages library items, members, borrowing operations, returns, overdue loans, and fines through a command-line interface.

The project demonstrates core Object-Oriented Programming concepts in Java, including **abstraction, inheritance, interfaces, encapsulation, polymorphism, and exception handling**.

## Features

- Add books, magazines, and reference books.
- Register students, staff, and faculty members.
- Borrow and return library items.
- Enforce borrowing limits based on member type.
- Calculate due dates and overdue fines.
- Advance simulated library time.
- Search items by title.
- View current loans of a member.
- Generate overdue loan reports.
- Display complete library inventory.
- Handle errors using custom exceptions.

## Tech Stack

- **Language:** Java
- **Interface:** Command-Line Interface (CLI)
- **Data Structures:** HashMap, ArrayList, List
- **Input Processing:** Java Scanner

## Project Structure

```text
Library-Management-System/
│
├── Book.java
├── Borrowable.java
├── Exception.java
├── Faculty.java
├── Library.java
├── LibraryItem.java
├── Loan.java
├── Magazine.java
├── Main.java
├── Member.java
├── ReferenceBook.java
├── Staff.java
├── Student.java
│
├── BC2025038_UML.pdf
├── README.md
└── .gitignore
```

## Object-Oriented Design

The system is organized around three main concepts: library items, members, and loans.

### 1. Library Items

An abstract class `LibraryItem` provides the common properties and behaviour of library items.

| Class | Description | Borrowable | Fine per day |
|---|---|---|---|
| Book | Stores ID, title, and author | Yes | ₹2 |
| Magazine | Stores ID, title, and issue | Yes | ₹1 |
| ReferenceBook | Stores ID, title, and author | No | — |

`Book` and `Magazine` implement the `Borrowable` interface, while all three item types extend `LibraryItem`.

### 2. Members

An abstract class `Member` defines the common properties and borrowing rules for library members.

| Member Type | Maximum Items | Loan Period |
|---|---:|---:|
| Student | 3 | 14 days |
| Staff | 4 | 21 days |
| Faculty | 5 | 30 days |

Each member type provides its own borrowing limit and loan period.

### 3. Loan

The `Loan` class represents the relationship between a member and a borrowed item.

It stores:
- The borrowed library item.
- The member who borrowed it.
- The borrowing day.
- The due day.

The due date is calculated as:

```text
Due Day = Borrow Day + Member Loan Period
```

The fine is calculated as:

```text
Fine = Days Late × Item Fine Rate
```

No fine is charged if the item is returned on or before its due day.

### 4. Library

The `Library` class coordinates the main operations of the system.

It maintains:
- A `Map<String, LibraryItem>` for library items.
- A `Map<String, Member>` for registered members.
- A `List<Loan>` for active loans.
- An integer representing the current simulated day.

## Business Rules

1. An item can be borrowed by only one member at a time.
2. Reference books cannot be borrowed.
3. A member cannot exceed their maximum borrowing limit.
4. Each member type has a different loan period.
5. Fine rates depend on the type of borrowed item.
6. The library starts on day `0`.
7. Time advances only through the `ADVANCE` command.
8. The system does not use the computer's system clock.

## Supported Commands

Commands use the pipe (`|`) character to separate fields.

| Command | Description |
|---|---|
| `ADD_BOOK` | Adds a book |
| `ADD_MAGAZINE` | Adds a magazine |
| `ADD_REFERENCE` | Adds a reference book |
| `ADD_MEMBER` | Registers a member |
| `BORROW` | Borrows an item |
| `RETURN` | Returns an item and calculates its fine |
| `ADVANCE` | Advances simulated time |
| `SEARCH` | Searches items by title |
| `LOANS` | Displays a member's current loans |
| `OVERDUE` | Displays all overdue loans |
| `INVENTORY` | Displays all library items and their status |

### Command Syntax

```text
ADD_BOOK|id|title|author
ADD_MAGAZINE|id|title|issue
ADD_REFERENCE|id|title|author
ADD_MEMBER|id|name|type

BORROW|memberId|itemId
RETURN|itemId
ADVANCE|days

SEARCH|text
LOANS|memberId
OVERDUE
INVENTORY
```

Member types must be `STUDENT`, `STAFF`, or `FACULTY`.

## Output Format

Successful operations and reports follow the formats specified in the project requirements.

| Operation | Example Output |
|---|---|
| Add operation | `OK` |
| Borrow | `OK due on day 14` |
| Return | `OK fine 0` |
| Advance | `OK today is day 10` |

Report formats:

- **SEARCH:** `itemId|TYPE|title`
- **LOANS:** `itemId|title|dueDay`
- **OVERDUE:** `itemId|memberId|daysLate|fine`
- **INVENTORY:** `itemId|TYPE|status`

Inventory statuses:
- `AVAILABLE`
- `ON_LOAN|memberId`
- `NOT_BORROWABLE`

Reports are sorted according to the specified project requirements. If a report has no matching records, the output is `NONE`.

## Exception Handling

The application uses custom exceptions to handle invalid operations.

| Exception | Purpose |
|---|---|
| `ItemNotFoundException` | Requested item does not exist |
| `MemberNotFoundException` | Requested member does not exist |
| `ItemNotAvailableException` | Item is already borrowed or cannot be borrowed |
| `BorrowLimitExceededException` | Member has reached their borrowing limit |
| `ItemNotOnLoanException` | Attempt to return an item that is not currently borrowed |

Exceptions are thrown where the relevant rule is checked and caught centrally in the command loop.

Errors are displayed in the following format:

```text
ERROR <message>
```

The application continues processing subsequent commands after an error.

## How to Compile and Run

### Prerequisites

- Java Development Kit (JDK)
- Visual Studio Code or another Java-compatible editor
- Terminal or command prompt

### 1. Clone the Repository

```bash
git clone https://github.com/harsh-1507/Library-Management-System.git
```

```bash
cd Library-Management-System
```

### 2. Compile the Project

The Java source files are currently located in the project root directory.

```bash
javac -d out *.java
```

### 3. Run the Application

```bash
java -cp out Main
```

The application will wait for commands through standard input.

### 4. Exit

Press `Ctrl + C` to stop the application.

## Sample Execution

### Input

```text
ADD_BOOK|B1|Introduction to Algorithms|Cormen
ADD_MEMBER|S1|Ananya Rao|STUDENT
BORROW|S1|B1
INVENTORY
ADVANCE|20
OVERDUE
RETURN|B1
INVENTORY
```

### Output

```text
OK
OK
OK due on day 14
B1|BOOK|ON_LOAN|S1
OK today is day 20
B1|S1|6|12
OK fine 12
B1|BOOK|AVAILABLE
```

## Project Objectives

This project aims to apply object-oriented programming principles to a practical library management scenario. It also provides experience with Java collections, custom exception handling, command parsing, sorting, and managing relationships between objects.

---

Made by : Harsh Lotiya