package org.demo.config;

import java.time.Duration;

public final class TestConfig {
    public static final String BASE_URL = "https://www.saucedemo.com/";
    public static final Duration IMPLICIT_WAIT = Duration.ofSeconds(10);
    public static final Duration EXPLICIT_WAIT = Duration.ofSeconds(15);

    private TestConfig() {
    }
}
