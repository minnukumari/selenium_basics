import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Windowshandelling {

	@Test
	public void windowsHandelling()
	{
		//System.setProperties("webdriver.chrome.driver", "path of chrome driver with single /");
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.findElement(By.linkText("Top Deals")).click();// this will open in new window
		
		Set<String> windowsId = driver.getWindowHandles();
		Iterator<String> it= windowsId.iterator();
		String parentid= it.next();
		while (it.hasNext())
		{
			String childid = it.next();
			if(!parentid.equals(childid))
			{
				driver.switchTo().window(childid);
				System.out.println(driver.getTitle()); 
				driver.close();
			}
			
		}
		driver.switchTo().window(parentid);
		
	}
}
