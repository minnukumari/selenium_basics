import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AmazonNewTest {
  @Test
  public void f() {
	  
	  WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.com/");
	  //driver.navigate().to("amazon.com");
	  //List list= driver.findElements(By.tagName("a"));
	  List list= driver.findElements(By.xpath("//a"));
	  System.out.println(list.size());
	  
	  int totallink= list.size();
	  for(int i=0;i<=totallink;i++)
	  {
		  System.out.println(list.get(i));
	  }
  }
}
