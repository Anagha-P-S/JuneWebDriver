package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KeralaPropertyloginPg 
{
	
	
	WebDriver driver;
	@FindBy(xpath="/html/body/header/div[1]/div/a[1]")
	WebElement login;
	
	@FindBy(name="ulogin")
	WebElement username;
	
	@FindBy(name="upass")
	WebElement pswd;
	
	@FindBy(id="sub_logbtn")
	WebElement logbtn;
		
		
	public KeralaPropertyloginPg(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	public void Login() {
		login.click();
		
	}
	public void userLogin() {
		username.sendKeys("anagha032000@gmail.com");
		pswd.sendKeys("Anagha@123");
		logbtn.click();
	}

}
