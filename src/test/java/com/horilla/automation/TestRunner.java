package com.horilla.automation;

import com.horilla.automation.utils.ExtentReportManager;
import org.testng.TestNG;

import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("Starting Horilla HRMS Automation Tests...");
        System.out.println("===========================================");
        
        TestNG testng = new TestNG();
        
        List<String> suites = new ArrayList<>();
        suites.add("testng.xml");
        
        testng.setTestSuites(suites);
        testng.run();
        
        System.out.println("===========================================");
        System.out.println("All tests completed!");
        System.out.println("===========================================");
        
        // Small delay to ensure report is fully generated
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Wait interrupted: " + e.getMessage());
        }
        
        // Open the report if not already opened by TestNG listeners
        ExtentReportManager.openReport();
    }
}