package stepDefinition;

import Utils.TestContextSetup;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.CheckoutPage;

public class CheckoutStepDefinition {

  TestContextSetup testContextSetup;// this instance has knowledge about the driver and common methods that are called by different stepdefinitions
  public CheckoutPage checkoutPage;

  // whenever any feature is run it executes the constructor first and which is why the instance of the testContext class is added as a parameters in constructor

  public CheckoutStepDefinition(TestContextSetup testContextSetup){
    this.testContextSetup = testContextSetup;
    this.checkoutPage = testContextSetup.pageObjectManager.getCheckoutPage();
  }

// Adding ^ at begining and $ at the end help understanding the values as parameterized.


  @Then("User proceeds to the checkout Page and validate the name of item in the checkout page")
  public void user_proceeds_to_the_checkout_page_and_validate_the_name_of_item_in_the_checkout_page() {

    Assert.assertEquals(testContextSetup.landingPageProductName,checkoutPage.getProductName());
  }

  @Then("verify if user can see promocode apply button and Place the order button is displayed.")
  public void verify_if_user_can_see_promocode_apply_button_and_place_the_order_button_is_displayed() {

    Assert.assertTrue(checkoutPage.checkPromoCode());

    Assert.assertTrue(checkoutPage.verifyPlaceOrder());

  }

  @Then("Verify if the quantity on checkout page matches with the landing page")
  public void verify_if_the_quantity_on_checkout_page_matches_with_the_landing_page(){
    Assert.assertEquals(testContextSetup.quantityLandingPage,checkoutPage.getCheckoutQuantity());
  }

}
