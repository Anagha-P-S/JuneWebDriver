package testpkg;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class CreatePageTest extends BaseClass{
	@Test
	public void createpageTest() {
		c.createPage();
		String actualtitle=c.titleVerification();
		Assert.assertEquals(actualtitle, "Facebook");
	}
	@Test	
public void signup()	{
	c.signup(); 
}

	
	@Test	
	public void  contentVerification()	{
		String source=c.contentVerification();
		Assert.assertTrue(source.contains("Create a Page"));
	}
	
	@Test	
	public void  linkCount()	{
		int count=c.linkCount();
		Assert.assertTrue(count>5);
	}
}
