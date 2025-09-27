import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class XPathsiblingTest {
  @Test
  public void f() {
	  WebDriver driver= new ChromeDriver();
	  driver.navigate().to("https://accounts.lambdatest.com/register");

	  //XPath using the chained
	  driver.findElement(By.xpath("//div[contains(@class,'signUpWithEmail')]//input[@id='email']")).sendKeys("abc@gmail.com");
	  //xpath using //following::
	  driver.findElement(By.xpath("//*[contains(@class,'for')]//following::div//input[@id='userpassword']")).sendKeys("1234");
	  //following-sibling
	  driver.navigate().to("https://www.zoho.com/crm/signup.html");
	  //find password field with the help of create password tag
	  driver.findElement(By.xpath("//*[text()='Create Password']/following-sibling::input")).sendKeys("1234");
	  //find password field with the help of pwd eye tag
	  driver.findElement(By.xpath("//*[@class='pwd_eye']/preceding-sibling::input")).sendKeys("1234");



  }
  
  
}
