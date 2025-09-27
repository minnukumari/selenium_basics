import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CssSelectorTest {
  @Test
  public void f() {
	  WebDriver driver= new ChromeDriver();
	  
//	  driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
//	  //here input-firstname is id and input is tag, (tagname#id)
//	  driver.findElement(By.cssSelector("input#input-firstname")).sendKeys("m");
//	  
//	  driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
//	  //css selector with (tagname.class name)
//	  driver.findElement(By.cssSelector("input.form-control")).sendKeys("password");
//	  //driver.close();
	  
	//css selector with ("Tag[Attribute=value]")
//	  driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
//	  driver.findElement(By.cssSelector("input[name=firstname]")).sendKeys("minnu");
//	  
	 // Tag, Class, and Attribute
	 // css=(HTML tag>)(. )(Class attribute value)([attribute=Value of attribute])
	  driver.get("https://www.lambdatest.com/selenium-playground/input-form-demo");
	  driver.findElement(By.cssSelector("button.bg-lambda-900[type=submit]")).click();
	  
//	  // Wild (*, ^ and $) in CSS for Classes
//	  // ^ start with, $ end with, * contains
//	  //driver.findElement(By.cssSelector("input[name^='ema']")).sendKeys("m@gmail.com");
//	  WebElement element1= driver.findElement(By.cssSelector("input[name^='em']"));
//	  WebElement element2= driver.findElement(By.cssSelector("input[name$='ail']"));
//	  WebElement element3= driver.findElement(By.cssSelector("input[class*='border']"));


	  
  }
}
