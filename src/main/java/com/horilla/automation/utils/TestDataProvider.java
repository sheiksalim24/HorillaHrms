package com.horilla.automation.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    
    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        return new Object[][] {
            {"admin", "admin", "pass"},
            {"user1", "password123", "pass"},
            {"testuser", "testpass", "pass"},
            {"invaliduser", "wrongpass", "fail"},
            {"", "admin", "fail"},
            {"admin", "", "fail"}
        };
    }
    
    @DataProvider(name = "jobCreationData")
    public static Object[][] getJobCreationData() {
        return new Object[][] {
            {"Software Engineer", "IT", "Develop and maintain applications", "Java, Spring Boot", "3-5 years", "Bangalore"},
            {"QA Engineer", "Quality Assurance", "Test software applications", "Manual Testing, Selenium", "2-4 years", "Chennai"},
            {"DevOps Engineer", "IT", "Manage infrastructure and deployments", "AWS, Docker, Kubernetes", "4-6 years", "Hyderabad"},
            {"Business Analyst", "Business", "Analyze business requirements", "SQL, Business Analysis", "3-5 years", "Mumbai"},
            {"UI/UX Designer", "Design", "Design user interfaces", "Figma, Adobe XD", "2-4 years", "Pune"}
        };
    }
    
    @DataProvider(name = "candidateData")
    public static Object[][] getCandidateData() {
        return new Object[][] {
            {"John", "Doe", "john.doe@email.com", "1234567890", "Software Engineer"},
            {"Jane", "Smith", "jane.smith@email.com", "2345678901", "QA Engineer"},
            {"Michael", "Johnson", "michael.johnson@email.com", "3456789012", "DevOps Engineer"},
            {"Sarah", "Wilson", "sarah.wilson@email.com", "4567890123", "Business Analyst"},
            {"David", "Brown", "david.brown@email.com", "5678901234", "UI/UX Designer"}
        };
    }
    
    @DataProvider(name = "interviewData")
    public static Object[][] getInterviewData() {
        return new Object[][] {
            {"John Doe", "HR Manager", "2024-12-15", "10:00 AM", "HR", "Virtual"},
            {"Jane Smith", "Technical Lead", "2024-12-16", "2:00 PM", "Technical", "Virtual"},
            {"Michael Johnson", "Senior Developer", "2024-12-17", "11:00 AM", "Technical", "In-person"},
            {"Sarah Wilson", "Business Head", "2024-12-18", "3:00 PM", "Managerial", "Virtual"},
            {"David Brown", "Design Lead", "2024-12-19", "1:00 PM", "Design Review", "In-person"}
        };
    }
}