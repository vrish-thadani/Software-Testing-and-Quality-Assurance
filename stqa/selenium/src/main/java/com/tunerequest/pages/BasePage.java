package com.tunerequest.pages;

import com.tunerequest.utils.TestLogger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base Page Object with shared waits, prompt handling, and sidebar navigation.
 */
public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By navHome = By.id("nav-home");
    private final By navSearch = By.id("nav-search");
    private final By navQueue = By.id("nav-queue");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void acceptUsernamePrompt(String username) {
        try {
            WebDriverWait alertWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            Alert alert = alertWait.until(ExpectedConditions.alertIsPresent());
            if (username != null && !username.isEmpty()) {
                alert.sendKeys(username);
            }
            alert.accept();
            TestLogger.info("Accepted username prompt with: " + username);
        } catch (TimeoutException ignored) {
            TestLogger.info("No username prompt displayed");
        }
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public HomePage openHome() {
        click(navHome);
        return new HomePage(driver);
    }

    public SearchPage openSearch() {
        click(navSearch);
        TestLogger.info("Opened Search screen");
        return new SearchPage(driver);
    }

    public LiveQueuePage openLiveQueue() {
        click(navQueue);
        TestLogger.info("Opened Live Queue screen");
        return new LiveQueuePage(driver);
    }
}
