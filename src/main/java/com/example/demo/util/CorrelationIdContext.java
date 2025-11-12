package com.example.demo.util;

import java.util.UUID;

public class CorrelationIdContext {

    private static final ThreadLocal<UUID> correlationIdHolder = new ThreadLocal<>();

    public static void setCorrelationId(UUID correlationId) {
        correlationIdHolder.set(correlationId);
    }

    public static UUID getCorrelationId() {
        return correlationIdHolder.get();
    }

    public static void clear() {
        correlationIdHolder.remove();
    }
}