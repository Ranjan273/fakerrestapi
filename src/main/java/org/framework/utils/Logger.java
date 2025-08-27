package org.framework.utils;

import org.apache.logging.log4j.LogManager;

public class Logger {

    public Logger() {}

    public static org.apache.logging.log4j.Logger getLogger(Class<?> clazz) {
        org.apache.logging.log4j.Logger logger = LogManager.getLogger(clazz);
        return logger;
    }
    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    public void error(String message) {
        System.err.println("[ERROR] " + message);
    }
    public void debug(String message) {
        System.out.println("[DEBUG] " + message);
    }
    public void warn(String message) {
        System.out.println("[WARN] " + message);
    }
    public void trace(String message) {
        System.out.println("[TRACE] " + message);
    }
    public void fatal(String message) {
        System.err.println("[FATAL] " + message);
    }
}
