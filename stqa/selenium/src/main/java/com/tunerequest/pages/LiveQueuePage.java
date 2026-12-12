package com.tunerequest.pages;

import com.tunerequest.utils.TestLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Page Object for TuneRequest Live Queue Screen (lib/screens/live_queue.dart).
 */
public class LiveQueuePage extends BasePage {
    private final By queueHeading = By.cssSelector(".live-queue-screen .screen-header h1");
    private final By queueItems = By.cssSelector("#queue-items-container .queue-card-item");
    private final By requestSelect = By.id("request-select");
    private final By requestButton = By.id("request-btn");

    public LiveQueuePage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return waitVisible(queueHeading).getText();
    }

    public int getQueueSize() {
        waitVisible(queueItems);
        return driver.findElements(queueItems).size();
    }

    public void requestSongById(String songId) {
        WebElement dropdown = waitVisible(requestSelect);
        new Select(dropdown).selectByValue(songId);
        click(requestButton);
        TestLogger.info("Requested song with id=" + songId);
    }

    public boolean containsSong(String title) {
        List<WebElement> items = driver.findElements(queueItems);
        return items.stream()
                .map(el -> el.findElement(By.cssSelector(".song-title")).getText())
                .anyMatch(t -> t.equalsIgnoreCase(title));
    }

    public int getVoteCountAt(int index) {
        List<WebElement> items = driver.findElements(queueItems);
        String countText = items.get(index).findElement(By.cssSelector(".vote-count strong")).getText();
        return Integer.parseInt(countText.trim());
    }

    public String upvoteItemAt(int index) {
        List<WebElement> items = driver.findElements(queueItems);
        items.get(index).findElement(By.cssSelector(".upvote-btn")).click();
        TestLogger.info("Clicked upvote on queue item " + index);
        List<WebElement> updated = driver.findElements(queueItems);
        return updated.get(index).findElement(By.cssSelector(".upvote-btn")).getText();
    }
}
