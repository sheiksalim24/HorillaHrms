# Horilla HRMS Test Execution Guide

## 🔧 Fixed Login Issues ✅

The login functionality has been successfully fixed with the following improvements:

- ✅ **Element Selectors**: Updated to use correct `name="username"` and `name="password"` selectors
- ✅ **Error Detection**: Enhanced to handle SweetAlert popups and page state validation  
- ✅ **Session Management**: Improved to prevent screenshot failures and session timeouts
- ✅ **Test Logic**: Better validation for login success/failure scenarios

## 📊 Test Suite Configuration

### Available TestNG Configurations:

#### 1. **Complete Test Suite** (testng.xml)
```bash
mvn test -DsuiteXmlFile=testng.xml
```
**Includes all test cases organized by functionality:**
- **LoginTests**: 4 test cases (valid, invalid, empty, specific data)
- **DashboardTests**: 8 test cases (navigation, buttons, statistics, search)  
- **JobCreationTests**: 7 test cases (creation, validation, fields, publish)
- **CandidateTests**: 9 test cases (addition, validation, search, filtering)
- **InterviewTests**: 10 test cases (scheduling, feedback, reschedule, cancellation)

**Total: 38 Test Cases**

#### 2. **Smoke Tests** (testng-smoke.xml)
```bash
mvn test -DsuiteXmlFile=testng-smoke.xml
```
**Critical functionality only:**
- Basic login validation
- Dashboard access verification
- Core job creation
- Core candidate addition
- Core interview scheduling

**Total: 5 Test Cases**

#### 3. **Parallel Execution** (testng-parallel.xml)
```bash
mvn test -DsuiteXmlFile=testng-parallel.xml
```
**Runs tests in parallel with 3 threads for faster execution**

## 🎯 Test Case Breakdown

### Login Tests (LoginTest.java)
1. `testValidLogin` - Verify successful login with admin/admin
2. `testInvalidLogin` - Verify login fails with invalid credentials
3. `testEmptyCredentialsLogin` - Verify login fails with empty fields
4. `testLoginWithSpecificData` - Verify login with specific test data

### Dashboard Tests (RecruitmentDashboardTest.java)
1. `testRecruitmentDashboardDisplay` - Verify dashboard loads correctly
2. `testJobPositionsTabNavigation` - Test job positions tab
3. `testCandidatesTabNavigation` - Test candidates tab
4. `testInterviewsTabNavigation` - Test interviews tab
5. `testCreateJobButton` - Test create job functionality
6. `testAddCandidateButton` - Test add candidate functionality
7. `testDashboardStatistics` - Test dashboard statistics display
8. `testSearchFunctionality` - Test search functionality

### Job Creation Tests (JobCreationTest.java)
1. `testValidJobCreation` - Create job with valid data
2. `testJobCreationWithMandatoryFields` - Create job with mandatory fields only
3. `testJobCreationWithEmptyTitle` - Validate empty title error
4. `testJobCreationCancel` - Test cancel functionality
5. `testJobCreationWithSampleData` - Create job with sample data
6. `testJobCreationWithPublish` - Create and publish job
7. `testJobCreationWithAllFields` - Create job with all fields

### Candidate Tests (CandidateManagementTest.java)
1. `testValidCandidateAddition` - Add candidate with valid data
2. `testCandidateAdditionWithMandatoryFields` - Add with mandatory fields only
3. `testCandidateAdditionWithInvalidEmail` - Validate invalid email error
4. `testCandidateAdditionWithEmptyFields` - Validate empty fields error
5. `testCandidateAdditionWithSampleData` - Add candidate with sample data
6. `testCandidateAdditionWithAllFields` - Add candidate with all fields
7. `testCandidateSearch` - Test candidate search functionality
8. `testCandidateFilterByJob` - Test filtering candidates by job
9. `testScheduleInterview` - Test interview scheduling from candidate view

### Interview Tests (InterviewManagementTest.java)
1. `testValidInterviewScheduling` - Schedule interview with valid data
2. `testInterviewSchedulingWithMandatoryFields` - Schedule with mandatory fields
3. `testInterviewSchedulingWithEmptyCandidate` - Validate empty candidate error
4. `testInterviewSchedulingCancel` - Test cancel functionality
5. `testInterviewSchedulingWithSampleData` - Schedule with sample data
6. `testVirtualInterviewScheduling` - Schedule virtual interview
7. `testInPersonInterviewScheduling` - Schedule in-person interview
8. `testInterviewFeedbackSubmission` - Submit interview feedback
9. `testInterviewReschedule` - Reschedule existing interview
10. `testInterviewCancellation` - Cancel scheduled interview

## 🚀 How to Run Tests

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser installed

### Execution Commands

**Run Complete Test Suite:**
```bash
cd C:\Users\sheiksalim.a\HorillaHrms\HorillaHrmsAutomation
mvn clean test
```

**Run Specific Test Suite:**
```bash
mvn test -DsuiteXmlFile=testng-smoke.xml     # Smoke tests
mvn test -DsuiteXmlFile=testng-parallel.xml  # Parallel execution
```

**Run Specific Test Class:**
```bash
mvn test -Dtest=LoginTest                    # Login tests only
mvn test -Dtest=JobCreationTest              # Job creation tests only
```

**Run with Browser Parameter:**
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
```

### Using Batch Files (Windows)
```bash
run-tests.bat          # Complete suite with Maven
run-tests-java.bat     # Direct Java execution
```

## 📈 Test Reports

After execution, reports are generated in:
- **ExtentReports**: `test-output/ExtentReports/HorillaHRMSAutomationReport_[timestamp].html`
- **TestNG Reports**: `test-output/emailable-report.html`
- **Screenshots**: `test-output/screenshots/` (for failed tests)
- **Logs**: `logs/automation.log`

## 🔍 XPath & Selectors Documentation

### Login Page Elements:
```java
Username field: name="username"
Password field: name="password"  
Login button: xpath="//button[@type='submit']"
Error message: css=".oh-alert--warning, .swal2-container"
```

### Dashboard Elements:
```java
Recruitment module: xpath="//span[contains(text(),'Recruitment')]"
User profile: css=".user-profile, .profile-dropdown"
Dashboard title: css=".dashboard-title, h1, .main-title"
```

## ✅ Current Test Status

**Login Tests**: ✅ All Passing (4/4)
- Valid login: ✅ PASS
- Invalid login: ✅ PASS (correctly detects failure)
- Empty credentials: ✅ PASS (correctly detects failure)
- Specific data: ✅ PASS

**Other Test Classes**: Ready for execution with enhanced selectors and error handling.

## 🛠️ Troubleshooting

**Common Issues:**
1. **Maven not found**: Install Maven and add to PATH
2. **Chrome driver issues**: Update ChromeDriver version in dependencies
3. **Element not found**: Check if selectors match current Horilla HRMS version
4. **Session timeouts**: Increase wait times in config.properties

**Configuration File**: `src/main/resources/config.properties`
```properties
app.url=https://demo.horilla.com/
browser=chrome
implicit.wait=10
explicit.wait=20
```