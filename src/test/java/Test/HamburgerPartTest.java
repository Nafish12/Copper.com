package Test;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import utils.ConfigReader;
import utils.PageObjectManager;

public class HamburgerPartTest extends BaseTest {
    PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @Test(description = "Verify hamburger closes")
    public void testClosingHamburgerMenu(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        //before clicking
        WebElement beforeClick = driver.findElement(By.xpath("//div[@class='LeftNavigation_tooltip-wrapper']"));
        String classNameBeforeClick = beforeClick.getAttribute("data-global-tooltip-is-enabled");
        driver.findElement(By.cssSelector("button.LeftNavigation_expand-toggle-btn")).click();
        try{
            Thread.sleep(2000);
            //after clicking
            WebElement afterClick = driver.findElement(By.xpath("//div[@class='LeftNavigation_tooltip-wrapper']"));
            String classNameAfterClick = beforeClick.getAttribute("data-global-tooltip-is-enabled");
            softAssert.assertNotEquals(classNameAfterClick,classNameBeforeClick,"Their boolean value should not be the same");
            softAssert.assertAll();
            Thread.sleep(2000);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Test(description = "Verify hamburger closes")
    public void testCloseAndOpenHamburgerMenu(){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        driver.findElement(By.cssSelector("button.LeftNavigation_expand-toggle-btn")).click();
        //before clicking
        WebElement beforeClick = driver.findElement(By.xpath("//div[@class='LeftNavigation_tooltip-wrapper']"));
        String classNameBeforeClick = beforeClick.getAttribute("data-global-tooltip-is-enabled");
        driver.findElement(By.cssSelector("button.LeftNavigation_expand-toggle-btn")).click();
        try{
            Thread.sleep(2000);
            //after clicking
            WebElement afterClick = driver.findElement(By.xpath("//div[@class='LeftNavigation_tooltip-wrapper']"));
            String classNameAfterClick = afterClick.getAttribute("data-global-tooltip-is-enabled");
            softAssert.assertNotEquals(classNameBeforeClick,classNameAfterClick,"Their boolean value should not be the same");
            softAssert.assertAll();
            Thread.sleep(2000);
        }catch(Exception e){
            e.printStackTrace();
        }
        //after clicking

    }

}
