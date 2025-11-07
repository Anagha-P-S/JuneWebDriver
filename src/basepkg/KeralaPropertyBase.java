package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.AddPropertyPage;
import pagepkg.CreatePage;

public class KeralaPropertyBase {
	public static WebDriver driver;
	public AddPropertyPage ad;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		
		
		
	}
	@BeforeMethod
	public void mthd() {
		ad=new AddPropertyPage(driver);         
		
		
	}

}
