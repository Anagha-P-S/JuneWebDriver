package jnitpkg;



import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotPgm 
{
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/91944/Downloads/alert.html");		
	}
	
	@Test
	public void scrnsht() throws IOException {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\91944\\Downloads\\image.png"));
		
		WebElement button=driver.findElement(By.xpath("html/body/input[1]"));
	File s=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("./Screenshot/buttonscreenshot.png"));

	

}
}