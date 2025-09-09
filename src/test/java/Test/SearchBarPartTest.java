package Test;

import Pages.DashboardPage;
import Pages.SearchBarPart;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;

import java.sql.SQLException;

public class SearchBarPartTest extends BaseTest {

    PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @Test(description="Search for a person")
    public void searchAPerson(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        boolean personDisplayed = driver.findElement(By.cssSelector(".GlobalSearchResult.ember-view")).isDisplayed();
        softAssert.assertTrue(personDisplayed, "Result page of the person should appear");
        softAssert.assertAll();
    }

    @Test(description="See if Everything tab is displayed when clicked")
    public void searchPersonPressEverything(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        searchBarPart.clickEverythingTab();
        boolean everythingIsDisplayed = driver.findElement(By.xpath("//div[contains(@class, 'GlobalSearchResult')]")).isDisplayed();
        softAssert.assertTrue(everythingIsDisplayed, "Everything tab should display everything");
        softAssert.assertAll();
    }

    @Test(description="See if People tab is displayed when clicked")
    public void searchPersonPressPeople(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        searchBarPart.clickPeopleTab();
        boolean peopleIsDisplayed = driver.findElement(By.xpath("//div[contains(@class, 'GlobalSearchResult')]")).isDisplayed();
        softAssert.assertTrue(peopleIsDisplayed, "People tab should display everything");
        softAssert.assertAll();
    }

    @Test(description="See if Companies tab is displayed when clicked")
    public void searchPersonPressCompanies(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        searchBarPart.clickCompaniesTab();
        boolean companiesIsDisplayed = driver.findElement(By.xpath("//div[contains(@class, 'GlobalSearchResult')]")).isDisplayed();
        softAssert.assertTrue(companiesIsDisplayed, "Companies tab should display everything");
        softAssert.assertAll();
    }

    @Test(description="See if Pipelines Records tab is displayed when clicked")
    public void searchPersonPressPipelinesRecord(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        searchBarPart.clickPipeLineRecordsTab();
        boolean pipelineIsDisplayed = driver.findElement(By.xpath("//div[contains(@class, 'GlobalSearchResult')]")).isDisplayed();
        softAssert.assertTrue(pipelineIsDisplayed, "Pipeline records tab should display everything");
        softAssert.assertAll();
    }

    @Test(description="See if Pipelines Records tab is displayed when clicked")
    public void searchPersonPressTasks(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        SearchBarPart searchBarPart = pageObjectManager.getSearchBarPart();
        searchBarPart.searchPerson(ConfigReader.get("personName"));

        searchBarPart.clickTasksTab();
        try{
            Thread.sleep(1000);
        }catch(Exception e){
            e.printStackTrace();
        }
        boolean tasksIsDisplayed = driver.findElement(By.xpath("//div[contains(@class, 'GlobalSearchResult')]")).isDisplayed();
        softAssert.assertTrue(tasksIsDisplayed, "Tasks tab should display everything");
        softAssert.assertAll();
    }
}
