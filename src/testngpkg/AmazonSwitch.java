package testngpkg;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonSwitch {
	
		
		ChromeDriver driver;
		@BeforeTest
		public void Load() {
			driver=new ChromeDriver();
			driver.get("https://www.amazon.in");

			
		}
		@Test
		public void Test() throws InterruptedException
		{
		
			String parentWindow=driver.getWindowHandle();


			WebElement search= driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));

					search.sendKeys("phones");
			search.sendKeys(Keys.ENTER);
			
			Thread.sleep(5000);
			
			WebElement ph=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2"));
			ph.click();
			
					
					Set<String> tabdetails=driver.getWindowHandles();
					for(String handle:tabdetails) {
						if(!handle.equalsIgnoreCase(parentWindow)) {
					driver.switchTo().window(handle);
					Actions actions = new Actions(driver);
					actions.scrollByAmount(0, 500).perform();

					Thread.sleep(2000);


					driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[40]/div[1]/span/span")).click();
						}}
			

}
}