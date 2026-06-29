package stepDefinition;

import Utils.TestContextSetup;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;

public class OfferPageStepDefinition {

  public OffersPage offersPage;
//  public PageObjectManager pageObjectManager;
  public TestContextSetup testContextSetup;// this instance has knowledge about the driver and common methods that are called by different stepdefinitions
  public String offerPageProductName;
  LandingPage landingPage;

  public OfferPageStepDefinition(TestContextSetup testContextSetup){
    this.testContextSetup = testContextSetup;
  }
// (.+) is used to provide the parameterized values using selenium outline
  @Then("^User searched for the (.+) shortname in the Offers page$")
  public void user_searched_for_the_same_shortname_in_the_offers_page(String shortName)
      throws InterruptedException {

    landingPage = testContextSetup.pageObjectManager.getLandingPage();
    landingPage.goToTopDealsPage();

    switchToOfferPage();

    offersPage = testContextSetup.pageObjectManager.getOfferPage();
    offersPage.searchItem(shortName);
    offerPageProductName = offersPage.getProductName();
  }
  public void switchToOfferPage(){

    //check if you are already switched to the offer page
//    pageObjectManager = new PageObjectManager(testContextSetup.driver);
      testContextSetup.genericUtils.switchWindowToChild();
//      System.out.println("THe window is switched here");


  }

  @Then("validate product name in offers page matches with Landing Page")
  public void user_searched_for_shortname_and_extracted_actualname_of_product(){
//    offersPage = testContextSetup.pageObjectManager.offersPage;
    Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
  }
}
