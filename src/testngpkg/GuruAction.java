package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GuruAction {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void test() throws InterruptedException {
		WebElement rightclick=driver.findElement(By.xpath("/html/body/span"));
		
		Actions act=new Actions(driver);
act.contextClick(rightclick);
		act.perform();
		
		WebElement edit=driver.findElement(By.xpath("/html/body/ul/li[1]"));
	
		edit.click();
		Thread.sleep(2000);

Alert a=driver.switchTo().alert();
a.accept();
Thread.sleep(2000);
WebElement doubleclick=driver.findElement(By.xpath("/html/body/button"));
act.doubleClick(doubleclick).perform();
Thread.sleep(2000);

String alerttext=a.getText();
a.accept();
System.out.println(alerttext);
}
}
