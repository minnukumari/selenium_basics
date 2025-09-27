


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationPopUpsTest {
  @Test
  public void f() {
	  //System.setProperty("WebDriver.chrome.driver", "./drivers/chromedriver.exe");if chrome drive is inside the drivers folder
	  WebDriver driver= new ChromeDriver();
	  String username= "admin";
	  String password= "admin";
	  driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
	  // verify the msg
	  
	  String expectedmsg="Congratulations! You must have the proper credentials.";
	  String actualmsg= driver.findElement(By.xpath("//*[contains(text(),'Congratulations')]")).getText();
	  Assert.assertEquals(actualmsg.trim(), expectedmsg);
	  System.out.println("msg verified");
  }
}
