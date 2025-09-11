package utils;

import Pages.*;
import org.openqa.selenium.WebDriver;

public class PageObjectManager{

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private SearchBarPart searchBarPart;
    private PeoplePage peoplePage;
    private AddPersonPage addPersonPage;
    private LogoutPart logoutPart;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }

    public LoginPage getLoginPage(){
        if(loginPage == null){
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

    public DashboardPage getDashboardPage(){
        if(dashboardPage == null){
            dashboardPage = new DashboardPage(driver);
        }
        return dashboardPage;
    }

    public SearchBarPart getSearchBarPart(){
        if(searchBarPart == null){
            searchBarPart = new SearchBarPart(driver);
        }
        return searchBarPart;
    }

    public PeoplePage getPeoplePage(){
        if(peoplePage == null){
            peoplePage = new PeoplePage(driver);
        }
        return peoplePage;
    }

    public AddPersonPage getAddPersonPage(){
        if(addPersonPage == null){
            addPersonPage = new AddPersonPage(driver);
        }
        return addPersonPage;
    }

    public LogoutPart getLogoutPart(){
        if(logoutPart == null){
            logoutPart = new LogoutPart(driver);
        }
        return logoutPart;
    }

}
