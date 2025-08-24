# Allure Reporting Setup

This project has been configured to produce Allure results from Cucumber JUnit runs.

## How to run and view the report

```bash
mvn clean test
# Option A: Serve the report (requires Allure commandline installed)
mvn allure:serve
# Option B: Generate static report into target/site/allure-maven
mvn allure:report
```

The Cucumber runners have `io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm` enabled.
Test results are written to `target/allure-results`.
