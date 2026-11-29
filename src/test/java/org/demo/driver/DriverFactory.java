package org.demo.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        //You can also start Chrome with password leak detection disabled for the test session:
        //alertIsPresent() only handles JavaScript alerts,
        options.setExperimentalOption(
                "prefs",
                java.util.Map.of(
                        "profile.password_manager_leak_detection", false
                )
        );
        options.addArguments("--start-maximized");
        return new ChromeDriver(options);
    }
}
