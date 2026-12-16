# JPetStore Selenium Automation Framework

## Project Overview

JPetStore Selenium Automation Framework is an end-to-end web application test automation project developed using Java, Selenium WebDriver, TestNG, Maven and Page Object Model (POM).

The framework is designed to automate critical user workflows, improve test reusability, support data-driven execution, and generate detailed test execution reports.

It also incorporates Quartz Scheduler to execute automated test suites at predefined times using cron-based scheduling.

## Technology Stack

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build Management:** Apache Maven
- **Design Pattern:** Page Object Model (POM)
- **Test Data Management:** Apache POI (Excel)
- **Logging:** Log4j2
- **Reporting:** Extent Reports
- **Test Execution:** Maven Surefire Plugin
- **Scheduling:** Quartz Scheduler
- **Browser Automation:** ChromeDriver and EdgeDriver
- **Version Control:** Git and GitHub
- **IDE:** Eclipse

## Key Features

- End-to-end web application test automation.
- Page Object Model-based framework architecture.
- Data-driven testing using Excel and Apache POI.
- Reusable page classes and automation utilities.
- Cross-browser test execution.
- Parallel test execution with TestNG configuration.
- Centralized logging using Log4j2.
- HTML test reporting using Extent Reports.
- Maven-based test execution and dependency management.
- Automated test scheduling using Quartz Scheduler.
- Cron-based daily and recurring test execution.
- ProcessBuilder integration for automated Maven execution.
- Test execution status validation using process exit codes.

## Automated Test Scenarios

- User Registration
- User Login
- Data-Driven Login Testing
- Product Browsing
- Shopping Cart Operations
- Order Placement

*Only scenarios implemented in the project should be included in the final list.*

## Quartz Scheduler Implementation

The project includes a Java-based Quartz scheduling mechanism with two primary classes:

**QuartzScheduler.java**
- Initializes the Quartz scheduler.
- Defines JobDetail and Trigger.
- Configures cron-based execution.
- Supports timezone-specific scheduling.

**TestExecutionJob.java**
- Implements the Quartz Job interface.
- Executes Maven commands using Java ProcessBuilder.
- Launches the TestNG automation suite.
- Captures the Maven process exit code.
- Prevents overlapping execution of the same Quartz job definition.

### Execution Workflow

Quartz Scheduler → TestExecutionJob → ProcessBuilder → Maven → Surefire → TestNG → Selenium WebDriver → Test Execution Reports.

## Project Structure

```text
JpetStoreDemo/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── scheduler/
│       │   │   ├── QuartzScheduler.java
│       │   │   └── TestExecutionJob.java
│       │   │
│       │   ├── pageObjects/
│       │   ├── testCases/
│       │   └── Utilies/
│       │
│       └── resources/
│           ├── config.properties
│           └── testdata/
│
├── testng.xml
├── pom.xml
└── README.md
```

## Execution Instructions

### Prerequisites

- Java JDK
- Apache Maven
- Eclipse IDE (optional)
- Google Chrome or Microsoft Edge
- Git

### Run the Automation Suite

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd JPetStore-Selenium-Automation-Framework
```

Execute the test suite:

```bash
mvn clean test
```

### Run the Quartz Scheduler

1. Open the project in Eclipse.
2. Navigate to `scheduler/QuartzScheduler.java`.
3. Run it as a Java Application.
4. Keep the scheduler process running.
5. Quartz will trigger the Maven TestNG suite according to the configured cron expression.

## Reporting

Test execution results can be reviewed through:

- TestNG Surefire reports.
- Extent HTML reports.
- Log4j2 execution logs.

## Project Objective

To demonstrate practical skills in Selenium automation framework development, Java programming, TestNG execution management, data-driven testing, cross-browser automation, test reporting, and scheduled regression test execution.

## Author

Parmanand Yadav

QA Automation | Java | Selenium WebDriver | TestNG | Maven
