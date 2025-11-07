package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver(); //to open chrome
		driver.get("https://www.google.com");
String actualtitle =driver.getTitle();
String exptitle="Google";
if(actualtitle.equalsIgnoreCase(exptitle)) {
	System.out.println("Pass");
}
else {
	System.out.println("Fail");
}
	}

}
