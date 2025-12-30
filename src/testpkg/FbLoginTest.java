package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.FbLoginPage;

public class FbLoginTest extends BaseClass{

	
	@Test
	public void Logintest()
	{
		FbLoginPage loginpage=new FbLoginPage(driver); //object create
		loginpage.setValues("abc@gmail.com", "abc");
		loginpage.loginClick();
		driver.navigate().back();
	}
}
