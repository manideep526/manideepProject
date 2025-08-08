package com.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil{
	public static final Logger logger = LogManager.getLogger(LoggerUtil.class);

	public static void logInfo(Class<?> className, String message) {
		logger.info("Info Log - Class: {}, Message: {}", className.getSimpleName(), message);
		if (ReportUtil.test != null) {
		ReportUtil.test.info(message);
		}
		}
	public static void logError(Class<?> className, String message, Throwable throwable) {
		
	    logger.error("Error occurred in class: {}", className.getName());
	    logger.error("Error message: {}", message);

	    if (ReportUtil.test != null) {
	        ReportUtil.test.fail(message);
	    } else {
	        // Log the error to the console or another appropriate location
	        System.err.println("Error: " + message);
	    }

	    // Throw an exception to signal a test failure
	    throw new RuntimeException(message, throwable);
	}
	
	public static void logWarning(Class<?> className, String message) {
		logger.warn("Warning Log - Class: {}, Message: {}", className.getSimpleName(), message);
		if (ReportUtil.test != null) {
		ReportUtil.test.warning(message);
		}
		}
	
	public static void errorLog(Class<?> className, String message, Throwable throwable) {
		logger.error("Error occurred in class: {}", className.getName());
		logger.error("Error message: {}", message);
		if (throwable != null) {
		logger.error("Exception details: ", throwable);
		}
		if (ReportUtil.test != null) {
		ReportUtil.test.fail(message);
		}
		}

		public static void errorLog1(Class<?> className, String message) {
		logger.error("Error Log - Class: {}, Message: {}", className.getSimpleName(), message);
		if (ReportUtil.test != null) {
		ReportUtil.test.fail(message);
		}
		}

		public static void infoLog(Class<?> className, String message) {
		logger.info("Info Log - Class: {}, Message: {}", className.getSimpleName(), message);
		if (ReportUtil.test != null) {
		ReportUtil.test.info(message);
		}
		}
	

}
