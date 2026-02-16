# Java API Webservice Automation (Based ONLY on Assessment PDF)

## Tech Stack
- Java 1.8.0_302
- Maven
- RestAssured
- Cucumber (BDD)
- JUnit 4

## Scenarios Covered
1. Verify item can be created (POST)
2. Ability to return an item (GET by ID)
3. Ability to list multiple items (GET all)
4. Negative scenario - invalid object id

## How to Run
mvn clean test

Report:
target/cucumber-report.html
