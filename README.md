# TestingDemo - Java Testing Frameworks

## Overview

TestingDemo is a Java Maven project demonstrating three major levels of software testing:

- ✅ Unit Testing using JUnit 5
- ✅ Integration Testing using TestNG
- ✅ End-to-End Testing using Selenium WebDriver

This project was developed to understand and implement software testing practices in Java.

---

## Technologies Used

- Java 17
- Apache Maven
- JUnit 5
- TestNG
- Selenium WebDriver
- Google Chrome
- VS Code

---

## Project Structure

```
TestingDemo
│── pom.xml
│── testng.xml
│── README.md
│
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── example
    │               ├── Calculator.java
    │               ├── UserService.java
    │               └── OrderService.java
    │
    └── test
        └── java
            └── com
                └── example
                    ├── CalculatorTest.java
                    ├── OrderServiceTest.java
                    └── SeleniumTest.java
```

---

## Features

### Unit Testing (JUnit 5)

Tests implemented for:

- Addition
- Subtraction
- Multiplication
- Division
- Divide by Zero Exception

---

### Integration Testing (TestNG)

Integration testing between:

- UserService
- OrderService

Verifies that services communicate correctly.

---

### End-to-End Testing (Selenium)

Automates a complete browser workflow:

- Launch Chrome
- Open Google
- Search for "JUnit Tutorial"
- Verify execution
- Close browser

---

## Installation

Clone the repository:

```bash
git clone https://github.com/Ovais-Maker/TestingDemo.git
```

Go to the project directory:

```bash
cd TestingDemo
```

Install dependencies:

```bash
mvn clean install
```

---

## Running Unit Tests

```bash
mvn test
```

---

## Running Integration Tests

Run the TestNG suite:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

---

## Running Selenium Test

Run:

```
SeleniumTest.java
```

Chrome will automatically:

- Open Google
- Perform a search
- Close the browser

---

## Sample Output

```
Tests run: 5
Failures: 0
Errors: 0

BUILD SUCCESS
```

---

## Learning Outcomes

This project demonstrates:

- Java testing fundamentals
- Unit Testing
- Integration Testing
- End-to-End Testing
- Maven project management
- Selenium browser automation
- Git and GitHub version control

---

## Author

OVAIS SALAHUDDIN PATEL
**Ovais Patel**

GitHub: https://github.com/Ovais-Maker
