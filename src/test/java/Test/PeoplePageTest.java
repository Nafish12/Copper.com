package Test;

import Pages.AddPersonPage;
import Pages.DashboardPage;
import Pages.PeoplePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class PeoplePageTest extends BaseTest {
    PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @Test(description="See if people's page is accessed")
    public void accessPeoplePage(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='listName']")));
        boolean isDisplayed = form.isDisplayed();
        softAssert.assertTrue(isDisplayed, "People's Page should be displayed");
        softAssert.assertAll();
    }

    @Test(description= "verify the search bar is still there in People's Page")
    public void isSearchBarDisplayed(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        boolean isSearchField = peoplePage.getSearchField().isDisplayed();
        softAssert.assertTrue(isSearchField, "Search Field should be displayed");
        softAssert.assertAll();
    }

    @Test(description ="Clicks on the arrow button an collapse the Saved Filter Page")
    public void closeSavedFilter(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        WebElement buttonClassBefore = driver.findElement(By.cssSelector("#BrowseEntityList_savedSearchPanelToggle"));
        String classBefore = buttonClassBefore.getAttribute("class");


        peoplePage.closeSavedFilters();

        WebElement buttonClassAfter = driver.findElement(By.cssSelector("#BrowseEntityList_savedSearchPanelToggle"));
        String classAfter = buttonClassAfter.getAttribute("class");

        softAssert.assertNotEquals(classBefore,classAfter, "Saved Filters page should be closed");
        softAssert.assertAll();
    }

    @Test(description="Verify that clicking the plus button next to Saved Filters open the Filter Person sidebar page ")
    public void openFilterPersonSideBar(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        peoplePage.clickPlusSavedFilters();
        boolean filterPersonIsDisplayed = driver.findElement(By.cssSelector(".FilterOptions_title")).isDisplayed();

        softAssert.assertTrue(filterPersonIsDisplayed, "Filter Person sidebar page should be displayed");
        softAssert.assertAll();
    }

    @Test(description="Scroll left and right")
    public void scrollLeftAndRight() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        WebElement scrollableDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.ember-table-overflow")
        ));


        js.executeScript("arguments[0].scrollLeft += 500;", scrollableDiv);
        Thread.sleep(1000);

        //js.executeScript("arguments[0].scrollLeft -= 500;", scrollableDiv);
        Thread.sleep(1000);
    }

    @Test(description= "Verify profilePage comes up when clicking a name on MyPeople Page")
    public void clickRobert() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();

        peoplePage.clickRobertButton();

        //Thread.sleep(1000);
        boolean isProfileDisplayed = driver.findElement(By.cssSelector(".EntityProfileFrame_titleBox_text")).isDisplayed();
        softAssert.assertTrue(isProfileDisplayed, "Profile page should be displayed");
    }

    @Test(description="Details page should come out when the details tab is clicked on")
    public void clickOnDetailsTab(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();
        peoplePage.clickRobertButton();

        peoplePage.clickProfileDetailsTab();
        boolean nameFieldDisplayed = driver.findElement(By.xpath(("//label[contains(text(),'Name')]"))).isDisplayed();
        softAssert.assertTrue(nameFieldDisplayed,"Details page should be displayed");
        softAssert.assertAll();
    }

    @Test(description="Activity page should come out when the activity tab is clicked on")
    public void clickOnActivityTab(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();
        peoplePage.clickRobertButton();

        peoplePage.clickProfileActivityTab();
        boolean lastContactedDisplayed = driver.findElement(By.cssSelector(".ActivitySummary_summaryItem.ActivitySummary_lastInteractionDate")).isDisplayed();
        softAssert.assertTrue(lastContactedDisplayed,"Activity    page should be displayed");
        softAssert.assertAll();
    }

    @Test(description="Related page should come out when the related tab is clicked on")
    public void clickOnRelatedTab(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        peoplePage.clickPeople();
        peoplePage.clickRobertButton();

        peoplePage.clickProfileRelatedTab();
        boolean totalWonDisplayed = driver.findElement(By.cssSelector(".DealsSummary_total")).isDisplayed();
        softAssert.assertTrue(totalWonDisplayed,"Related page should be displayed");
        softAssert.assertAll();
    }

    @Test(description="click Add Person and see if the Add Person Form Pops up")
    public void getAddPersonForm() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        PeoplePage peoplePage = pageObjectManager.getPeoplePage();

        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement firstName = addPersonPage.getFirstNameField();
        firstName.click();
        firstName.clear();
        firstName.sendKeys("Francis");
        //Thread.sleep(3000);
    }

}
