package com.minhhieu.patterns.creational.singleton;

/**
 * Singleton Pattern (Thread-safe using initialization-on-demand holder)
 * Ensures only one connection pool instance exists throughout the application.
 */
public class DatabaseConnectionPool {

    private final int maxConnections;
    private int activeConnections = 0;

    private DatabaseConnectionPool() {
        this.maxConnections = 10;
        System.out.println("[Pool] Initialized with max=" + maxConnections + " connections");
    }

    private static class Holder {
        private static final DatabaseConnectionPool INSTANCE = new DatabaseConnectionPool();
    }

    public static DatabaseConnectionPool getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized boolean acquire() {
        if (activeConnections < maxConnections) {
            activeConnections++;
            System.out.println("[Pool] Connection acquired. Active: " + activeConnections);
            return true;
        }
        System.out.println("[Pool] No connections available.");
        return false;
    }

    public synchronized void release() {
        if (activeConnections > 0) {
            activeConnections--;
            System.out.println("[Pool] Connection released. Active: " + activeConnections);
        }
    }
}
