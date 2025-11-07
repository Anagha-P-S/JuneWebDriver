package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleTab {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();

}
	@Test
	public void test() 
	{
		driver.get("https://demo.guru99.com/popup.php");
		driver.switchTo().newWindow(WindowType.TAB); //open new tab
		
		driver.get("https://www.facebook.com");
		driver.switchTo().newWindow(WindowType.TAB); 
		
		driver.get("https://www.instagram.com");
		
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(1));

		
	}
}