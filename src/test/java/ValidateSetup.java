import com.horilla.automation.utils.ConfigReader;
import com.horilla.automation.utils.DirectoryUtils;

public class ValidateSetup {
    public static void main(String[] args) {
        try {
            System.out.println("=== Horilla HRMS Automation Setup Validation ===");
            
            // Test 1: Directory creation
            System.out.print("Testing directory creation... ");
            DirectoryUtils.ensureRequiredDirectories();
            System.out.println("✓ PASSED");
            
            // Test 2: Configuration loading
            System.out.print("Testing configuration loading... ");
            ConfigReader config = new ConfigReader();
            String browser = config.getBrowser();
            String appUrl = config.getAppUrl();
            System.out.println("✓ PASSED");
            System.out.println("  - Browser: " + browser);
            System.out.println("  - App URL: " + appUrl);
            
            // Test 3: Basic validation
            System.out.print("Testing basic validation... ");
            if (browser != null && !browser.trim().isEmpty()) {
                System.out.println("✓ PASSED");
            } else {
                System.out.println("✗ FAILED - Browser configuration is empty");
                return;
            }
            
            System.out.println("\n=== All Critical Components Validated Successfully! ===");
            System.out.println("Your automation framework is ready to use.");
            
        } catch (Exception e) {
            System.out.println("✗ FAILED");
            System.err.println("Error during validation: " + e.getMessage());
            e.printStackTrace();
        }
    }
}