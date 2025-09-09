package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PeoplePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By people = By.xpath("//a[@href='#/browse/list/people/default']");
    private By searchField = By.xpath("//input[@placeholder='Search by name, email, domain or phone number']");
    private By savedFilterArrowButton = By.cssSelector(".trigger");
    private By plusSavedFilters = By.cssSelector(".addSavedSearch");
    private By myPeopleRobertButton = By.xpath("//tr[2]//div[@class='CardinalField_read']");
    private By profileDetailsTab = By.cssSelector(".Tab.fs-unmask.is-active.ember-view");
    private By profileActivityTab = By.xpath("//div[@class='Tab fs-unmask ember-view'][1]");
    private By profileRelatedTab = By.xpath("//div[@class='Tab fs-unmask ember-view'][2]");
    private By addPersonDropdown = By.cssSelector(".Btn.Btn-brandPurplePrimary.ember-view.BrowseAddEntity_btnBrowseAddEntity");
    private By addPersonButton =  By.xpath("//div[@class='addEntityOption'][1]");
    private By table = By.cssSelector("table");


    public PeoplePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getPeople(){
        return driver.findElement(people);
    }

    public void clickPeople(){
        getPeople().click();
    }

    public WebElement getSearchField(){
        return driver.findElement(searchField);
    }

    public WebElement getSavedFilterArrowButton(){
        return driver.findElement(savedFilterArrowButton);
    }

    public void closeSavedFilters(){
        getSavedFilterArrowButton().click();
    }

    public WebElement getPlusSavedFilters(){
        return driver.findElement(plusSavedFilters);
    }

    public void clickPlusSavedFilters(){
        getPlusSavedFilters().click();
        try{
            Thread.sleep(2000);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void clickRobertButton(){
        WebElement clickRobert = driver.findElement(myPeopleRobertButton);
        clickRobert.click();
    }

    public WebElement getDetailsTab(){
        return driver.findElement(profileDetailsTab);
    }

    public void clickProfileDetailsTab(){
        getDetailsTab().click();
    }

    public WebElement getActivityTab(){
        return driver.findElement(profileActivityTab);
    }

    public void clickProfileActivityTab(){
        getActivityTab().click();
    }

    public WebElement getRelatedTab(){
        return driver.findElement(profileRelatedTab);
    }

    public void clickProfileRelatedTab(){
        getRelatedTab().click();
    }

    public WebElement getAddPersonDropdown(){
        return driver.findElement(addPersonDropdown);
    }

    public void clickAddPersonDropdown(){
        getAddPersonDropdown().click();
    }

    public WebElement getAddPersonButton(){
        return driver.findElement(addPersonButton);
    }

    public void clickAddPersonButton(){
        getAddPersonButton().click();
    }

    public String getFirstRowName(){
        return driver.findElement(By.xpath("//tr[@class='et-tr ember-view'][1]//td[2]//span[@class='AvatarPill_text ']")).getText();
    }

    public String getFirstRowTitle(){
        return driver.findElement(By.xpath("//tr[@class='et-tr ember-view'][1]//td[3]//div[@class='TextField_text']")).getText();
    }

    public String getFirstRowCompany(){
        return driver.findElement(By.xpath("//tr[@class='et-tr ember-view'][1]//td[4]//span[@class='AvatarPill_text ']")).getText();
    }

    public String getFirstRowEmail(){
        return driver.findElement(By.xpath("//tr[@class='et-tr ember-view'][1]//td[6]//a")).getText();
    }

    public String getFirstRowTag(){
        return driver.findElement(By.xpath("//tr[@class='et-tr ember-view'][1]//td[11]//div[@data-test='textPill']")).getText();
    }







}
