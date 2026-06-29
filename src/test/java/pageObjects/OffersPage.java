package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
  public WebDriver driver;

  public OffersPage(WebDriver driver){
    this.driver = driver;
  }
  private By search = By.xpath("//input[@type = 'search']");
  private By productName = By.cssSelector("tr td:nth-child(1)");
  //
  public void searchItem(String name) throws InterruptedException {
    Thread.sleep(2000);
    driver.findElement(search).click();
    driver.findElement(search).sendKeys(name);
//    System.out.println("The search was performed successfully");
  }
//  public void getSearchText(){
//    driver.findElement(search).getText();
//  }

//  public String fetchPageTitle(){
//    return driver.getTitle();
//  }
  public String getProductName(){
//    System.out.println("The Product name was fetched successfully");
    return driver.findElement(productName).getText();

  }

}
