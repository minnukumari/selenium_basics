import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class BaseTest {
  /*@Test
  protected ChromeDriver startChromeDriver()
  {
	  ChromeOptions options =new ChromeOptions();
	  options.setImplicitWaitTimeout(Duration.ofSeconds(1));
	  return startChromeDriver();
	  }*/
  @Test
  public void testAnnotation()
  {
	  WebDriver driver= new ChromeDriver();
	  
	  
	  
  }
}
