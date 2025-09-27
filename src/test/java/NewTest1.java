import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/* Invoke Google Chrome browser.
Open URL: www.google.com
Click on the Google Search text box.
Type the value "javatpoint tutorials"
Click on the Search button.*/

public class NewTest1 {
  @SuppressWarnings("deprecation")
@Test
  public void launch() throws InterruptedException {
	  WebDriver driver=new ChromeDriver();
	  /* 
	   * WebDriver will wait until the page has fully loaded before returning control to your test or script
	   * The navigate function does not wait for the webpage to be loaded properly */
	  
	  driver.get("https://www.google.co.in/");
	  driver.findElement(By.xpath("//*[@title='Search']")).sendKeys("javatpoint tutorials");
	  WebElement searchele=driver.findElement(By.name("btnK"));
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("arguments[0].scrollIntoView(true);",searchele);
	  searchele.click();
	  
//	  JavascriptExecuter js= (JavaScriptExecuter)driver
//	  js.execteScript("scrollBy(0,5000)");
	  
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.manage().deleteAllCookies();
	  Cookie ck=new Cookie("name", "value");
	  driver.manage().addCookie(ck);
	  driver.manage().deleteCookie(ck);
	  driver.manage().deleteCookieNamed("namedcookie_deleteInSomeTime");
	  
	  driver.manage().window().fullscreen();
	  driver.manage().window().getSize();
	  driver.manage().window().minimize();
	  driver.manage().window().getSize();
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
      
      driver.navigate().to("https://www.selenium.dev/");
	  driver.navigate().back();
	  driver.navigate().forward();
	  driver.navigate().refresh();
	  
	  //wait in selenium
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      

	  System.out.println("getCurrentUrl is="+driver.getCurrentUrl());
	  
	  System.out.println("getTitle is="+ driver.getTitle());

	// it gives driver class like class org.openqa.selenium.chrome.ChromeDriver
	  System.out.println("getClass="+ driver.getClass());
	  //System.out.println("getPageSource="+driver.getPageSource());
	  System.out.println("getWindowHandle1="+driver.getWindowHandle());
	  Thread.sleep(500);
	  driver.navigate().to("https://www.lambdatest.com/");
	  System.out.println("getTitle is="+ driver.getTitle());
      System.out.println("getWindowHandle2="+driver.getWindowHandle());//same window id
     
      
      
      driver.findElement(By.xpath("//*[text()='Login']")).click();
      
	  // return ChromeDriver: chrome on windows (6a58fecf108750a79c6405e355d1c158)
	  System.out.println("toString is="+ driver.toString());
	  
	  driver.close();
			  
	  
	  
  }
}
