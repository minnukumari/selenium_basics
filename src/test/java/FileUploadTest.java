import static org.testng.Assert.assertEquals;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class FileUploadTest {
  @Test
  public void fileUpload() {
	  //System.setProperty("webdriver.chrome.driver", "path of the chrome driver");

	  WebDriver driver= new ChromeDriver();
	  driver.get("https://the-internet.herokuapp.com/upload");
	  WebElement element= driver.findElement(By.xpath("//*[@id=\"file-upload\"]"));
	  
	  //upload file by using getAbsolutePath() method
	  /*File file = new File("src/test/resources/133804343309724018.jpg");
      element.sendKeys(file.getAbsolutePath());*/
	  
	  //or use the absolute path directly
	  element.sendKeys("C:\\Users\\minnu\\OneDrive\\Documents\\maven_project\\maven_selenium_project1\\src\\test\\resources\\133804343309724018.jpg");

	  driver.findElement(By.xpath("//*[@id=\"file-submit\"]")).click();
	  
	  //Verify the uploaded file
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	  WebElement uploadelement= driver.findElement(By.xpath("//*[text()='File Uploaded!']"));
	  wait.until(ExpectedConditions.textToBePresentInElement(uploadelement,"File Uploaded!"));
	  
	  WebElement uploadedfile= driver.findElement(By.xpath("//*[@id=\"uploaded-files\"]"));
	  assertEquals(uploadedfile.getText(),"133804343309724018.jpg" );
	  
	  
	  
	  
	  
  }
}
