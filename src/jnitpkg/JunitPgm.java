package jnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitPgm {
	ChromeDriver driver;
	@Before
	public void SetUp() {
		driver=new ChromeDriver();
		driver.get("https:www.facebook.com");
		
		
	}
	@Test
	public void login() {
		
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("abc");
		driver.findElement(By.name("login")).click();
	}
	@After
	public void tearDown() {
		driver.quit();
		
	}

}
