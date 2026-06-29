package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

  WebDriver driver;

  public CheckoutPage(WebDriver driver){
    this.driver = driver;
  }
  private By productName = By.cssSelector("p.product-name");
  private By promoButton = By.xpath("//button[contains(text(),'Apply')]");
  private By placeOrderButton = By.xpath("//button[contains(text(),'Place Order')]");
  private By checkoutQuantity = By.cssSelector("p[class='quantity']");

  public boolean checkPromoCode(){
    return driver.findElement(promoButton).isDisplayed();
  }

//  public void viewCart(){
//    driver.findElement(cartIcon).click();
//  }


  public boolean verifyPlaceOrder(){

    return driver.findElement(placeOrderButton).isDisplayed();
  }


  public String getProductName() {

    return driver.findElement(productName).getText().split("-")[0].trim();

  }

  public String getCheckoutQuantity(){
    return driver.findElement(checkoutQuantity).getText();
  }
}
