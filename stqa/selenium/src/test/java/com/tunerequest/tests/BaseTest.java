package com.tunerequest.tests;

import com.tunerequest.pages.HomePage;
import com.tunerequest.utils.DriverFactory;
import com.tunerequest.utils.TestLogger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base Test handling WebDriver setup/teardown and app navigation.
 */
public class BaseTest {
    protected String baseUrl;
    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl = System.getProperty("baseUrl", "http://localhost:8086");
        if (baseUrl.isBlank()) {
            baseUrl = "http://localhost:8086";
        }
        DriverFactory.initDriver();
        TestLogger.info("Launching TuneRequest: " + baseUrl);
        DriverFactory.getDriver().get(baseUrl);
        homePage = new HomePage(DriverFactory.getDriver());
        homePage.acceptUsernamePrompt("Vrish");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
