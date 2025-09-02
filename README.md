# Horilla HRMS Recruitment Module Automation Framework

## Overview
This is a comprehensive Selenium WebDriver automation framework built specifically for testing the Recruitment module of Horilla HRMS application. The framework follows industry best practices and design patterns to ensure maintainable, scalable, and reliable test automation.

## Framework Architecture
- **Language**: Java 11
- **Build Tool**: Maven
- **Testing Framework**: TestNG
- **Design Pattern**: Page Object Model (POM)
- **Reporting**: Extent Reports
- **WebDriver Management**: WebDriverManager
- **Logging**: Log4j2

## Framework Features
- ✅ Page Object Model design pattern
- ✅ Data-driven testing with Excel integration
- ✅ Cross-browser support (Chrome, Firefox, Edge)
- ✅ Parallel test execution
- ✅ Comprehensive reporting with screenshots
- ✅ Configuration management
- ✅ Logging mechanism
- ✅ TestNG test suite organization
- ✅ Maven build integration

## Project Structure
```
HorillaHrmsAutomation/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/horilla/automation/
│   │   │       ├── base/
│   │   │       │   ├── BaseTest.java
│   │   │       │   └── BasePage.java
│   │   │       ├── pages/
│   │   │       │   ├── LoginPage.java
│   │   │       │   ├── DashboardPage.java
│   │   │       │   ├── RecruitmentDashboardPage.java
│   │   │       │   ├── JobCreationPage.java
│   │   │       │   ├── CandidatePage.java
│   │   │       │   └── InterviewPage.java
│   │   │       └── utils/
│   │   │           ├── WebDriverManager.java
│   │   │           ├── ExtentReportManager.java
│   │   │           ├── ConfigReader.java
│   │   │           ├── ExcelUtils.java
│   │   │           ├── TestDataProvider.java
│   │   │           └── TestListener.java
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.xml
│   └── test/
│       ├── java/
│       │   └── com/horilla/automation/tests/
│       │       ├── LoginTest.java
│       │       ├── RecruitmentDashboardTest.java
│       │       ├── JobCreationTest.java
│       │       ├── CandidateManagementTest.java
│       │       └── InterviewManagementTest.java
│       └── resources/
│           └── testdata/
│               └── TestData.xlsx
├── testng.xml
├── pom.xml
└── README.md
```

## Prerequisites
- Java JDK 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Edge browser

## Setup Instructions
1. Clone the repository
2. Navigate to project directory
3. Update configuration in `config.properties`:
   - Set application URL
   - Configure browser settings
   - Set report paths

## Running Tests

### Quick Start (Windows)
1. **Using Batch File**: Double-click `run-tests.bat` (requires Maven)
2. **Using TestNG XML**: Right-click `testng.xml` in IDE and select "Run"
3. **Using TestRunner**: Run `com.horilla.automation.TestRunner` class directly

### Command Line Execution
```bash
# Run all tests with Maven
mvn clean test

# Run specific test suite
mvn clean test -DsuiteXmlFile=testng.xml

# Run tests with specific browser
mvn clean test -Dbrowser=chrome

# Run tests in headless mode
mvn clean test -Dheadless=true

# Compile only (to check for errors)
mvn clean compile test-compile
```

### IDE Execution
- Right-click on `testng.xml` and select "Run"
- Right-click on `TestRunner.java` and select "Run"
- Or run individual test classes from IDE

## Test Suites
The framework includes the following test suites:

### 1. Smoke Tests
- Basic login functionality
- Recruitment dashboard access

### 2. Login Tests
- Valid login scenarios
- Invalid login scenarios
- Data-driven login tests

### 3. Recruitment Dashboard Tests
- Dashboard navigation
- Tab switching
- Statistics verification

### 4. Job Creation Tests
- Valid job creation
- Field validation
- Data-driven job creation

### 5. Candidate Management Tests
- Candidate addition
- Search and filter functionality
- Interview scheduling

### 6. Interview Management Tests
- Interview scheduling
- Feedback submission
- Interview lifecycle management

## Configuration
### config.properties
```properties
# Application settings
app.url=http://localhost:8000
browser=chrome
headless=false

# Timeouts
implicit.wait=10
explicit.wait=20

# Reporting
extent.report.path=test-output/ExtentReports/
screenshot.path=test-output/screenshots/
```

## Test Data
Test data is managed through Excel files located in `src/test/resources/testdata/`:
- **LoginData**: User credentials and expected results
- **JobData**: Job creation information
- **CandidateData**: Candidate information
- **InterviewData**: Interview scheduling data

## Reporting
The framework generates comprehensive HTML reports using Extent Reports:
- Test execution summary
- Step-by-step execution logs
- Screenshots on failures
- Test data used
- Browser and environment information

Reports are generated in: `test-output/ExtentReports/`

## Logging
Log4j2 is configured for comprehensive logging:
- Console logging for real-time monitoring
- File logging for detailed analysis
- Rolling file appender for log management

Logs are generated in: `logs/automation.log`

## Best Practices Implemented
1. **Page Object Model**: Clean separation of page elements and test logic
2. **Data-Driven Testing**: External test data management
3. **Configuration Management**: Centralized configuration
4. **Error Handling**: Comprehensive exception handling
5. **Reporting**: Detailed test execution reports
6. **Parallel Execution**: Faster test execution
7. **Cross-Browser Support**: Multiple browser compatibility
8. **Maintainability**: Clean, readable, and maintainable code

## Maintenance Guidelines
1. Update page locators when UI changes
2. Add new test data in Excel files
3. Extend base classes for new functionalities
4. Update configuration for environment changes
5. Add new page objects for new modules

## Troubleshooting

### Quick Fixes for Common Issues:

#### 1. **Script Not Running / Compilation Errors**
```bash
# Check if Maven is working
mvn --version

# Clean and compile to see specific errors
mvn clean compile test-compile

# Run only compilation without tests
mvn clean compile
```

#### 2. **TestNG DTD Download Issues**
- **Issue**: "Downloading external resource is disabled"
- **Solution**: DTD references have been removed from testng.xml files
- **Files Fixed**: `testng.xml`, `testng-parallel.xml`

#### 3. **WebDriverManager Issues**
- **Issue**: Class conflicts with WebDriverManager
- **Solution**: Renamed to `DriverManager` to avoid conflicts
- **Files Updated**: All test and utility classes

#### 4. **Data Provider Issues**
- **Issue**: Excel file or data provider errors
- **Solution**: Replaced with hard-coded test data arrays
- **Impact**: Tests now run without external dependencies

#### 5. **Browser Driver Issues**
- **Solution**: WebDriverManager handles automatic driver management
- **Supported Browsers**: Chrome, Firefox, Edge

#### 6. **Element Not Found Issues**
- **Check**: Wait conditions and locators in page objects
- **Note**: Locators may need updates based on actual application

#### 7. **Configuration Issues**
- **Check**: `config.properties` for correct application URL
- **Current URL**: https://demo.horilla.com/
- **Update**: Modify `app.url` property as needed

### If Tests Still Don't Run:
1. **Check Java Version**: Ensure Java 11+ is installed
2. **Check Maven Installation**: `mvn --version` should work
3. **IDE Setup**: Import as Maven project
4. **Browser Installation**: Ensure Chrome/Firefox is installed
5. **Network Access**: Tests need internet for WebDriverManager

### Debug Steps:
```bash
# 1. Test compilation
mvn clean compile test-compile

# 2. Run single test class
mvn test -Dtest=LoginTest

# 3. Run with debug info
mvn clean test -X

# 4. Check dependencies
mvn dependency:tree
```

## Contributing
1. Follow the existing code structure
2. Add appropriate logging and reporting
3. Include test data for new scenarios
4. Update documentation for new features

## Support
For issues and support, please check:
1. Log files in `logs/` directory
2. Screenshots in `test-output/screenshots/`
3. Extent reports for detailed analysis

---
**Framework Version**: 1.0
**Last Updated**: December 2024
**Author**: Automation Team