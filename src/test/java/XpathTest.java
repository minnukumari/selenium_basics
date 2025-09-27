import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class XpathTest {
  @Test
  public void xpathmethod() {
	  WebDriver driver= new ChromeDriver();
	  driver.navigate().to("https://accounts.lambdatest.com/register");
//	 boolean foo=  driver.findElement(By.xpath("//*[@alt=\"LambdaTest\"]")).isDisplayed();
//	 System.out.println(foo);
 
	  //driver.findElement(By.xpath("//*[contains(@placeholder,'Business')]")).sendKeys("minnu");
//	 driver.findElement(By.xpath("//*[contains(@aria-label,'Business')]")).sendKeys("minnu");
//	 //driver.findElement(By.xpath("//*[contains(@class,'justify-center')]")).click();
//	 driver.findElement(By.xpath("//*[contains(text(),'SIGN UP')]")).click();
	
	  // or, and operator
//	 driver.findElement(By.xpath("//*[@name='email' or @placeholder='abc']")).sendKeys("businessemail");
//	 driver.findElement(By.xpath("//*[@name='email' or contains(@placeholder,'abc')]")).sendKeys("businessemail");
	 driver.findElement(By.xpath("//*[@name='email' and contains(@placeholder,'Business')]")).sendKeys("businessemail");
	 
	 // XPath using text()
	 //driver.findElement(By.xpath("//*[text()='Sign up with Google']")).click();
	 //driver.findElement(By.xpath("//*[contains(text(),'with Google')]")).click();
	 
//	 //XPath using starts-with()
//	 driver.findElement(By.xpath("//*[starts-with(@placeholder,'Desired')]")).sendKeys("234");

//	 //XPath using Index
//	 driver.findElement(By.xpath("(//*[contains(@class,'customPlaceholder')])[2]")).sendKeys("password");
	 
	 //Chained XPath in Selenium
	 driver.findElement(By.xpath("//*[contains(@class,'signUpWithEmail')]//*[@id='email']")).sendKeys("abc@gmail.com");


	 driver.close();

  }
}
