package stepdefs;

import core.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

import static org.junit.Assert.assertEquals;

public class OpenCartSteps {

    private HomePage homePage;

    @Given("the user opens OpenCart")
    public void openOpenCart() {
        homePage = new HomePage(DriverManager.getDriver());
        homePage.open();
    }

    @When("^the user opens product (.*)$")
    public void openProduct(String productName) {
        homePage.openProduct(productName.trim());
    }

    @Then("^the product code should be (.*)$")
    public void validateProductCode(String expectedProductCode) {
        assertEquals(
                "El código del producto no coincide",
                expectedProductCode.trim(),
                homePage.getProductCode()
        );
    }
}
