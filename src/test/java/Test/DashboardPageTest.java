package Test;

import Pages.DashboardPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;
import org.testng.annotations.Test;
import java.time.Duration;

public class DashboardPageTest extends BaseTest {
    PageObjectManager pageObjectManager;
    SoftAssert softAssert;


    @Test(description="Verify that the subscribe button brings us to subscribe page")
    public void subscribe(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();
        dashboardPage.pressSubscribe();
        //wait until an element of the subscription page appears
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ModalHeader_breadcrumbLabel.is-selected")));

        String currentURL = driver.getCurrentUrl();

        softAssert.assertEquals(currentURL, "https://app.copper.com/companies/588987/app#/purchase/purchase-plan/activate", "The subscribe button should direct us to the subscription page");
        softAssert.assertAll();
    }

    @Test(description="Verify connect to google button brings us to the connect to google page")
    public void connectToGoogle(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();

        // Store the current window handle (main tab)
        String originalWindow = driver.getWindowHandle();
        dashboardPage.pressConnectToGoogle();

        // Wait until the number of window handles increases to 2
        wait.until(driver -> driver.getWindowHandles().size() > 1);
        int count = driver.getWindowHandles().size();

        softAssert.assertEquals(count, 2, "we should be redirected to connect with a google account page");
        softAssert.assertAll();
    }

    @Test(description="Verify if create New Person button works from the plus button on the right hand side")
    public void PlusNewPerson(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();
        dashboardPage.clickPlusNewPerson();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Person']")));
        boolean NewPersonFormDisplayed = driver.findElement(By.xpath("//div[text()='Add a New Person']")).isDisplayed();

        softAssert.assertTrue(NewPersonFormDisplayed,"Add a new Person form should appear");
        softAssert.assertAll();
    }

    @Test(description="Verify if create New Person button works from the plus button on the right hand side")
    public void PlusNewCompany(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();
        dashboardPage.clickPlusNewCompany();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Company']")));
        boolean NewCompanyFormDisplayed = driver.findElement(By.xpath("//div[text()='Add a New Company']")).isDisplayed();

        softAssert.assertTrue(NewCompanyFormDisplayed,"Add a new Company form should appear");
        softAssert.assertAll();
    }

    @Test(description="Verify if create New Person button works from the plus button on the right hand side")
    public void PlusNewTask(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();
        dashboardPage.clickPlusNewTask();
        WebElement delay = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Add a New Task']")));
        boolean NewTaskFormDisplayed = driver.findElement(By.xpath("//div[text()='Add a New Task']")).isDisplayed();

        softAssert.assertTrue(NewTaskFormDisplayed,"Add a new Task form should appear");
        softAssert.assertAll();
    }

    @Test(description = "Notification drawer should open when clickin notification icon")
    public void openNotificationDrawer(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        DashboardPage dashboardPage = pageObjectManager.getDashboardPage();
        dashboardPage.clickNotificationIcon();


    }

}


