package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {

  public WebDriver driver;

  public WebDriver webDriverManager() throws IOException {

    FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resourceUtils\\global.properties");
    Properties prop = new Properties();// thi has ability to read files with .property extension
    prop.load(fis);
    String url = prop.getProperty("AppUrl");
    if(driver == null){

      if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
        driver = new ChromeDriver();
      }
      if(prop.getProperty("browser") == "firefox") {
//        driver = new ChromeDriver();
//        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        System.out.println("this is for Firefox driver");
      }
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
      driver.get(url);

    }
    return driver;

  }

}
