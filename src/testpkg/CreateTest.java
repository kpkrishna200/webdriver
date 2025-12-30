package testpkg;



import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.CreatePage;

public class CreateTest extends BaseClass{
	
	
	@Test(priority=0)
	public void createTest()
	{
		
		
		cp.createClick();
		String actual=cp.titleVerification();
		String exp="Facebook";
		Assert.assertEquals(actual, exp,"title verification failed");
	}
	
	@Test(priority = 1)
	public void clickTest()
	{
		cp.signUpClick();
		driver.navigate().back();
	}
	
	@Test(priority = 2)
	public void testContent()
	{
		String source=cp.containCheck();
		Assert.assertTrue(source.contains("Create a Page"));
	}
	
	@Test(priority = 3)
	public void testLink()
	{
		int count=cp.linkCount();
		System.out.println(count);
		Assert.assertTrue(count==7);
	}
}
