package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	WebDriver driver;
	
	@FindBy(name="email")
	WebElement fbemail;
	
	@FindBy(name="pass")
	WebElement fbpswd;
	
	@FindBy(name="login")
	WebElement fbloginbutton;
	
	
	public FbLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setValues(String email,String password) {
		fbemail.sendKeys(email);
		fbpswd.sendKeys(password);
	}
	public void loginClick() {
		fbloginbutton.click();
	}

}
