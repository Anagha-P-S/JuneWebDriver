package testpkg;

import org.testng.annotations.Test;

import basepkg.KeralaPropertyBase;
import pagepkg.KeralaPropertyloginPg;


public class KeralaPropertyLoginTest extends KeralaPropertyBase{
	
	@Test
	public void login() {
		KeralaPropertyloginPg ob =new KeralaPropertyloginPg(driver);
		ob.Login();
		ob.userLogin();
	driver.navigate().back();
	}
	

}
