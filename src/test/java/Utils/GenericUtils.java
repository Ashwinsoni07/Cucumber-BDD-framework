package Utils;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class GenericUtils {

  public WebDriver driver;

  public GenericUtils(WebDriver driver){
    this.driver = driver;
  }
  public void switchWindowToChild() {
//    Set<String> s1 = driver.getWindowHandles();
//    Iterator<String> i1 = s1.iterator();
//    String parentWindow = i1.next();// this is the zero index
//    String childWindow = i1.next();
//    driver.switchTo().window(childWindow);
//    driver.switchTo().newWindow(WindowType.TAB);
    String parentWindow = driver.getWindowHandle();

// [Action that opens child window, e.g., click()]

// 2. Get all available window handles
    Set<String> allWindows = driver.getWindowHandles();

// 3. Iterate and switch to the child window
    for (String handle : allWindows) {
      if (!handle.equals(parentWindow)) {
        driver.switchTo().window(handle);
        // Focus is now on the child window
      }
    }
  }

  public String fetchCurrentUrl() {
    return driver.getCurrentUrl();
  }
}
