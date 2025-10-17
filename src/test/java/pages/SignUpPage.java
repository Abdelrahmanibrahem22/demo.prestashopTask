package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignUpPage extends BasePage {

    @FindBy(id = "_desktop_user_info")
    private WebElement signInBtn;

    @FindBy(xpath = "//a[@data-link-action='display-register-form']")
    private WebElement createAccountLink;

    @FindBy(id = "field-id_gender-1")
    private WebElement Socialtitle;

    @FindBy(id = "field-firstname")
    private WebElement firstNameField;

    @FindBy(id = "field-lastname")
    private WebElement lastNameField;

    @FindBy(id = "field-email")
    private WebElement emailField;

    @FindBy(id = "field-password")
    private WebElement passwordField;

    @FindBy(name = "psgdpr")
    private WebElement agreeTerms;
    @FindBy(name = "customer_privacy")
    private WebElement customerPrivacy;
    @FindBy(css = "button[type='submit']")
    private WebElement saveBtn;

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public SignUpPage openSignUpPage() {
        waitForClickable(signInBtn);
        signInBtn.click();
        waitForClickable(createAccountLink);
        createAccountLink.click();
        return this;
    }

    public SignUpPage fillAccountData(String fName, String lName, String email, String password) {
        waitForVisibility(firstNameField);
        firstNameField.sendKeys(fName);
        lastNameField.sendKeys(lName);
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        agreeTerms.click();
        customerPrivacy.click();
        return this;
    }

    public void submit() {
        waitForClickable(saveBtn);
        saveBtn.click();
    }
}
