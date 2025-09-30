package Test;

import Pages.LogoutPart;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.devtools.v85.page.Page;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;

import java.time.Duration;

@Epic("Login Authentication")
@Feature("Logout")
public class LogoutPartTest extends BaseTest {
    //PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @Test
    @Description("Verify Logout process works")
    @Story("As a uregistered user, I would like to logout and have my session closed")
    @Severity(SeverityLevel.BLOCKER)
    public void logout() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");

        pageObjectManager.getLoginPage().login(userEmail, password);

        LogoutPart logoutPart = pageObjectManager.getLogoutPart();
        logoutPart.clickProfileIcon();
        logoutPart.clickLogout();

        boolean logoutSuccessMessage = driver.findElement(By.xpath("//div[text()='Signed out successfully.']")).isDisplayed();
        softAssert.assertTrue(logoutSuccessMessage, "Error Message should be displayed");
        softAssert.assertAll();
    }

    @Test
    @Description("Verify user can not go back to webpage after logging out")
    @Story("As a registered user, I would like to logout and not be able to go back on the webpage without logging")
    @Severity(SeverityLevel.CRITICAL)
    public void goBackAfterLogout() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");

        pageObjectManager.getLoginPage().login(userEmail, password);

        LogoutPart logoutPart = pageObjectManager.getLogoutPart();
        logoutPart.clickProfileIcon();
        logoutPart.clickLogout();

        driver.navigate().back();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        String currentURL = driver.getCurrentUrl();
        softAssert.assertEquals(currentURL, "https://app.copper.com/users/sign_in", "User should remain in Login Page");
        softAssert.assertAll();
    }
}
