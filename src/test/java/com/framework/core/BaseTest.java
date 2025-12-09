package com.framework.core;

import com.framework.utils.Config;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browser = Config.get("browser");
        driver = DriverFactory.initDriver(browser);
        driver.manage().window().maximize();
        driver.get(Config.get("baseUrl"));
        WaitUtils.waitForPageLoad(driver,10000);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
