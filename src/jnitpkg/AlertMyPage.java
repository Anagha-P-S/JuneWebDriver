package jnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertMyPage {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/91944/Downloads/alert.html");
		
	}
	@Test
	public void alertmthd() {
		driver.findElement(By.xpath("html/body/input[1]")).click();
Alert a=driver.switchTo().alert();
String alerttxt=a.getText();
a.accept();
System.out.println("Alert text: "+alerttxt);
		driver.findElement(By.name("firstname")).sendKeys("Anagha");
		driver.findElement(By.name("lastname")).sendKeys("P S");
		driver.findElement(By.id("submit")).click();
		


		
	}
	
}
