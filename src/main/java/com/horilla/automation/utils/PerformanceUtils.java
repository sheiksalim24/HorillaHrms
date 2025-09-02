package com.horilla.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class PerformanceUtils {
    
    private static final Logger logger = LogManager.getLogger(PerformanceUtils.class);
    
    private PerformanceUtils() {
        // Utility class
    }
    
    public static long measurePageLoadTime(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            Long navigationStart = (Long) js.executeScript("return window.performance.timing.navigationStart;");
            Long loadEventEnd = (Long) js.executeScript("return window.performance.timing.loadEventEnd;");
            
            if (navigationStart != null && loadEventEnd != null && loadEventEnd > 0) {
                long pageLoadTime = loadEventEnd - navigationStart;
                logger.info("Page load time: " + pageLoadTime + " ms");
                return pageLoadTime;
            }
        } catch (Exception e) {
            logger.warn("Could not measure page load time: " + e.getMessage());
        }
        return -1;
    }
    
    public static void logPerformanceMetrics(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            
            // Get performance timing
            String script = "var timing = window.performance.timing; " +
                          "return {" +
                          "  'dns': timing.domainLookupEnd - timing.domainLookupStart," +
                          "  'connect': timing.connectEnd - timing.connectStart," +
                          "  'ttfb': timing.responseStart - timing.navigationStart," +
                          "  'domReady': timing.domContentLoadedEventEnd - timing.navigationStart," +
                          "  'pageLoad': timing.loadEventEnd - timing.navigationStart" +
                          "};";
            
            @SuppressWarnings("unchecked")
            Map<String, Object> metrics = (Map<String, Object>) js.executeScript(script);
            
            logger.info("Performance Metrics:");
            logger.info("DNS Lookup: " + metrics.get("dns") + " ms");
            logger.info("Connection: " + metrics.get("connect") + " ms");
            logger.info("Time to First Byte: " + metrics.get("ttfb") + " ms");
            logger.info("DOM Ready: " + metrics.get("domReady") + " ms");
            logger.info("Page Load: " + metrics.get("pageLoad") + " ms");
            
        } catch (Exception e) {
            logger.warn("Could not retrieve performance metrics: " + e.getMessage());
        }
    }
    
    public static void measureAndLogExecutionTime(String operationName, Runnable operation) {
        long startTime = System.currentTimeMillis();
        try {
            operation.run();
        } finally {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            logger.info(operationName + " execution time: " + executionTime + " ms");
        }
    }
    
    public static class Timer {
        private final long startTime;
        private final String name;
        
        public Timer(String name) {
            this.name = name;
            this.startTime = System.currentTimeMillis();
            logger.debug("Started timer: " + name);
        }
        
        public long stop() {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            logger.info("Timer '" + name + "' completed in " + duration + " ms");
            return duration;
        }
    }
}