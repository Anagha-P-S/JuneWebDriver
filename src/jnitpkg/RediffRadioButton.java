package jnitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffRadioButton {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	@Test
	public void radioButton() {
		WebElement male=driver.findElement(By.xpath("//input[@value='m']"));
		if(male.isSelected()){
			System.out.println("Male button is selected");
		}
	}

}
