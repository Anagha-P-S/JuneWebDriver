package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddPropertyPage {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addproperty;
	

	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/form/div[2]/div[1]/div/select")
	WebElement propfordrop;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/form/div[2]/div[2]/div/select")
	WebElement listingdrop;
	
	@FindBy(name="proplabel")
	WebElement proplab;
	
	@FindBy(name="propcategory")
	WebElement propcat;
	
	
	@FindBy(name="propcost")
	WebElement price;
	
	@FindBy(name="propbeds")
	WebElement beds;
	
	@FindBy(name="propbaths")
	WebElement baths;
	
	@FindBy(name="district")
	WebElement dis;
	
	
	@FindBy(name="proplocation")
	WebElement loc;
	
	@FindBy(name="propaddress")
	WebElement add;
	
	@FindBy(name="introlabel")
	WebElement adver;
	
	@FindBy(name="/html/body")
	WebElement sum;
	
	@FindBy(tagName = "a")
	List<WebElement> li;
	
	
	public AddPropertyPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}



	public void addpropertyclick() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(addproperty));
		addproperty.click();

		
	}
	public void passvalues() {
		Select propdetails =new Select(propfordrop);
		propdetails.selectByIndex(1);
		
		Select listingdetails =new Select(listingdrop);
		listingdetails.selectByIndex(1);
		
		proplab.sendKeys("abc");
		
		Select category =new Select(propcat);
		category.selectByIndex(1);
		
		price.sendKeys("1500000");
		beds.sendKeys("4");
		baths.sendKeys("2");
		
		Select distr =new Select(dis);
		distr.selectByIndex(1);
		

		//Select locat =new Select(loc);
		//locat.selectByValue("Chengannur");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(loc));
		Select locat = new Select(loc);
		locat.selectByVisibleText("Chengannur");
		
		add.sendKeys("AmbilySadanam");
		adver.sendKeys("New House for Rent");
		
		driver.switchTo().frame(0);
		sum.sendKeys("abcdefg");
		driver.switchTo().defaultContent();

		

		
		
	}
	
	public int linkCount() {
		return li.size();
	}
}
