package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class LoginValidation {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com");

}
	@Test
	public void Test() {
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div[4]/p[2]/a[2]")).click();
		String actualurl=driver.getCurrentUrl();
		String exp="https://register.rediff.com/register/register.php?FormName=user_details";
		Assert.assertEquals(actualurl, exp,"incorrect url");

}
}