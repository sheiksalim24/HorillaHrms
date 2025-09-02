package com.horilla.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";
    
    public ConfigReader() {
        loadProperties();
    }
    
    private void loadProperties() {
        properties = new Properties();
        try {
            // Try loading from classpath first (for packaged applications)
            InputStream resourceStream = getClass().getClassLoader().getResourceAsStream("config.properties");
            if (resourceStream != null) {
                try (InputStream is = resourceStream) {
                    properties.load(is);
                }
            } else {
                // Fall back to file system path
                try (FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH)) {
                    properties.load(fileInputStream);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file: " + e.getMessage(), e);
        }
    }
    
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value;
    }
    
    public String getAppUrl() {
        return getProperty("app.url");
    }
    
    public String getAppTitle() {
        return getProperty("app.title");
    }
    
    public String getBrowser() {
        return getProperty("browser");
    }
    
    public boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }
    
    public boolean isMaximize() {
        return Boolean.parseBoolean(getProperty("maximize"));
    }
    
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    public String getTestDataPath() {
        return getProperty("test.data.path");
    }
    
    public String getTestDataFile() {
        return getProperty("test.data.file");
    }
    
    public String getExtentReportPath() {
        return getProperty("extent.report.path");
    }
    
    public String getExtentReportName() {
        return getProperty("extent.report.name");
    }
    
    public String getScreenshotPath() {
        return getProperty("screenshot.path");
    }
    
    public String getDbUrl() {
        return getProperty("db.url");
    }
    
    public String getDbUsername() {
        return getProperty("db.username");
    }
    
    public String getDbPassword() {
        return getProperty("db.password");
    }
    
    public String getLogLevel() {
        return getProperty("log.level");
    }
    
    public String getLogFilePath() {
        return getProperty("log.file.path");
    }
    
    public String getRecruitmentDashboardUrl() {
        return getAppUrl() + getProperty("recruitment.dashboard.url");
    }
    
    public String getJobCreationUrl() {
        return getAppUrl() + getProperty("recruitment.job.creation.url");
    }
    
    public String getCandidateUrl() {
        return getAppUrl() + getProperty("recruitment.candidate.url");
    }
    
    public String getInterviewUrl() {
        return getAppUrl() + getProperty("recruitment.interview.url");
    }
}