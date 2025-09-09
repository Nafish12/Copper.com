package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddPersonPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By fullNameButton = By.xpath("//div[@class='FormFramework_wrapper FormFramework_editWrapper is-required ember-view']");
    private By firstNameField = By.xpath("//input[@placeholder='First Name']");
    private By middleNameField = By.xpath("//input[@placeholder='Middle Name']");
    private By lastNameField = By.xpath("//input[@placeholder='Last Name']");
    private By prefixField = By.xpath("//input[@placeholder='Prefix']");
    private By suffixField = By.xpath("//input[@placeholder='Suffix']");
    private By companyField = By.xpath("//input[@placeholder='Add Company']");
    private By titleField = By.xpath("//input[@placeholder='Add Title']");
    private By contactTypeFieldDropdownArrow = By.xpath("//div[@data-test='dropdownComponent']");
    private By ownerField = By.xpath("//input[@placeholder='Add Owner']");
    private By workEmailField = By.xpath("//input[@placeholder='Add Email']");
    private By workPhoneField = By.xpath("//input[@placeholder='Add Phone']");
    private By workWebsiteField = By.xpath("//input[@placeholder='Add Website']");
    private By linkedlnField = By.xpath("//input[@placeholder='Add Social']");
    private By addressStreetField = By.xpath("//input[@placeholder='Street']");
    private By addressCityField = By.xpath("//input[@placeholder='City']");
    private By addressStateField = By.xpath("//input[@placeholder='State']");
    private By addressZipCodeField = By.xpath("//input[@placeholder='Zip Code']");
    private By addressCountryField = By.xpath("//input[@placeholder='Country']");
    private By visibilityFieldDropdownArrow = By.xpath("//div[@data-test='vISIBILITYDropdown']//i");
    private By descriptionField = By.xpath("//textarea[@placeholder='Add Description']");
    private By tagsField = By.xpath("//input[@placeholder='Add Tag']");
    private By nameFieldRequiredError1 = By.cssSelector("li.FormFramework_error.u-ellipsis.ember-view");
    private By nameFieldRequiredError2 = By.cssSelector("div.FormFramework_error.u-ellipsis.ember-view");
    private By errorMessage = By.xpath("//*[contains(text(),'A first, middle, or last name is required')]");
    private By saveButton = By.xpath("//button[@data-test='btnSave']");

    public AddPersonPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getFullNameButton(){
        return driver.findElement(fullNameButton);
    }

    public void clickFullNameButton(){
        getFullNameButton().click();
    }

    public WebElement getFirstNameField() {
        return driver.findElement(firstNameField);
    }

    public WebElement getMiddleNameField() {
        return driver.findElement(middleNameField);
    }

    public WebElement getLastNameField() {
        return driver.findElement(lastNameField);
    }

    public WebElement getPrefixNameField() {
        return driver.findElement(prefixField);
    }

    public WebElement getSuffixNameField() {
        return driver.findElement(suffixField);
    }

    public WebElement getCompanyField() {
        return driver.findElement(companyField);
    }

    public WebElement getTitleField() {
        return driver.findElement(titleField);
    }

    public WebElement getContactTypeFieldDropDown() {
        return driver.findElement(contactTypeFieldDropdownArrow);
    }

    public WebElement getOwnerField() {
        return driver.findElement(ownerField);
    }

    public WebElement getWorkEmailField() {
        return driver.findElement(workEmailField);
    }

    public WebElement getworkPhoneField() {
        return driver.findElement(workPhoneField);
    }

    public WebElement getWorkWebsiteField() {
        return driver.findElement(workWebsiteField);
    }

    public WebElement getLinkedlnField() {
        return driver.findElement(linkedlnField);
    }

    public WebElement getAddressStreetField() {
        return driver.findElement(addressStreetField);
    }

    public WebElement getAddressCityField() {
        return driver.findElement(addressCityField);
    }

    public WebElement getAddressStateField() {
        return driver.findElement(addressStateField);
    }

    public WebElement getAddressZipCodeField() {
        return driver.findElement(addressZipCodeField);
    }

    public WebElement getAddressCountryField() {
        return driver.findElement(addressCountryField);
    }

    public WebElement getVisibilityFieldDropdownArrow() {
        return driver.findElement(visibilityFieldDropdownArrow);
    }

    public WebElement getDescriptionField() {
        return driver.findElement(descriptionField);
    }

    public WebElement getTagsField() {
        return driver.findElement(tagsField);
    }

    public WebElement getNameFieldRequiredError1(){
        return driver.findElement(nameFieldRequiredError1);
    }

    public WebElement getErrorMessage(){
        return driver.findElement(errorMessage);
    }

    public WebElement getSaveButton(){
        return wait.until(ExpectedConditions.elementToBeClickable(saveButton));
    }

}
