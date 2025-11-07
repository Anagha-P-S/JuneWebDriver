package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		
	}
	@Test
	public void checkbox() {
	
		WebElement checkbox=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/center/span"));
		if(checkbox.isSelected()) {
			System.out.println("checkbox is selected");
		}
		
		else {
			System.out.println("checkbox is not selected");
		
		
		
		}
	

}
	@Test
	public void button() {
		WebElement button=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/div[1]/button"));
		if(button.isEnabled()) {
			System.out.println("button is enabled");
		}
		else {
			System.out.println("button not enabled");
		}

	}
	@Test
	public void upload() {
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\91944\\Downloads\\DataBook.xlsx");
				
		
		WebElement checkbox=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/center/span"));
		checkbox.click();
		
		WebElement button=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/div[1]/button"));

       button.click();
		
		
	}
}




