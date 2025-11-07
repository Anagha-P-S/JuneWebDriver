package pagepkg;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatePage {
WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"reg_pages_msg\"]/a")
	WebElement createpage;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div/div/div[1]/div/div[2]/div/div[2]/a")
	WebElement signup;
	
	@FindBy(tagName = "a")
	List<WebElement> li;
	
	
	public CreatePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void createPage() {
		createpage.click();
		
	}
public String titleVerification() {
	return driver.getTitle();
}
public void signup() {
	
	signup.click();
}
public String contentVerification() {
	return driver.getPageSource();
}
public int linkCount() {
	return li.size();
}
}
