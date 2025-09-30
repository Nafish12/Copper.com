package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TasksPage{

    private WebDriver driver;
    private WebDriverWait wait;

    private By tasks = By.xpath("#/browse/list/tasks/default");

    public TasksPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getTasks(){
        return driver.findElement(tasks);
    }

}
