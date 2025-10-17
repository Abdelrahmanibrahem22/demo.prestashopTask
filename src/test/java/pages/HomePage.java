package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(name = "s")
    private WebElement searchBox;

    @FindBy(xpath = "//div[@class='js-product product col-xs-12 col-sm-6 col-xl-3'][1]")
    private WebElement firstProduct;
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage searchFor(String keyword) {
        waitForVisibility(searchBox);
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchBox.sendKeys(Keys.ENTER);
        return this;
    }
    public ProductPage SelectTheFirstProduct(){

        waitForVisibility(firstProduct);
        firstProduct.click();
        return new ProductPage(driver);
    }
}
