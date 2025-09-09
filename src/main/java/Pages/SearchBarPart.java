package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchBarPart {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchField = By.xpath("//input[@placeholder='Search by name, email, domain or phone number']");
    private By everythingTab = By.xpath("//li[@class='Alloy-NavigationSelectorButton is-checked']");
    private By peopleTab = By.xpath("//li[@class='Alloy-NavigationSelectorButton '][1]");
    private By companiesTab = By.xpath("//li[@class='Alloy-NavigationSelectorButton '][2]");
    private By pipelineRecordsTab = By.xpath("//li[@class='Alloy-NavigationSelectorButton '][3]");
    private By tasksTab= By.xpath("//li[@class='Alloy-NavigationSelectorButton '][4" +
            "]");

    public SearchBarPart(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    WebElement getSearchField(){
        return driver.findElement(searchField);
    }

    public void searchPerson(String name){
        WebElement search = getSearchField();
        search.clear();
        search.sendKeys(name);
        search.sendKeys(Keys.ENTER);
    }

    public void clickEverythingTab(){
        WebElement clickEverythingTab = driver.findElement(everythingTab);
        clickEverythingTab.click();
    }

    public void clickPeopleTab(){
        WebElement clickPeopleTab = driver.findElement(peopleTab);
        clickPeopleTab.click();
    }

    public void clickCompaniesTab(){
        WebElement clickCompaniesTab = driver.findElement(companiesTab);
        clickCompaniesTab.click();
    }

    public void clickPipeLineRecordsTab(){
        WebElement clickPipeLineRecordsTab = driver.findElement(pipelineRecordsTab);
        System.out.println(clickPipeLineRecordsTab);
        clickPipeLineRecordsTab.click();
    }

    public void clickTasksTab(){
        WebElement clickTasksTab = driver.findElement(tasksTab);
        System.out.println(clickTasksTab.getText());
        clickTasksTab.click();
    }
}
