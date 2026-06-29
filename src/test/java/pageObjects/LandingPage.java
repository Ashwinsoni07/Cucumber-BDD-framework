package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LandingPage {

  public WebDriver driver;
  public LandingPage(WebDriver driver){
    this.driver = driver;
  }
  private By search = By.xpath("//input[@type = 'search']");
  private By productName = By.cssSelector("h4.product-name");
  private By topDeals = By.linkText("Top Deals");
  private By increment = By.xpath("//a[@class = 'increment']");
  private By addToCart = By.xpath("//button[contains(text(),'ADD TO CART')]");
  private By cartIcon = By.xpath("//img[@alt='Cart']");
  private By checkoutButton = By.cssSelector("div button:nth-child(1)");

  public void searchItem(String name){
    driver.findElement(search).sendKeys(name);
  }

  public String getLandingPageTitle(){
    return driver.getTitle();
  }

  public String getProductName(){
    return driver.findElement(productName).getText().split("-")[0].trim();
  }
  public void goToTopDealsPage(){
    driver.findElement(topDeals).click();
  }

  public void increaseItemQuantity(String quantity){
    WebElement addMore = driver.findElement(increment);
    int count = Integer.parseInt(quantity);
    while(count>1){
      addMore.click();
      count--;
    }
  }

  public void addProductToCart(){

    driver.findElement(addToCart).click();

  }
  public void goToCheckoutPage(){

    driver.findElement(cartIcon).click();
    driver.findElement(checkoutButton).click();
  }

}
