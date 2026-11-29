package org.demo.data;

public final class TestData {
    public static final String STANDARD_USERNAME =
            System.getenv("STANDARD_USERNAME");

    public static final String STANDARD_PASSWORD =
            System.getenv("STANDARD_PASSWORD");

    public static final String[] PRODUCT_NAMES = {
            "backpack",
            "bolt-t-shirt"
    };

    private TestData() {
    }
}
