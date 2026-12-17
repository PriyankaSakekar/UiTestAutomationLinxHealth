# DemoQA UI Test Automation Framework

## Project Overview

This framework automates the DemoQA Student Registration Form using Selenium WebDriver, Java, TestNG and Maven. It follows the Page Object Model (POM) design pattern and uses JSON-based data-driven testing.

**Application URL:** https://demoqa.com/automation-practice-form

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 (LTS) | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Jackson | JSON data processing |
| Log4j2 | Execution logging |
| Extent Reports | HTML reporting |
| IntelliJ IDEA | Development environment |

## Prerequisites

- Java JDK 21 (Eclipse Temurin recommended)
- Apache Maven
- Google Chrome
- IntelliJ IDEA (optional for command-line execution)
- Internet access for the application and dependency downloads
- Compatible ChromeDriver or Selenium Manager configuration, depending on DriverFactory

Verify the installations:

```bash
java -version
mvn -version
```

Ensure Maven uses Java 21.

## Project Structure

Key files and directories:

```text
SeleniumSaucelab/
├── src/
│   ├── main/java/com/demosite/framework/
│   │   ├── config/CapabilityLoader.java
│   │   ├── core/DriverFactory.java
│   │   ├── pages/StudentRegistrationFormPage.java
│   │   └── utils/
│   │       ├── BasePage.java
│   │       ├── JsonDataReader.java
│   │       ├── ScreenshotUtils.java
│   │       └── ExtentReportManager.java
│   └── test/
│       ├── java/com/example/tests/QaDemoTest.java
│       └── resources/
│           ├── DesiredCapabilities/
│           │   ├── Chrome.json
│           ├── TestData/
│           │   ├── TC1_TestDataPositiveCase.json
│           │   ├── TC2_TestDataNegativeCase.json
│           │   ├── TC1_Image.jpg
│           │   └── TC2_Image.jpg
│           ├── config.properties
│           ├── log4j2.xml
│           └── testng.xml
├── logs/
├── reports/
│   ├── screenshots/
│   └── AutomationReport.html
├── pom.xml
└── README.md
```

## Setup Instructions

1. Download and extract the project ZIP file.
2. Open the project folder containing `pom.xml` in IntelliJ IDEA.
3. Navigate to **File > Project Structure > Project** and select Java 21 as the Project SDK.
4. In IntelliJ Maven settings, configure the importer and runner to use Java 21.
5. Reload the Maven project to download dependencies, or run the following from the project root:

```bash
mvn clean test-compile
```

6. Review the browser configuration files under `src/test/resources/DesiredCapabilities/` and the selected configuration in `testng.xml`. Ensure the browser and driver configuration are suitable for the execution machine.
7. Review the JSON test datasets under `src/test/resources/TestData/`.

## Test Data Configuration

The framework reads test data using TestNG DataProviders and JsonDataReader. Update the existing JSON datasets to change input values without modifying test methods.

Example fields for the positive dataset (merge into the existing JSON object):

```json
{
  "dob": "15 Jul 1995",
  "picture": "src/test/resources/TestData/TC1_Image.jpg"
}
```

The date picker uses the date from JSON to select the year, month and day. The picture upload uses Selenium sendKeys with an absolute path derived from the relative file path. Run from the project root so relative paths resolve correctly.

## Test Scenarios

| Test case | Description | Expected result |
|---|---|---|
| TC1 - Positive registration | Enter valid student details, select date, subject, hobby, state and city, upload picture and submit | Success modal appears and submitted values match expected data |
| TC2 - Negative registration | Enter registration details without selecting gender | Gender options are highlighted in red and the success modal is not displayed |

A negative test passes when the expected validation behavior is observed. The current negative scenario specifically covers missing gender; additional invalid-field scenarios require corresponding assertions.

## Execution Instructions

### Option 1: IntelliJ IDEA

1. Open `src/test/resources/testng.xml`.
2. Right-click the file and select **Run 'testng.xml'**.
3. Review the TestNG results in the Run console.

### Option 2: Maven

Open a terminal in the project root and execute:

```bash
mvn clean test
```

The Maven Surefire plugin should be configured in `pom.xml` to execute `src/test/resources/testng.xml`. Confirm that the suite includes `com.example.tests.QaDemoTest`.

## Reports and Logs

### Extent HTML Report

After execution, open:

```text
reports/AutomationReport.html
```

On macOS:

```bash
open -a "Google Chrome" reports/AutomationReport.html
```

On Windows (Command Prompt):

```cmd
start "" "reports\AutomationReport.html"
```

The report records test names, execution status, timestamps, duration, recorded steps, assertion failures and embedded failure screenshots when available. TestNG results are mapped to Extent status using ITestResult, and extent.flush() writes the report.

### Screenshots on Failure

Failure screenshots are saved under `reports/screenshots/` and embedded in the HTML report when the browser is active and screenshot capture succeeds. Screenshots are captured before browser termination.

### Execution Logs

Log4j2 provides readable execution logs in the console and configured `logs/` directory.

## Framework Design

- Page Object Model for reusable locators and page actions.
- JSON DataProviders for external test data.
- Centralized WebDriver and browser configuration management.
- Explicit waits for dynamic elements.
- TestNG assertions for positive and negative validations.
- Extent reporting and failure screenshot utilities.
- Sequential test execution with browser cleanup after the class, assuming class-level driver initialization.


## Author

Priyanka Sakekar — QA Automation Engineer
