package stepDefinition;

import Utils.TestContextSetup;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

  TestContextSetup testContextSetup;

  public Hooks(TestContextSetup testContextSetup){
    this.testContextSetup = testContextSetup;
  }

  @After
  public void afterScenario() throws IOException {
    testContextSetup.testBase.webDriverManager().quit();
  }

  @AfterStep//will execute after every step
  public void addScreenshot(Scenario scenario) throws IOException {
    if(scenario.isFailed()){
      WebDriver driver = testContextSetup.testBase.webDriverManager();

      File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
      byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
      scenario.attach(fileContent,"image/png","image");
    }
  }

}
