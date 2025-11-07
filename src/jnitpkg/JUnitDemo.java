package jnitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JUnitDemo {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	

}
	@Test
	public void titleVerification() {
		String actualtitle=driver.getTitle();
		String exp="facebook";
		if(actualtitle.equals(exp)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	@Test
	public void textVerification(){
String source=driver.getPageSource();   //to get page source
		
		if(source.contains("Log in")) {
			System.out.println("Text is present");
		}
		else {
			System.out.println("Text not present");
		}
		
		
	}
	@After
	public void tearDown() {
		driver.quit();
	}
}