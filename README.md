# 🧪 04 TESTING
📚 Description

✏️ In this repository, I present a set of exercises designed to put fundamental Java testing knowledge into practice.
The main tools used are JUnit 5, AssertJ, and the Test-Driven Development (TDD) methodology.

The project is structured in two levels:

Level 1 focuses on basic unit testing using JUnit 5

Level 2 introduces AssertJ to write more expressive and readable assertions

Each exercise is implemented following good testing practices, with a clear separation between production code and test code.

🛠 Technologies Used
<img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" alt="Java 21"/> <img src="https://img.shields.io/badge/JUnit-5-green?logo=junit5&logoColor=white" alt="JUnit 5"/> <img src="https://img.shields.io/badge/AssertJ-Fluent%20Assertions-blue" alt="AssertJ"/> <img src="https://img.shields.io/badge/Maven-Build%20Tool-orange?logo=apachemaven&logoColor=white" alt="Maven"/> <img src="https://img.shields.io/badge/GitHub-Profile-black?logo=github" alt="GitHub"/> <img src="https://img.shields.io/badge/Git%20Bash-Terminal-green?logo=git&logoColor=white" alt="Git Bash"/> </p>

Java 21 – core programming language

JUnit 5 – unit testing framework

AssertJ – fluent and expressive assertions

Maven – dependency management and build tool

Git & GitHub – version control and repository hosting

## 📁 Project Structure

The project follows the standard Maven directory layout:

```text
src
├── main
│   └── java
│       └── com.testing04
│           ├── level01aLibrary
│           ├── level01bParameters
│           ├── level01cExceptions
│           └── level01bParameters
│               └── IdCardCalculator.java
│
└── test
    └── java
        └── com.testing04
            ├── level01aLibraryTest
            ├── level01bParametersTest
            ├── level01cExceptionsTest
            └── level02AssertJ
                ├── IntegerAssertionsTest.java
                ├── ReferenceAssertionsTest.java
                ├── ArrayAssertionsTest.java
                ├── ListAssertionsTests.java
                ├── MapAssertionsTest.java
                └── OptionalAssertionsTest.java```text

src/main/java contains the production code

src/test/java contains the unit tests

Each level has its own package to keep concerns separated and readable
🧪 Exercises Overview
🔹 Level 1 – JUnit 5

Basic unit tests

Parameterized tests

Exception handling tests

🔹 Level 2 – AssertJ

Integer value assertions

Object reference assertions

Array equality assertions

List content and order assertions

Map key assertions

Exception assertions

Optional assertions

All tests are written using JUnit 5 + AssertJ, following clean and readable assertion styles.
⚙️ Installation & Execution

To set up the project locally:

Clone the repository
git clone https://github.com/anaruth-hub/SP1-04Testing.git
cd SP1-04Testing
mvn test
Or run individual tests directly from your IDE (IntelliJ IDEA recommended).

✅ Best Practices Applied

Clear separation between production code and test code

Descriptive test method names

Use of fluent assertions with AssertJ

Incremental commits per exercise

Clean project structure following Maven conventions

👩‍💻 Author

Ana Ruth
Backend Java Developer in training
Focused on clean code, testing, and continuous improvement