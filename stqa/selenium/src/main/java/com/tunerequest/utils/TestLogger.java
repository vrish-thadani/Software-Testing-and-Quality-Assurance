package com.tunerequest.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Simple Log4j2 wrapper for test execution logs.
 */
public class TestLogger {
    private static final Logger log = LogManager.getLogger("TuneRequestSTQA");

    public static void info(String message) {
        log.info(message);
    }

    public static void error(String message) {
        log.error(message);
    }
}
