/**
 * Dependency Checker for Horilla HRMS Automation
 * Checks if required dependencies are available in classpath
 */

public class CheckDependencies {
    public static void main(String[] args) {
        System.out.println("=== Dependency Checker for Horilla HRMS Automation ===");
        
        String[] requiredClasses = {
            "org.openqa.selenium.WebDriver",
            "org.openqa.selenium.support.ui.WebDriverWait",
            "org.openqa.selenium.support.ui.FluentWait",
            "org.openqa.selenium.support.ui.ExpectedConditions",
            "org.apache.logging.log4j.LogManager",
            "org.apache.logging.log4j.Logger"
        };
        
        int available = 0;
        int missing = 0;
        
        for (String className : requiredClasses) {
            try {
                Class.forName(className);
                System.out.println("✓ " + className + " - AVAILABLE");
                available++;
            } catch (ClassNotFoundException e) {
                System.out.println("✗ " + className + " - MISSING");
                missing++;
            }
        }
        
        System.out.println("\n=== Summary ===");
        System.out.println("Available: " + available);
        System.out.println("Missing: " + missing);
        
        if (missing == 0) {
            System.out.println("✓ ALL DEPENDENCIES AVAILABLE - WaitUtils should compile successfully!");
        } else {
            System.out.println("⚠ MISSING DEPENDENCIES - WaitUtils compilation will fail");
            System.out.println("\nTo fix:");
            System.out.println("1. Run 'mvn dependency:resolve' to download Maven dependencies");
            System.out.println("2. Or add required JAR files to classpath manually");
            System.out.println("3. Or use IDE to reload Maven project");
        }
        
        // Additional checks
        System.out.println("\n=== Additional Information ===");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Home: " + System.getProperty("java.home"));
        System.out.println("Classpath: " + System.getProperty("java.class.path"));
    }
}