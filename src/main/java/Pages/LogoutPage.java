package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By profileIconButton = By.cssSelector(".LeftNavigation_company-selector-btn");
    private By logoutButton = By.xpath("//div[@class='LeftNavigation_Menu inline workspace']/ul[4]//button");
}
