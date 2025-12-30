package testpkg;

import org.testng.annotations.Test;

import basepkg.KeralapropertyBase;

public class AddPropertyTest extends KeralapropertyBase {

	@Test(priority = 0)
	public void addTest() throws Exception
	{
	Thread.sleep(2000);
	ap.addClick();
	}
	
	@Test(priority = 1)
	public void fordropTest() throws Exception 
	{
	Thread.sleep(2000);
	ap.dropDown("rent");
	
	
	}
	
//	@Test(priority = 2)
//	public void plandropTest() throws Exception
//	{
//	
//	Thread.sleep(3000);
//	ap.dropDown("featured");
//	
//	}
}
