package com.vanna.restorders.config;

public final class LoggingConstants {

    public static final String CORRELATION_ID = "correlationId";

    public static final String CORRELATION_ID_HEADER = "X-Correlation-ID";

    private LoggingConstants() {
        throw new UnsupportedOperationException("Utility class");
    }
}