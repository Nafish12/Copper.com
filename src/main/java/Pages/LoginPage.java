package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By googleSignIn = By.xpath("//a[@class='google_signin_button']");
    private By userEmailField = By.id("user_email");
    private By passwordField = By.id("user_password");
    private By nextButton = By.className("aue_cta_button");
    private By createAccountLink = By.cssSelector(".signup_link");
    private By forgotPasswordLink = By.cssSelector(".forgot_password");
    private By signInButton = By.xpath("//input[@class='aue_cta_button']");
    private By resetPasswordEmail = By.cssSelector(".text_field");
    private By sendResetInstructionsButton = By.cssSelector(".aue_cta_button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String userEmail, String password){
        try{
            driver.findElement(userEmailField).sendKeys(userEmail);
            driver.findElement(nextButton).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(passwordField)).sendKeys(password);
            driver.findElement(signInButton).click();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void createAccount(){
        driver.findElement(createAccountLink).click();
    }

    public void signInWithGoogle(){
        driver.findElement(googleSignIn).click();
    }

    public void clickForgotPassword(){
        try{
            driver.findElement(userEmailField).sendKeys(ConfigReader.get("useremail"));
            driver.findElement(nextButton).click();
            driver.findElement(forgotPasswordLink).click();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void sendResetPasswordLink(){
        clickForgotPassword();
        WebElement resetPasswordEmailField = driver.findElement(resetPasswordEmail);
        resetPasswordEmailField.sendKeys(ConfigReader.get("useremail"));
        driver.findElement(sendResetInstructionsButton).click();
    }

}
