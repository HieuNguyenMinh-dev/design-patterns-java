package com.minhieu.patterns.decorator;

/**
 * Concrete Component: writes log messages to the console.
 */
public class ConsoleLogger implements Logger {

    @Override
    public void log(String message) {
        System.out.println("[INFO] " + message);
    }

    @Override
    public void logError(String message, Throwable throwable) {
        System.err.println("[ERROR] " + message + " - " + throwable.getMessage());
    }
}
