package com.minhhieu.patterns.structural.decorator;

public class ValidationDecorator implements DataProcessor {

    private final DataProcessor wrapped;

    public ValidationDecorator(DataProcessor wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String process(String data) {
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("Input data must not be null or blank");
        }
        return wrapped.process(data);
    }
}
