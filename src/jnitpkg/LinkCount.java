package jnitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	@Test
	public void linkCount() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total no of web elements = "+li.size());
		
		for(WebElement ele:li) {
			String linkhref=ele.getAttribute("href");
		
			String linktext=ele.getText();
			System.out.println("links"+linkhref+linktext);
			
		}
	
	}
}
