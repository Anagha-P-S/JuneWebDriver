package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePicker {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
	}
	@Test
	public void test() {
		driver.findElement(By.xpath("/html/body/section/div[1]/div/div/form/div[2]/div[2]")).click();
		
		
		while(true) {
			String monthtext=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			String expmonth="December 2025";
			if(monthtext.equals(expmonth)) {
				System.out.println(monthtext);
				break;
			}
			else {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			}
		}

	List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
	for(WebElement dateelement:dates) {
		String date=dateelement.getText();
		if(date.equals("20")) {
			dateelement.click();
			break;
		}
	}
}
}