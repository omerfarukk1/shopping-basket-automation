# Shopping Basket Automation Framework

This project is a **Java + Maven + Cucumber + Selenium** automation framework with integrated **Allure reporting**.

## 📂 Project Structure
```
ShoppingBasket 7/
 ├── pom.xml                 # Maven build configuration (dependencies & plugins)
 ├── src/test/java/com/project
 │    ├── runners/           # Cucumber test runners
 │    ├── stepDefinitions/   # Step definitions (test logic)
 │    ├── pages/             # Page Object classes
 │    ├── utilities/         # Utility classes (Driver, ConfigReader, BrowserUtils)
 │    └── unit/              # JUnit-based unit tests (CheckoutTest)
 └── src/test/resources/features/  # Cucumber feature files
```

## 🚀 Features
- **Cucumber BDD** with feature files written in Gherkin.
- **Selenium WebDriver** for UI test automation.
- **Page Object Model (POM)** structure.
- **JUnit 4** as test runner.
- **Allure Reporting** for rich, interactive test reports.
- **Reusable Utilities** (Driver management, configuration reader, browser helpers).
- **Unit Testing** example with CheckoutTest.

## 🛠 Dependencies
Key dependencies defined in `pom.xml`:
- `io.cucumber:cucumber-java`
- `io.cucumber:cucumber-junit`
- `org.seleniumhq.selenium:selenium-java`
- `io.qameta.allure:allure-cucumberX-jvm` (5 or 7, depending on your Cucumber version)
- `junit:junit` (for unit tests)

## ▶️ How to Run Tests

Run **all tests** (unit + Cucumber):
```bash
mvn clean test
```

Run only **Cucumber runner** (if Surefire is not configured to detect it):
```bash
mvn -Dtest=com.project.runners.CukesRunner test
```

Run only **unit tests**:
```bash
mvn -Dtest=com.project.unit.CheckoutTest test
```

## 📊 Allure Reporting

After executing tests, results are saved into:
```
target/allure-results
```

Generate and open Allure report:
```bash
mvn allure:serve
```

Generate static HTML report:
```bash
mvn allure:report
# Report will be in target/site/allure-maven-plugin
```

## ⚙️ Rerun Failed Tests
- Failures are logged into `target/rerun.txt`.
- `FailedRunner.java` can be used to rerun only failed scenarios (enable after a failing run).

## ✅ Best Practices Implemented
- Page Object Model (POM)
- Hooks for setup/teardown (screenshots on failure)
- Parameterized browser execution (configurable via `Driver` utility)
- Allure attachments for screenshots and step logging

---
📌 This framework can be extended with:
- CI/CD integration (Jenkins, GitHub Actions)
- Cross-browser testing (Chrome, Firefox, Edge)
- Parallel execution (via Surefire or TestNG)
