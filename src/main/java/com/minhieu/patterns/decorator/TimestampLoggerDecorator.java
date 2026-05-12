package com.minhieu.patterns.decorator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Concrete Decorator: wraps a Logger and prepends a timestamp to every message.
 * Adds behavior (timestamp) without modifying the original ConsoleLogger class.
 */
public class TimestampLoggerDecorator implements Logger {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Logger wrapped;

    public TimestampLoggerDecorator(Logger wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void log(String message) {
        wrapped.log(timestamp() + " " + message);
    }

    @Override
    public void logError(String message, Throwable throwable) {
        wrapped.logError(timestamp() + " " + message, throwable);
    }

    private String timestamp() {
        return "[" + LocalDateTime.now().format(FORMATTER) + "]";
    }

    public static void main(String[] args) {
        Logger logger = new TimestampLoggerDecorator(new ConsoleLogger());
        logger.log("Application started");
        logger.log("Processing order ORD-001");
        logger.logError("Failed to connect to DB", new RuntimeException("Connection refused"));
    }
}
