package Utils;

import java.io.IOException;
import pageObjects.PageObjectManager;

public class TestContextSetup {

  //  public WebDriver driver;
  public String landingPageProductName;
  public PageObjectManager pageObjectManager;
  public TestBase testBase;
  public  GenericUtils genericUtils;
  public String quantityLandingPage;

  public TestContextSetup() throws IOException {

    testBase = new TestBase();
    pageObjectManager = new PageObjectManager(testBase.webDriverManager());
    genericUtils = new GenericUtils(testBase.webDriverManager());

  }

}
