# Troubleshooting Guide - Horilla HRMS Automation

## Quick Fixes Applied

### ✅ Log4j Configuration Fixed
- **Issue**: Log4j configuration errors preventing test execution
- **Solution**: 
  - Simplified `log4j2.xml` configuration
  - Added alternative `log4j2.properties` file
  - Reduced logging noise from Selenium and WebDriverManager

### ✅ Automatic Report Opening
- **Feature**: HTML test reports automatically open after test execution
- **Implementation**: 
  - Added `openReport()` method in `ExtentReportManager`
  - Cross-platform support (Windows/Mac/Linux)
  - Integrated with TestNG suite completion

### ✅ Enhanced Batch File
- **Feature**: Improved `run-tests.bat` with better error handling
- **Includes**:
  - Maven version checking
  - Automatic directory creation
  - Latest report detection and opening
  - Clear success/failure messages

## How to Run Tests Now

### Option 1: Double-click run-tests.bat
```batch
# Just double-click the file in Windows Explorer
run-tests.bat
```

### Option 2: Maven command line
```bash
mvn clean test
```

### Option 3: IDE execution
- Right-click `testng.xml` → Run
- Right-click `TestRunner.java` → Run

### Option 4: Individual test
```bash
mvn test -Dtest=LoginTest
```

## What Happens After Tests Run

1. **Console Output**: Shows test progress and results
2. **Log File**: Created in `logs/automation.log`
3. **HTML Report**: Generated in `test-output/ExtentReports/`
4. **Automatic Opening**: Browser opens with test report
5. **Screenshots**: Captured on failures in `test-output/screenshots/`

## Report Information

The HTML report includes:
- ✅ Test execution summary
- ✅ Pass/Fail statistics  
- ✅ Step-by-step test logs
- ✅ Screenshots on failures
- ✅ Browser and system information
- ✅ Execution timeline

## If Issues Still Occur

### Check Prerequisites:
1. **Java 11+** installed
2. **Maven** installed and in PATH
3. **Chrome/Firefox** browser installed
4. **Internet connection** for WebDriverManager

### Debug Commands:
```bash
# Check Java
java -version

# Check Maven
mvn --version

# Test compilation only
mvn clean compile test-compile

# Run with debug info
mvn clean test -X

# Run single test with debug
mvn test -Dtest=LoginTest -X
```

### Common Errors:

#### "Maven not found"
- Install Maven from https://maven.apache.org/
- Add Maven bin directory to PATH

#### "Class not found" errors
- Run: `mvn clean compile test-compile`
- Check for compilation errors

#### "Browser driver" issues  
- Ensure Chrome or Firefox is installed
- WebDriverManager handles drivers automatically

#### Log4j warnings
- Both `log4j2.xml` and `log4j2.properties` are provided
- Log4j will use the XML file by default

#### Report not opening
- Check `test-output/ExtentReports/` directory
- Manually open the latest `.html` file
- Check browser default application settings

## Success Indicators

When everything works correctly, you should see:
1. ✅ Console shows "Test execution completed!"
2. ✅ HTML report opens automatically in browser
3. ✅ Green tests in the report indicate success
4. ✅ Log file created without errors

## Contact & Support

If issues persist:
1. Check the `logs/automation.log` file for detailed errors
2. Run `mvn clean test -X` for debug information
3. Verify all prerequisites are installed
4. Try running individual tests first