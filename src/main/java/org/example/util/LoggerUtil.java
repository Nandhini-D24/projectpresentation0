package org.example.util;


import java.io.IOException;
import java.util.logging.*;

public class LoggerUtil {
    private static final Logger logger = Logger.getLogger("EmployeePayrollLogger");

    static {
        try {
            // Save logs in this file
            FileHandler fileHandler = new FileHandler("application_log.txt", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false); // Stop duplicate console logs
        } catch (IOException e) {
            System.err.println(" Logger setup failed: " + e.getMessage());
        }
    }

    public static Logger getLogger() {
        return logger;
    }
}
