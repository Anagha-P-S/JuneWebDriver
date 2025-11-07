package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.FbLoginPage;

public class FbLoginTest extends BaseClass{
	@Test
	public void test()
	{
		FbLoginPage login=new FbLoginPage(driver);
		login.setValues("abc@gmail.com", "abc@123");
		login.loginClick();
		
	}

}
