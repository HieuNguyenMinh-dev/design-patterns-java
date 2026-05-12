package com.minhhieu.patterns.structural.decorator;

/**
 * Decorator Pattern
 * Wraps a DataProcessor to add logging without modifying the original class.
 */
public class LoggingDecorator implements DataProcessor {

    private final DataProcessor wrapped;

    public LoggingDecorator(DataProcessor wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String process(String data) {
        System.out.println("[LOG] Processing input: " + data);
        String result = wrapped.process(data);
        System.out.println("[LOG] Result: " + result);
        return result;
    }
}
