package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KeralaPropertyBase;
import pagepkg.AddPropertyPage;

public class AddPropertyTest extends KeralaPropertyBase{
	@Test
	public void addproperty() {
		ad.addpropertyclick();
		
		
	}
	
	
	@Test
	public void passValue() {
		ad.passvalues();		
		
	}
	
	@Test	
	public void  linkCount()	{
		int count=ad.linkCount();
		Assert.assertTrue(count>5);
	}

}
