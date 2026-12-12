package com.tunerequest.pages;

import com.tunerequest.utils.TestLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for TuneRequest Home Screen (lib/screens/home.dart).
 */
public class HomePage extends BasePage {
    private final By welcomeHeading = By.cssSelector(".home-screen .screen-header h1");
    private final By songCards = By.cssSelector("#home-songs .song-card");
    private final By playlistCards = By.cssSelector("#home-playlists .playlist-card");
    private final By heroJoinBtn = By.id("hero-join-btn");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getWelcomeHeading() {
        String text = waitVisible(welcomeHeading).getText();
        TestLogger.info("Homepage welcome heading: " + text);
        return text;
    }

    public int getTrendingSongsCount() {
        waitVisible(songCards);
        return driver.findElements(songCards).size();
    }

    public int getPlaylistsCount() {
        waitVisible(playlistCards);
        return driver.findElements(playlistCards).size();
    }

    public boolean isHeroJoinButtonDisplayed() {
        return waitVisible(heroJoinBtn).isDisplayed();
    }
}
