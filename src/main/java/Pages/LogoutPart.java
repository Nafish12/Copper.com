package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPart {
    private WebDriver driver;
    private WebDriverWait wait;

    private By profileIconButton = By.cssSelector(".LeftNavigation_company-selector-btn");
    private By logoutButton = By.xpath("//div[@class='LeftNavigation_Menu inline workspace']/ul[4]//button");

    public LogoutPart(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getProfileIconButton(){
        return driver.findElement(profileIconButton);
    }

    public WebElement getLogoutButton(){
        return driver.findElement(logoutButton);
    }

    public void clickProfileIcon(){
        WebElement clickProfileButton = getProfileIconButton();
        clickProfileButton.click();
    }

    public void clickLogout(){
        WebElement clickLogoutButton = getLogoutButton();
        clickLogoutButton.click();
    }

}
