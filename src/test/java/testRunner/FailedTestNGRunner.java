package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features = "@target/failed_scenarios.txt",
    glue = "stepDefinition",
    monochrome = true,
    plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})
//monochrome is used to display the output inside the console in the readable manner
public class FailedTestNGRunner extends AbstractTestNGCucumberTests{

  @Override
  @DataProvider(parallel=true)
  public Object[][] scenarios(){
    return super.scenarios();
  }


}
