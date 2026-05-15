# Train Ticket Booking App

A Java based application for booking and managing train tickets. Built with Java 21 and Maven, this project demonstrates core object oriented programming concepts as well as advance Java features. It also showcase practical features like secure user authentication and JSON based data handling.

---

## Overview

The Train Ticket Booking App is a command line interface (CLI) application that allows users to register, log in, search for trains, and book tickets, all from the terminal. It is designed as a learning/portfolio project showcasing clean Java architecture without a web framework.

---

## Tech Stack

| Technology | Purpose |
|---|---|
| **Java 21** | Core programming language |
| **Maven** | Build and dependency management |
| **Jackson Databind** | JSON serialization/deserialization |
| **jBCrypt** | Secure password hashing |

---

## Project Structure

```
TrainTicketBookingApp/
├── src/
│   └── main/
│       └── java/
│           └── ticketbooking/     # All application source files
├── pom.xml                        # Maven build configuration
└── .gitignore
```

---

## Features

- **User Registration & Login** — Passwords are securely hashed using jBCrypt before storage
- **Train Search** — Look up available trains between stations
- **Ticket Booking** — Select a train and book a seat
- **JSON Data Storage** — Application data is read/written using Jackson Databind
- **Console Interface** — Fully interactive menu driven CLI

---

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.x

### Run the Application

```bash
# Clone the repository
git clone https://github.com/nakhat-parveen/TrainTicketBookingApp.git
cd TrainTicketBookingApp

# Build the project
mvn compile

# Run the application
mvn exec:java -Dexec.mainClass="ticketbooking.Main"
```

---

## Security

User passwords are never stored in plain text. The app uses [jBCrypt](https://www.mindrot.org/projects/jBCrypt/) to hash passwords before saving, and verifies them securely at login.

---

## Dependencies

```xml
<!-- JSON processing -->
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.2</version>
</dependency>

<!-- Password hashing -->
<dependency>
    <groupId>org.mindrot</groupId>
    <artifactId>jbcrypt</artifactId>
    <version>0.4</version>
</dependency>
```

---

## Author

**Nakhat Parveen** — [GitHub Profile](https://github.com/nakhat-parveen)

---

## License

This project is open source and available for learning and personal use.
