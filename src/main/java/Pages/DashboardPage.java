package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//This page is about all elements common in each page such as hamburger menu, search field and connect to Google button
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By connectToGoogle = By.cssSelector("button.Btn.Btn-brandPurplePrimary.ember-view");
    private By subscribeButton = By.cssSelector(".PurchasePlanButton.Btn.Btn-cta.ember-view");
    private By plusButton = By.cssSelector(".Alloy-Icon.Alloy-Icon-dark.Button-toggle");
    private By plusNewPerson = By.cssSelector(".js-optionItem.OptionListItem.has-icon.ember-view");
    private By plusNewCompany = By.xpath("//li[@data-test='organizationOptionListItem']");
    private By plusNewTask = By.xpath("//li[@data-test='taskOptionListItem']");
    private By notificationIcon = By.cssSelector(".md-notifications");
    private By hamburgerMenu = By.cssSelector("button.LeftNavigation_expand-toggle-btn");
    private By profileIcon = By.cssSelector(".LeftNavigation_company-selector-btn");
    private By createNewButton = By.cssSelector(".LeftNavigation_create");
    private By createNewPerson = By.xpath("//button[@class='LeftNavigation_Menu-option'][1]");
    private By createNewCompany = By.xpath("//button[@class='LeftNavigation_Menu-option'][2]");
    private By createNewTask = By.xpath("//button[@class='LeftNavigation_Menu-option'][3]");
    private By feed = By.cssSelector("#ember11");
    private By tasks = By.cssSelector("#ember13");
    private By pipelinesDropdownIcon = By.cssSelector("#Alloy-IconButton-ember15");
    private By createPipelineButton = By.cssSelector("#ember766");
    private By companies = By.cssSelector("#ember25");
    private By toolsDropdownIcon = By.cssSelector("#Alloy-IconButton-ember27");
    private By automations = By.cssSelector("#ember815");
    private By forms = By.cssSelector("#ember817");
    private By myTrackedEmail = By.cssSelector("#ember819");
    private By customReports = By.cssSelector("#ember821");
    private By inviteUsers = By.xpath("//div[@class='LeftNavigation_tooltip-wrapper'][1]//button[@data-test='leftNavInviteUsers']");
    private By help = By.cssSelector("div#ember38 button");


    public DashboardPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getConnectToGoogleButton(){
        return driver.findElement(connectToGoogle);
    }

    public WebElement getSubscribeButton(){
        return driver.findElement(subscribeButton);
    }

    public WebElement getPlusButton(){
        return driver.findElement(plusButton);
    }

    public WebElement getPlusNewPerson(){
        return driver.findElement(plusNewPerson);
    }

    public WebElement getPlusNewCompany(){
        return driver.findElement(plusNewCompany);
    }

    public WebElement getPlusNewTask(){
        return driver.findElement(plusNewTask);
    }

    public WebElement getNotificationIcon(){
        return driver.findElement(notificationIcon);
    }

    public WebElement getHamburgerIcon(){
        return driver.findElement(hamburgerMenu);
    }

    public WebElement getProfileIcon(){
        return driver.findElement(profileIcon);
    }

    public WebElement getCreateNewButton(){
        return driver.findElement(createNewButton);
    }

    public WebElement getCreateNewPerson(){
        return driver.findElement(createNewPerson);
    }

    public WebElement getCreateNewCompany(){
        return driver.findElement(createNewCompany);
    }

    public WebElement getCreateNewTask(){
        return driver.findElement(createNewTask);
    }

    public WebElement getFeed(){
        return driver.findElement(feed);
    }

    public WebElement getTasks(){
        return driver.findElement(tasks);
    }

    public WebElement getPipelinesDropdownIcon(){
        return driver.findElement(pipelinesDropdownIcon);
    }

    public WebElement getCreatePipelineButton(){
        return driver.findElement(createPipelineButton);
    }

    public WebElement getCompanies(){
        return driver.findElement(companies);
    }

    public WebElement getToolsDropdownIcon(){
        return driver.findElement(toolsDropdownIcon);
    }

    public WebElement getAutomations(){
        return driver.findElement(automations);
    }

    public WebElement getForms(){
        return driver.findElement(forms);
    }

    public WebElement getMyTrackedEmail(){
        return driver.findElement(myTrackedEmail);
    }

    public WebElement getCustomReports(){
        return driver.findElement(customReports);
    }

    public WebElement getInviteUsers(){
        return driver.findElement(inviteUsers);
    }

    public WebElement getHelp(){
        return driver.findElement(help);
    }

    public void closeHamburgerMenu(){
        getHamburgerIcon().click();
    }



    public void pressSubscribe(){
        getSubscribeButton().click();
    }

    public void pressConnectToGoogle(){
        getConnectToGoogleButton().click();
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".Alloy-Modal_confirmButton.Btn.Btn-brandPurplePrimary.ember-view")));
        element.click();
    }

    public void clickPlus(){
        getPlusButton().click();
    }

    public void clickPlusNewPerson(){
        clickPlus();
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(plusNewPerson));
        form.click();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Person']")));
    }

    public void clickPlusNewCompany(){
        clickPlus();
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(plusNewCompany));
        form.click();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Company']")));
    }

    public void clickPlusNewTask(){
        clickPlus();
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(plusNewTask));
        form.click();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Task']")));
    }

    public void clickNotificationIcon(){
        getNotificationIcon().click();
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".NotificationsDrawer_title")));
    }


}
