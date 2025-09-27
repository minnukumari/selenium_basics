import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

public class FluentWaitTest {
  @Test
  public void f() {
	  WebDriver driver= new ChromeDriver();
	  driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");
	  driver.findElement(By.xpath("//*[@id=\"reveal\"]")).click();

	  //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  /*The pooling frequency in the case of Explicit is 500 milliseconds.
	  //But, using Fluent Wait, this pooling frequency can be changed to any value based upon your need. 
	  //This usually means telling the script to keep an eye on the element after every 'x' seconds.*/
	  
	  Wait<WebDriver> fwait = new FluentWait<WebDriver>(driver)
			  .withTimeout(Duration.ofSeconds(60))
			  .pollingEvery(Duration.ofSeconds(5))
			  .ignoring(NoSuchElementException.class);
      WebElement element= driver.findElement(By.xpath("//*[@id=\"revealed\"]"));

	  fwait.until(ExpectedConditions.visibilityOf(element));
	  element.sendKeys("fill the data");
	  
	  
	
  }
  
}
