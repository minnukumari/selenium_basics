import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class WaitTest {
  @Test
  public void f() {
	  WebDriver driver= new ChromeDriver();
	  driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.xpath("//*[@id=\"reveal\"]")).click();

      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
      WebElement element= driver.findElement(By.xpath("//*[@id=\"revealed\"]"));
      wait.until(ExpectedConditions.visibilityOf(element));
      wait.until(ExpectedConditions.elementToBeClickable(element));
      element.sendKeys("fill the data");
      
      
	  
	  
	  
  }
}
