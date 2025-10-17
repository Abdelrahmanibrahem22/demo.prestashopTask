package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(css = "[class='js-qv-product-cover img-fluid']")
    private WebElement productImage;

    @FindBy(css = "[class='h1']")
    private WebElement productName;

    @FindBy(xpath = "//button[@type='submit' and @data-button-action='add-to-cart']")
    private WebElement addToCartButton;


    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasImage() {
        waitForVisibility(productImage);
        return productImage.isDisplayed();
    }

    public ProductPage addToCart() {
        waitForClickable(addToCartButton);
        addToCartButton.click();
        return this;
    }
    public String getProductNameText(){

        return productName.getText();
    }
}
