

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class flipkarScenario1 {
	@Test
	public void mobiles() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com");
		driver.findElement(By.name("q")).sendKeys("iphones");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	
		  int total=675;  
		  int totalMobiles = 0;
		  for(int k=1;k<=29;k++) 
		  {
		  List<WebElement> name = driver.findElements(By.xpath("//div[@class='KzDlHZ']")); 
		  totalMobiles += name.size();
		  
		  try { Actions action = new Actions(driver);
		  WebElement nextBtn = driver.findElement(By.xpath("//span[text()='Next']"));
		  action.scrollToElement(nextBtn).perform(); 
		  Thread.sleep(1000);
		  nextBtn.click(); 
		  Thread.sleep(1000);
		  } 
		  catch(Exception e) {
  
		  }
		  }
		  Assert.assertEquals(total, totalMobiles);
		  System.out.println("done ");
		 
	}

}
