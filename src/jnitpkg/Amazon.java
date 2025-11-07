package jnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	
	ChromeDriver driver;
	@Before
	public void Load() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		
	}
	@Test
	public void Actions() {
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("phones");
		driver.findElement(By.xpath("//span[@id='nav-cart-count']")).click();
		driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
		driver.findElement(By.xpath("//div[@id='nav-xshop']ul/li[3]/div/a")).click();
		

	}
	
	

}
