package com.tunerequest.pages;

import com.tunerequest.utils.TestLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for TuneRequest Search Screen (lib/screens/search.dart).
 */
public class SearchPage extends BasePage {
    private final By searchInput = By.id("search-input");
    private final By resultCards = By.cssSelector("#search-results .song-card");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void enterSearchQuery(String query) {
        WebElement input = waitVisible(searchInput);
        input.clear();
        input.sendKeys(query);
        TestLogger.info("Typed search query: " + query);
    }

    public int getResultCount() {
        return driver.findElements(resultCards).size();
    }

    public List<String> getResultTitles() {
        List<WebElement> cards = driver.findElements(resultCards);
        return cards.stream()
                .map(c -> c.findElement(By.cssSelector(".title")).getText())
                .toList();
    }
}
