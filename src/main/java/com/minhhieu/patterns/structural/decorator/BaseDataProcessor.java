package com.minhhieu.patterns.structural.decorator;

public class BaseDataProcessor implements DataProcessor {
    @Override
    public String process(String data) {
        return data.trim().toUpperCase();
    }
}
