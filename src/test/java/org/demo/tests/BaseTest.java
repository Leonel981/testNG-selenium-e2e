package org.demo.tests;

import org.openqa.selenium.WebDriver;
import org.demo.config.TestConfig;
import org.demo.data.TestData;
import org.demo.driver.DriverFactory;
import org.demo.pages.LoginPage;
import org.demo.pages.ProductPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    protected ProductPage productPage;

    @BeforeMethod
    public void setUp() {
        System.out.println("Setting up the test environment...");
        driver = DriverFactory.createChromeDriver();
        driver.manage().timeouts().implicitlyWait(TestConfig.IMPLICIT_WAIT);
        driver.get(TestConfig.BASE_URL);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginMethod(TestData.STANDARD_USERNAME, TestData.STANDARD_PASSWORD);

        productPage = new ProductPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Tearing down the test environment...");
        if (driver != null) {
            driver.quit();
        }
    }
}
