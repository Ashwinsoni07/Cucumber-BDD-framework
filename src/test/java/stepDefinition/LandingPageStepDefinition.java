package stepDefinition;

import Utils.TestContextSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.io.IOException;
import org.testng.Assert;
import pageObjects.LandingPage;

public class LandingPageStepDefinition {

  TestContextSetup testContextSetup;// this instance has knowledge about the driver and common methods that are called by different stepdefinitions
  LandingPage landingPage;
  public LandingPageStepDefinition(TestContextSetup testContextSetup){

    this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
    this.testContextSetup = testContextSetup;

  }// whenever any feature is run it executes the constructor first and which is why the instance of the testContext class is added as a parameters in constructor

  @Given("User is on GreenCart Landing Page")
  public void user_is_on_green_cart_landing_page() throws IOException {
    Assert.assertTrue(landingPage.getLandingPageTitle().contains("GreenKart"));
  }
  // Adding ^ at begining and $ at the end help understanding the values as parameterized.
  @When("^User search with ShortName (.+) and extracted the actual name of the product$")
  public void user_search_with_short_name_and_extracted_the_actual_name_of_the_product(
      String shortName) throws InterruptedException {

    landingPage.searchItem(shortName);
    Thread.sleep(2000);
    testContextSetup.landingPageProductName = landingPage.getProductName();//Split method returns an array after splitting via "-"
    System.out.println(testContextSetup.landingPageProductName + " is extracted from the Homepage");
  }

  @When("Added {string} items to the selected product to the cart")
  public void added_items_to_the_selected_product_to_the_cart(String count)
      throws InterruptedException {

    landingPage.increaseItemQuantity(count);
    landingPage.addProductToCart();
    testContextSetup.quantityLandingPage = count;
    landingPage.goToCheckoutPage();
    Thread.sleep(2000);

  }

}
