package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class AssertionPgm {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		
	}
	@Test
	public void Test() {
		String actualtitle=driver.getTitle();
		String exp="Ebay";
		
		Assert.assertEquals(actualtitle, exp,"title verification failed");
		
	}
	@Test
	public void LogoDisplay() {
		WebElement logo =driver.findElement(By.xpath("//*[@id=\"gh\"]/section/div/a"));
boolean logoDisplayed = logo.isDisplayed();
        
        // Assertion
        Assert.assertTrue(logoDisplayed, "Logo is not displayed on the page");
        
        
	}
	@Test
	public void ButtonText() {
		WebElement button =driver.findElement(By.xpath("/html/body/div[4]/div/div/div/div[1]/header/section/form/div[2]/button"));
		String actualtext=button.getText();
		String exp="Search";
		Assert.assertEquals(actualtext, exp,"text verification failed");

		
	}
	

}
