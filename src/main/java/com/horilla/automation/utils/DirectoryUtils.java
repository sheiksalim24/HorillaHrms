package com.horilla.automation.utils;

import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DirectoryUtils {
    
    private static final Logger logger = LogManager.getLogger(DirectoryUtils.class);
    
    private DirectoryUtils() {
        // Utility class
    }
    
    public static void createDirectoryIfNotExists(String directoryPath) {
        try {
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    logger.info("Created directory: " + directoryPath);
                } else {
                    logger.warn("Failed to create directory: " + directoryPath);
                }
            }
        } catch (Exception e) {
            logger.error("Error creating directory: " + directoryPath + " - " + e.getMessage());
        }
    }
    
    public static void ensureRequiredDirectories() {
        createDirectoryIfNotExists("logs");
        createDirectoryIfNotExists("test-output/ExtentReports");
        createDirectoryIfNotExists("test-output/screenshots");
        createDirectoryIfNotExists("target/classes");
        createDirectoryIfNotExists("target/test-classes");
    }
    
    public static boolean isDirectoryWritable(String directoryPath) {
        try {
            File directory = new File(directoryPath);
            return directory.exists() && directory.canWrite();
        } catch (Exception e) {
            logger.warn("Cannot check if directory is writable: " + directoryPath);
            return false;
        }
    }
}