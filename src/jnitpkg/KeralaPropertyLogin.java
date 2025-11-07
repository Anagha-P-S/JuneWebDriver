package jnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyLogin {
	ChromeDriver driver;
	@Before
	public void Load() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
	}
	@Test
	public void login() {
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("anagha");
		driver.findElement(By.xpath("//input[@id='upass']")).sendKeys("anagh@123");
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	
	

}
