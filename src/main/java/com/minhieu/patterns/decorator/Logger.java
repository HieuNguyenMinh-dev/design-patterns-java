package com.minhieu.patterns.decorator;

/**
 * Component interface for the Decorator pattern.
 */
public interface Logger {
    void log(String message);
    void logError(String message, Throwable throwable);
}
