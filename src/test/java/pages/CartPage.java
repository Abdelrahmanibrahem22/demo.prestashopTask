package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//a[contains(. , 'Proceed to checkout')]")
    private WebElement goToCartButton;

    @FindBy(css = ".cart-item")
    private List<WebElement> productsInCart;

    @FindBy(css = "[class='product-line-info']")
    private WebElement productName;
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage openCart() {
        waitForClickable(goToCartButton);
        goToCartButton.click();
        return this;
    }

    public boolean isProductAdded() {
        return !productsInCart.isEmpty();
    }

    public String getProductNameText(){

        return productName.getText();
    }
}
