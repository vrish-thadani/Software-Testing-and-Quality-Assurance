package com.tunerequest.tests;

import com.aventstack.extentreports.Status;
import com.tunerequest.listeners.ExtentTestListener;
import com.tunerequest.pages.LiveQueuePage;
import com.tunerequest.pages.SearchPage;
import com.tunerequest.utils.DriverFactory;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * Exact 5 STQA Automated Test Cases for TuneRequest.
 */
public class TuneRequestTests extends BaseTest {

    @Test(priority = 1, description = "TC01 – Website Launch and Homepage Validation")
    public void TC01_websiteLaunchAndHomepageValidation() {
        Assert.assertEquals(homePage.getPageTitle(), "TuneRequest", "Page title should be TuneRequest");
        Assert.assertTrue(homePage.getWelcomeHeading().contains("Welcome Back"), "Welcome heading should be visible");
        Assert.assertTrue(homePage.isHeroJoinButtonDisplayed(), "Hero Join Stage Queue CTA should be displayed");
        Assert.assertEquals(homePage.getTrendingSongsCount(), 12, "Homepage should display 12 trending songs");
        Assert.assertEquals(homePage.getPlaylistsCount(), 3, "Homepage should display 3 community playlists");
        ExtentTestListener.getTest().log(Status.INFO, "Verified title, welcome banner, 12 songs, and 3 playlists.");
    }

    @Test(priority = 2, description = "TC02 – Song Search Functionality")
    public void TC02_songSearchFunctionality() {
        SearchPage searchPage = homePage.openSearch();
        Assert.assertEquals(searchPage.getResultCount(), 12, "Initial search screen should list all 12 songs");

        searchPage.enterSearchQuery("Arijit");
        List<String> titles = searchPage.getResultTitles();
        Assert.assertEquals(titles.size(), 2, "Filtering by 'Arijit' should return 2 songs (Kesariya, Chaleya)");
        Assert.assertTrue(titles.contains("Kesariya") && titles.contains("Chaleya"),
                "Filtered results should contain Kesariya and Chaleya");
        ExtentTestListener.getTest().log(Status.INFO, "Verified search filtering for 'Arijit'.");
    }

    @Test(priority = 3, description = "TC03 – Song Request Functionality")
    public void TC03_songRequestFunctionality() {
        LiveQueuePage queuePage = homePage.openLiveQueue();
        int initialSize = queuePage.getQueueSize();

        // Request s2 (Naatu Naatu) which is not in the default 2-item queue
        queuePage.requestSongById("s2");
        Assert.assertEquals(queuePage.getQueueSize(), initialSize + 1, "Queue size should increase by 1");
        Assert.assertTrue(queuePage.containsSong("Naatu Naatu"), "Requested song 'Naatu Naatu' should appear in queue");
        ExtentTestListener.getTest().log(Status.INFO, "Requested 'Naatu Naatu' and verified it in Live Queue.");
    }

    @Test(priority = 4, description = "TC04 – Song Upvote Functionality")
    public void TC04_songUpvoteFunctionality() {
        LiveQueuePage queuePage = homePage.openLiveQueue();
        int votesBefore = queuePage.getVoteCountAt(0);

        String buttonTextAfter = queuePage.upvoteItemAt(0);
        int votesAfter = queuePage.getVoteCountAt(0);

        Assert.assertEquals(votesAfter, votesBefore + 1, "Upvote should increment vote count by 1");
        Assert.assertTrue(buttonTextAfter.contains("Upvoted"), "Upvote button should display Upvoted state");
        ExtentTestListener.getTest().log(Status.INFO, "Upvoted track from " + votesBefore + " to " + votesAfter + ".");
    }

    @Test(priority = 5, description = "TC05 – Live Queue Synchronisation Between Two Browser Tabs")
    public void TC05_liveQueueSynchronisationBetweenTwoBrowserTabs() {
        // Tab 1: Open Live Queue
        LiveQueuePage tab1Queue = homePage.openLiveQueue();
        String tab1Handle = DriverFactory.getDriver().getWindowHandle();
        Assert.assertFalse(tab1Queue.containsSong("Husn"), "Precondition: 'Husn' should not be in default queue");

        // Tab 2: Open second browser tab on same origin and request 'Husn' (s3)
        DriverFactory.getDriver().switchTo().newWindow(WindowType.TAB);
        DriverFactory.getDriver().get(baseUrl);
        homePage.acceptUsernamePrompt("Attendee2");
        LiveQueuePage tab2Queue = homePage.openLiveQueue();
        tab2Queue.requestSongById("s3");
        Assert.assertTrue(tab2Queue.containsSong("Husn"), "Tab 2 should display newly requested 'Husn'");

        // Switch back to Tab 1 without refreshing and verify BroadcastChannel sync
        DriverFactory.getDriver().switchTo().window(tab1Handle);
        WebDriverWait syncWait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(5));
        syncWait.until(d -> tab1Queue.containsSong("Husn"));
        Assert.assertTrue(tab1Queue.containsSong("Husn"), "Tab 1 Live Queue should sync 'Husn' from Tab 2 in real time");
        ExtentTestListener.getTest().log(Status.INFO, "Verified real-time Live Queue sync between Tab 1 and Tab 2.");
    }
}
