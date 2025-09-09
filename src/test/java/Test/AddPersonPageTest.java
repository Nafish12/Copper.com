package Test;

import Pages.AddPersonPage;
import Pages.PeoplePage;
import io.qameta.allure.*;
import io.qameta.allure.internal.shadowed.jackson.annotation.JsonSubTypes;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.asserts.SoftAssert;
import utils.BaseTest;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.PageObjectManager;

import java.util.List;

@Epic("People Management")
@Feature("Create a New Person")
public class AddPersonPageTest extends BaseTest {
    PageObjectManager pageObjectManager;
    SoftAssert softAssert;

    @DataProvider(name = "personData")
    public Object[][] getPersonData() {
        return new Object[][]{
                {"Kevin", "D.", "Nguyen", "Mr.", "Jr.", "IT Solutions", "Project Manager",
                        "kevinnguyen@rogers.com", "3139492012", "https://www.facebook.com/",
                        "https://www.linkedin.com/feed/", "410 J.F. Kennedy", "St-Henry",
                        "Quebec", "J9W 4B7", "Canada (CA)", "Hard Worker", "midvalue"},

//                {"Alice", "M.", "Johnson", "Ms.", "", "Tech Corp", "QA Engineer",
//                        "Alice@tech.com", "5142223333", "https://www.techcorp.com/",
//                        "https://linkedin.com/in/alicejohnson", "123 Main Street", "Montreal", "Quebec", "H2X 1Y4", "Canada (CA)",
//                        "Fast Learner", "highvalue"}
        };
    }

    @DataProvider(name="phoneNumberData")
    public Object[][] getPhoneNumberInput(){
        return new Object[][]{
                {"George","51449204563", "5144932", "2ri49@#^"}
        };
    }

    @Test(dataProvider = "personData")
    @Description("Verify that we can fill out the form as intended")
    @Severity(SeverityLevel.CRITICAL)
    public void fillAddPersonForm(String firstNameVal, String middleNameVal, String lastNameVal,
                                  String prefixVal, String suffixVal, String companyVal, String titleVal,
                                  String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                  String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                  String descriptionVal, String tagVal) throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        //First Name
        WebElement firstName = addPersonPage.getFirstNameField();
        firstName.sendKeys(firstNameVal);
        String actualFirstName = firstName.getAttribute("value");
        softAssert.assertEquals(actualFirstName, firstNameVal, "First Name input mismatch!");

        //Middle Name
        WebElement middleName = addPersonPage.getMiddleNameField();
        middleName.sendKeys(middleNameVal);
        String actualMiddleName = middleName.getAttribute("value");
        softAssert.assertEquals(actualMiddleName, middleNameVal, "Middle Name input mismatch!");

        //Last Name
        WebElement lastName = addPersonPage.getLastNameField();
        lastName.sendKeys(lastNameVal);
        String actualLastName = lastName.getAttribute("value");
        softAssert.assertEquals(actualLastName, lastNameVal, "Last Name input mismatch!");

        //Prefix
        WebElement prefix = addPersonPage.getPrefixNameField();
        prefix.sendKeys(prefixVal);
        String actualPrefix = prefix.getAttribute("value");
        softAssert.assertEquals(actualPrefix, prefixVal, "Prefix input mismatch!");

        //Suffix
        WebElement suffix = addPersonPage.getSuffixNameField();
        suffix.sendKeys(suffixVal);
        String actualSuffix = suffix.getAttribute("value");
        softAssert.assertEquals(actualSuffix, suffixVal, "Suffix input mismatch!");

        //Company
        WebElement company = addPersonPage.getCompanyField();
        company.sendKeys(companyVal);
        company.sendKeys(Keys.ENTER);
        String actualCompany = company.getAttribute("value");
        softAssert.assertEquals(actualCompany, companyVal, "Company input mismatch!");

        //Title
        WebElement title = addPersonPage.getTitleField();
        title.sendKeys(titleVal);
        String actualTitle = title.getAttribute("value");
        softAssert.assertEquals(actualTitle, titleVal, "Title input mismatch!");

        //Contact Type
        addPersonPage.getContactTypeFieldDropDown().click();
        //WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-test='potentialCustomerOptionListItem']")));
        WebElement option = driver.findElement(By.xpath("//li[@data-test='potentialCustomerOptionListItem']"));
        option.click();
        WebElement element = driver.findElement(By.xpath("//div[@data-test='dropdownComponent' and contains(., 'Potential Customer')]"));
        String actualOptionValue = element.getText();
        //System.out.println("The option value is " + actualOptionValue);
        softAssert.assertEquals(actualOptionValue, "Potential Customer", "Option input mismatch!");

        //Owner
        driver.findElement(By.cssSelector(".Typeahead_cancel")).click();
        String optionToSelect = driver.findElement(By.xpath("//li[@data-test='qaAccountOptionListItem']//div[@class='OptionListItem_text']")).getText();
        WebElement clickOption = driver.findElement(By.xpath("//li[@data-test='qaAccountOptionListItem']"));
        clickOption.click();
        WebElement ownerInputField = driver.findElement(By.cssSelector("input[data-test='assigneeInputField']"));
        String typedValue = ownerInputField.getAttribute("value");
        // System.out.println("Typed value is: " + typedValue);
        softAssert.assertEquals(typedValue, optionToSelect, "Option input mismatch!");

        //Work Email
        WebElement workEmail = addPersonPage.getWorkEmailField();
        workEmail.sendKeys(emailVal);
        String actualworkEmail = workEmail.getAttribute("value");
        softAssert.assertEquals(actualworkEmail, emailVal, "Work email input mismatch!");

        //Work Phone
        WebElement workPhone = addPersonPage.getworkPhoneField();
        workPhone.sendKeys(phoneVal);
        String actualworkPhone = workPhone.getAttribute("value");
        softAssert.assertEquals(actualworkPhone, phoneVal, "Work phone input mismatch!");

        //Work Website
        WebElement workWebsite = addPersonPage.getWorkWebsiteField();
        workWebsite.sendKeys(websiteVal);
        String actualworkWebsite = workWebsite.getAttribute("value");
        softAssert.assertEquals(actualworkWebsite, websiteVal, "Work website input mismatch!");

        //Work Linkedln
        WebElement workLinkedkn = addPersonPage.getLinkedlnField();
        workLinkedkn.sendKeys(linkedinVal);
        String actualworkLinkedkn = workLinkedkn.getAttribute("value");
        softAssert.assertEquals(actualworkLinkedkn, linkedinVal, "Work linkedkn input mismatch!");

        //Street
        WebElement street = addPersonPage.getAddressStreetField();
        street.sendKeys(streetVal);
        String actualstreet = street.getAttribute("value");
        softAssert.assertEquals(actualstreet, streetVal, "Street input mismatch!");

        //City
        WebElement city = addPersonPage.getAddressCityField();
        city.sendKeys(cityVal);
        String actualcity = city.getAttribute("value");
        softAssert.assertEquals(actualcity, cityVal, "City input mismatch!");

        //State
        WebElement state = addPersonPage.getAddressStateField();
        state.sendKeys(stateVal);
        String actualstate = state.getAttribute("value");
        softAssert.assertEquals(actualstate, stateVal, "State input mismatch!");

        //Zip Code
        WebElement zipCode = addPersonPage.getAddressZipCodeField();
        zipCode.sendKeys(zipVal);
        String actualzipCode = zipCode.getAttribute("value");
        softAssert.assertEquals(actualzipCode, zipVal, "Zip Code input mismatch!");

        //Country
        WebElement country = addPersonPage.getAddressCountryField();
        country.sendKeys(countryVal);
        country.sendKeys(Keys.ENTER);
        WebElement countryInputField = driver.findElement(By.cssSelector("input[data-test='addressCountryInputField']"));
        String countryValue = countryInputField.getAttribute("value");
        System.out.println("Country name: "+ countryValue);
        softAssert.assertEquals(countryValue, countryVal, "Country input mismatch");

        //Visibility
        WebElement visibility = addPersonPage.getVisibilityFieldDropdownArrow();
        visibility.click();
        driver.findElement(By.xpath("//div[@data-global-tooltip-label='Individuals']")).click();
        System.out.println(driver.findElement(By.xpath("//div[@data-test='vISIBILITYDropdown']//div[@data-test='dropdownComponent']")).getText());

        //Description
        WebElement description = addPersonPage.getDescriptionField();
        description.sendKeys(descriptionVal);
        String actualdescription = description.getAttribute("value");
        softAssert.assertEquals(actualdescription, descriptionVal, "Description input mismatch!");

        //Tags
        WebElement tag = addPersonPage.getTagsField();
        tagVal = tagVal.substring(0,1).toUpperCase() + tagVal.substring(1);
        tag.sendKeys(tagVal);
        driver.findElement(By.xpath("//li[@data-test='newTag\""+tagVal+"\"OptionListItem']")).click();
        String actualtag = driver.findElement(By.xpath("//div[@data-test='tagName']")).getText();
        System.out.println(actualtag);

        softAssert.assertEquals(actualtag, tagVal, "Tag input mismatch!");

        WebElement saveButton = driver.findElement(By.xpath("//button[@data-test='btnSave']"));
        saveButton.click();
        Thread.sleep(2000);
        softAssert.assertAll();
    }

    //Verify the person is in the list of People
    @Test(dataProvider = "personData")
    @Description("verify that the person was added correctly into the people's list")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAPersonInformation(String firstNameVal, String middleNameVal, String lastNameVal,
                                  String prefixVal, String suffixVal, String companyVal, String titleVal,
                                  String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                  String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                  String descriptionVal, String tagVal) throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        boolean personHasBeenAdded = false;
        String contactTypeVal = "Potential Customer";

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();

        WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table//tbody")));
        List<WebElement> rows = table.findElements(By.tagName("tr"));


        for(int i = 0; i< rows.size();i++) {
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            String name = cells.get(1).findElement(By.cssSelector(".AvatarPill_text ")).getText();
            if (name.equals(prefixVal + " " + firstNameVal + " " + middleNameVal + " " + lastNameVal + ", " + suffixVal)) {
                String title = cells.get(2).getText();
                if (title.equals(titleVal)) {
                    String company = cells.get(3).findElement(By.cssSelector(".AvatarPill_text")).getText();
                    if (company.equals(companyVal)) {
                        String email = cells.get(5).getText();
                        if (email.equals(emailVal)) {
                            String contactType = cells.get(6).getText();
                            if (contactType.equals(contactTypeVal)) {
                                String tag = cells.get(10).getText();
                                if (tag.equals(tagVal)) {
                                    personHasBeenAdded = true;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        softAssert.assertTrue(personHasBeenAdded, "Person should be found in the list of People");
        softAssert.assertAll();
    }

    //Submit Empty form
    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Submit an Empty form and see if theres an error message")
    public void submitEmptyForm() throws InterruptedException{
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-test='btnSave']")));
        //WebElement saveButton = driver.findElement(By.xpath("//button[@data-test='btnSave']"));
        Thread.sleep(2000);
        saveButton.click();
        boolean errorMessageDisplayed = addPersonPage.getErrorMessage().isDisplayed();
        System.out.println(errorMessageDisplayed);
        softAssert.assertTrue(errorMessageDisplayed, "An Error message should be displayed");
        softAssert.assertAll();
    }

    //Fill out first name only and submit
    @Test(dataProvider = "personData")
    @Story("As an admin, I want to create a new person using only a first name")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify if a new person can be created from filling out the first name only")
    public void fillFirstNameAndSubmit(String firstNameVal, String middleNameVal, String lastNameVal,
                                       String prefixVal, String suffixVal, String companyVal, String titleVal,
                                       String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                       String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                       String descriptionVal, String tagVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement firstName = addPersonPage.getFirstNameField();
        firstName.sendKeys(firstNameVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertTrue(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }

    //Fill out middle name only and submit
    @Test(dataProvider = "personData")
    @Story("As an admin, I want to create a new person using only a middle name")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify if a new person can be created from filling out the middle name only")
    public void fillMiddleNameAndSubmit(String firstNameVal, String middleNameVal, String lastNameVal,
                                       String prefixVal, String suffixVal, String companyVal, String titleVal,
                                       String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                       String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                       String descriptionVal, String tagVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement middleName = addPersonPage.getMiddleNameField();
        middleName.sendKeys(middleNameVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertTrue(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }

    //Fill out last name only and submit
    @Test(dataProvider = "personData")
    @Story("As an admin, I want to create a new person using only a last name")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify if a new person can be created from filling out the last name only")
    public void fillLastNameAndSubmit(String firstNameVal, String middleNameVal, String lastNameVal,
                                        String prefixVal, String suffixVal, String companyVal, String titleVal,
                                        String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                        String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                        String descriptionVal, String tagVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement lastName = addPersonPage.getLastNameField();
        lastName.sendKeys(lastNameVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertTrue(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }


    //Verify person is on the list of People
    @Test(dataProvider = "personData")
    @Description("Verify the person added is on the list of people and that all the fields besides Person and Contact Type is empty")

    public void VerifyPersonAdded(String firstNameVal, String middleNameVal, String lastNameVal,
                                  String prefixVal, String suffixVal, String companyVal, String titleVal,
                                  String emailVal, String phoneVal, String websiteVal, String linkedinVal,
                                  String streetVal, String cityVal, String stateVal, String zipVal, String countryVal,
                                  String descriptionVal, String tagVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();
        boolean foundPerson = false;

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();

        WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table//tbody")));
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        //System.out.println(people.size());

        for(int i = 0; i< rows.size();i++){
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            String name = cells.get(1).findElement(By.cssSelector(".AvatarPill_text ")).getText();
            if(name.equals(firstNameVal) || name.equals(middleNameVal) || name.equals(lastNameVal)){
                String title = cells.get(2).getText();
                if(title.isEmpty()){
                    String company = cells.get(3).getText();
                    if(company.isEmpty()){
                        String email = cells.get(5).getText();
                        if(email.isEmpty()){
                            String contactType = cells.get(6).getText();
                            if(contactType.equals("Potential Customer")){
                                String tag = cells.get(10).getText();
                                if(tag.isEmpty()){
                                    foundPerson = true;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            continue;
        }
        softAssert.assertTrue(foundPerson, "Person should be in the list of People");
        softAssert.assertAll();
    }

    //Verify phone input does not exceed 10 digits
    @Test(dataProvider = "phoneNumberData")
    @Story("As an admin, when creating a new person, I should be able to input a maximum of 10 digits in the work phone input")
    @Description("Verify phone input allows a maximum of 10 digits")
    @Severity(SeverityLevel.MINOR)
    public void phoneMax10Digits(String firstName, String above10digitsVal, String under10digitsVal, String nonNumericalVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement lastName = addPersonPage.getLastNameField();
        lastName.sendKeys(firstName);

        WebElement workPhone = addPersonPage.getworkPhoneField();
        workPhone.sendKeys(above10digitsVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertFalse(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }

    //Verify phone input is not less than 10 digits
    @Test(dataProvider = "phoneNumberData")
    @Story("As an admin, when creating a new person, I should be able to input a 10 digits in the work phone input and not less")
    @Description("Verify phone input allows 10 digits and not less")
    @Severity(SeverityLevel.MINOR)
    public void phoneNoLessThan10Digits(String firstName, String above10digitsVal, String under10digitsVal, String nonNumericalVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement lastName = addPersonPage.getLastNameField();
        lastName.sendKeys(firstName);

        WebElement workPhone = addPersonPage.getworkPhoneField();
        workPhone.sendKeys(under10digitsVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertFalse(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }

    //Verify phone input does not take anything else but numerical values
    @Test(dataProvider = "phoneNumberData")
    @Story("As an admin, when creating a new person, I should be able to input numerical values only in the work phone input")
    @Description("Verify phone input numerical values only")
    @Severity(SeverityLevel.MINOR)
    public void phoneNumericalValuesOnly(String firstName, String above10digitsVal, String under10digitsVal, String nonNumericalVal){
        pageObjectManager = new PageObjectManager(driver);
        softAssert = new SoftAssert();

        String userEmail = ConfigReader.get("useremail");
        String password = ConfigReader.get("password");
        pageObjectManager.getLoginPage().login(userEmail, password);

        PeoplePage peoplePage = pageObjectManager.getPeoplePage();
        AddPersonPage addPersonPage = pageObjectManager.getAddPersonPage();
        peoplePage.clickPeople();
        peoplePage.clickAddPersonDropdown();
        peoplePage.clickAddPersonButton();

        WebElement lastName = addPersonPage.getLastNameField();
        lastName.sendKeys(firstName);

        WebElement workPhone = addPersonPage.getworkPhoneField();
        workPhone.sendKeys(nonNumericalVal);

        WebElement saveButton = addPersonPage.getSaveButton();
        saveButton.click();

        boolean personCreatedMessage = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.Toast_text"))).isDisplayed();
        softAssert.assertFalse(personCreatedMessage, "There should be a message displaying person is created");

        softAssert.assertAll();
    }

}
