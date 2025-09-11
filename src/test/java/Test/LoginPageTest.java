package Test;

import Pages.LoginPage;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;

@Epic("Login Authentication")
@Feature("Login")
public class LoginPageTest extends BaseTest {

    PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @Test
    @Description("verify login works on Copper.com with the right credentials")
    @Story("As a registered user, I want to login with the right credentials")
    @Severity(SeverityLevel.BLOCKER)
    public void testLoginSuccessful(){

        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");

        pageObjectManager.getLoginPage().login(userEmail, password);

        String url = driver.getCurrentUrl();
        softAssert.assertTrue(url.contains("companies"), "Should redirect to Copper app after login");

        softAssert.assertAll();
    }

    @Test(description = "Verify an error message appears for invalid login when putting fake password")
    public void testLoginFailedFakePassword(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String wrongPassword = ConfigReader.get("fakepassword");

        pageObjectManager.getLoginPage().login(userEmail, wrongPassword);

        boolean isErrorDisplayed = driver.findElement(By.xpath("//div[@class='text']")).isDisplayed();
        softAssert.assertTrue(isErrorDisplayed, "Expected error message div to appear for failed login");

        softAssert.assertAll();
    }

    @Test(description = "Verify an error message appears for invalid login when putting fake useremail")
    public void testLoginFailedFakeUseremail(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("fakeuseremail");
        String wrongPassword = ConfigReader.get("password");

        pageObjectManager.getLoginPage().login(userEmail, wrongPassword);

        boolean isErrorDisplayed = driver.findElement(By.xpath("//div[@class='text']")).isDisplayed();
        softAssert.assertTrue(isErrorDisplayed, "Expected error message div to appear for failed login");

        softAssert.assertAll();
    }

    @Test(description = "Verify create account sends us to create account page")
    public void testCreateAccount(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        pageObjectManager.getLoginPage().createAccount();

        String url = driver.getCurrentUrl();
        softAssert.assertTrue(url.contains("sign_up"), "Should redirect to sign up page after clicking create an account");

        softAssert.assertAll();
    }

    @Test(description = "Verify sign in with Goggle button sends us to sign in with google page")
    public void testGoogleSignIn(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        pageObjectManager.getLoginPage().signInWithGoogle();

        boolean GoogleSignInDisplayed = driver.findElement(By.xpath("//div[@class='WHUyzc']")).isDisplayed();
        softAssert.assertTrue(GoogleSignInDisplayed, "Google Sign In Page should be displayed");

        softAssert.assertAll();
    }

    @Test
    @Description("Verify that forgot password sends us to forget password page")
    @Story("As a registered user, I would like to access the forgot password page when I forget my password")
    @Severity(SeverityLevel.CRITICAL)
    public void testForgotPassword(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        pageObjectManager.getLoginPage().clickForgotPassword();

        String url = driver.getCurrentUrl();
        softAssert.assertTrue(url.contains("password/new"),"user should be redirected to forgot password page");

        softAssert.assertAll();
    }

    @Test
    @Description("Verify a message is presented when a 'reset password' link is sent")
    @Story("As a registered user, I would like  to be sent an email to reset my password")
    @Severity(SeverityLevel.CRITICAL)
    public void sendResetPasswordLink(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        pageObjectManager.getLoginPage().sendResetPasswordLink();
        boolean resetPasswordLinkSent = driver.findElement(By.xpath("//div[text()= 'If the email address entered corresponds to an existing account, an email with reset instructions has been sent.']")).isDisplayed();
        softAssert.assertTrue(resetPasswordLinkSent, "A reset 'Password link' should be sent to the inputted registered Email");
        softAssert.assertAll();
    }
}
