package jnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test
	public void titleVerification() {
		String actualtitle=driver.getTitle();
		String exp="Practice Test Automation";
		if(actualtitle.equals(exp)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
	}
	@Test
	public void login() {
		driver.findElement(By.name("username")).sendKeys("anagha");
		driver.findElement(By.name("password")).sendKeys("abc@2000");
		driver.findElement(By.id("submit")).click();
	}
@After
public void tearDown() {
	driver.quit();
	
}
}
