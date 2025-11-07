package jnitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkValidation {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		
	}
	@Test
	public void test() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("total no of links "+li.size());
		
		for(WebElement ele:li) {
			String link=ele.getAttribute("href");
			verifylink(link);
			
		}
		
	}
	private void verifylink(String link) {
		try {
			URI ob=new URI(link);
			HttpURLConnection con =(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
		
			if(con.getResponseCode()==200) {
				System.out.println("Successfull"+link);
				
			}
			else if(con.getResponseCode()==404) {
				System.out.println("Broken link"+link);
			}
			else {
				System.out.println("other responsecode");
			}
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
