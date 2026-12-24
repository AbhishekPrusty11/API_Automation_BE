# Banking API Automation Framework

## 1. Project Overview

This project is a Java-based API Automation Framework developed using Rest Assured, TestNG, and Maven.

The framework is designed to automate REST API testing for banking-related functionalities, including customer management, account management, and authentication.

It follows a modular and reusable approach to make API test automation easier to maintain and extend.

## 2. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Rest Assured | API automation |
| TestNG | Test execution and assertions |
| Maven | Dependency management |
| Jackson | JSON serialization and deserialization |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

## 3. Framework Architecture

```text
Banking_API_Automation
│
├── src/main/java
│   ├── Accounts
│   │   ├── accountServices
│   │   ├── pojos
│   │   └── payloads
│   │
│   ├── Authentication
│   │   ├── loginData
│   │   └── pojos
│   │
│   ├── Customers
│   │   ├── services
│   │   └── pojo
│   │
│   ├── Routes
│   │   └── endPoints.java
│   │
│   └── Utils
│
├── src/test/java
│   └── TestScripts
│
├── .env
├── .gitignore
├── pom.xml
└── README.md
```

## 4. API Test Coverage

The framework covers the following modules:

### Customer Management
- Create customer
- Validate customer creation response

### Account Management
- Create primary account
- Create secondary account
- Retrieve customer accounts
- Get account details
- Rename secondary account
- Delete secondary account

### Authentication
- Login API
- Validate authentication response

## 5. Framework Features

- Reusable request specifications
- Centralized API endpoint management
- POJO-based request and response handling
- JSON serialization and deserialization using Jackson
- TestNG-based test execution
- Environment-based configuration
- Centralized test data management
- Modular and maintainable framework architecture

## 6. Prerequisites

Install the following before executing the project:

- Java JDK 21 or above
- Eclipse IDE
- Maven
- Git

## 7. Configuration

Create a `.env` file in the project root and configure your environment variables.

Example:

```properties
BASE_URL=https://your-api-url.com
ACCESS_TOKEN=your_access_token
API_USERNAME=your_username
API_PASSWORD=your_password
```

**Note:** Do not commit `.env` or actual credentials to GitHub. Use `.env.example` with placeholder values for other developers.

## 8. How to Execute Tests

1. Clone the repository:

```bash
git clone https://github.com/AbhishekPrusty11/API_Automation_BE.git
```

2. Import the project into Eclipse as an existing Maven project.

3. Configure the required environment variables in `.env`.

4. Update Maven dependencies:

```bash
mvn clean install
```

5. Execute the TestNG test classes from Eclipse or run:

```bash
mvn test
```

Check your TestNG/Maven configuration to ensure the intended test classes are included in the execution.

## 9. Repository

GitHub: https://github.com/AbhishekPrusty11/API_Automation_BE

## 10. Author

Developed as a Banking API Automation Framework using Java, Rest Assured, TestNG, and Maven.
