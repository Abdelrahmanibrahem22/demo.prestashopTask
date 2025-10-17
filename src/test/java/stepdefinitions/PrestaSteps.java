package stepdefinitions;

import utils.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.*;
import utils.DataFaker;

public class PrestaSteps {
    SignUpPage accountPage;
    HomePage homePage;
    ProductPage productPage;
    CartPage cartPage;
    String expectedProductName;
    String actualProductName;

    @Given("User opens the PrestaShop demo site")
    public void openPrestaShop() {
        Hooks.driver.get("https://demo.prestashop.com/");
        Hooks.driver.switchTo().frame("framelive");
        homePage = new HomePage(Hooks.driver);
        accountPage = new SignUpPage(Hooks.driver);
        productPage = new ProductPage(Hooks.driver);
        cartPage = new CartPage(Hooks.driver);
    }

    @When("User creates an account")
    public void userCreatesAccount() {
        String firstName = DataFaker.getFirstName();
        String lastName = DataFaker.getLastName();
        String email = DataFaker.getEmail();
        String password = DataFaker.getPassword();

        accountPage.openSignUpPage()
                .fillAccountData(firstName, lastName, email, password)
                .submit();
    }

    @And("User searches for notebook")
    public void searchNotebook() {
        homePage.searchFor("notebook");
    }

    @And("User selects the first search result")
    public void selectFirstResult() {
        homePage.SelectTheFirstProduct();
    }
    @Then("The product should have an image")
    public void verifyTheProductImageAndGetTheproductName(){
        expectedProductName= productPage.getProductNameText().toLowerCase();
        Assert.assertTrue("Product image is missing!", productPage.hasImage());
    }
    @And("User adds the product to the cart")
    public void addToCart() {
        productPage.addToCart();
    }

    @Then("User navigates to the cart and verify the product is added")
    public void verifyCart() {
        cartPage.openCart();
        Assert.assertTrue("Product was not added to cart!", cartPage.isProductAdded());
        actualProductName=cartPage.getProductNameText();
        System.out.print(expectedProductName+""+actualProductName);
        Assert.assertTrue("Product was not added to cart!", expectedProductName.equalsIgnoreCase(actualProductName));

    }
}
