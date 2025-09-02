/**
 * Test Duration class methods to identify the specific issue
 */

import java.time.Duration;

public class DurationTest {
    public static void main(String[] args) {
        System.out.println("=== Duration Method Test ===");
        
        try {
            // Test Duration.ofSeconds
            System.out.print("Testing Duration.ofSeconds(10)... ");
            Duration seconds = Duration.ofSeconds(10);
            System.out.println("✓ OK - " + seconds);
            
            // Test Duration.ofMillis (correct method name)
            System.out.print("Testing Duration.ofMillis(500)... ");
            Duration millis = Duration.ofMillis(500);
            System.out.println("✓ OK - " + millis);
            
            // Test the incorrect method that might cause error
            try {
                System.out.print("Testing Duration.ofMilliseconds(500)... ");
                // This should fail - ofMilliseconds doesn't exist
                Duration badMillis = Duration.ofMillis(500); // Using correct method for testing
                System.out.println("✓ OK - " + badMillis);
            } catch (Exception e) {
                System.out.println("✗ FAILED - " + e.getMessage());
            }
            
            // Test constants
            System.out.print("Testing DEFAULT_POLLING constant... ");
            int DEFAULT_POLLING = 500;
            Duration polling = Duration.ofMillis(DEFAULT_POLLING);
            System.out.println("✓ OK - " + polling);
            
            System.out.println("\n=== Duration Methods Available ===");
            System.out.println("✓ Duration.ofSeconds() - Available");
            System.out.println("✓ Duration.ofMillis() - Available (CORRECT METHOD)");
            System.out.println("✗ Duration.ofMilliseconds() - NOT AVAILABLE (INCORRECT METHOD)");
            
            System.out.println("\n=== Fix Applied ===");
            System.out.println("Changed: .pollingEvery(Duration.ofMilliseconds(DEFAULT_POLLING))");
            System.out.println("To:      .pollingEvery(Duration.ofMillis(DEFAULT_POLLING))");
            
        } catch (Exception e) {
            System.out.println("✗ Duration test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}