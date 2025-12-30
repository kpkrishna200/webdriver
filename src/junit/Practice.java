package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
	
	ChromeDriver ob;
	@Before
	public void setUp()
	{
		ob=new ChromeDriver();
		ob.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test
	public void title()
	{
		String actual=ob.getTitle();
		String exp="Test Login | Practice Test Automation";
		if(actual.equals(exp))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
	}
	@Test
	public void login()
	{
		ob.findElement(By.name("username")).sendKeys("student");
		ob.findElement(By.id("password")).sendKeys("Password123");
		ob.findElement(By.id("submit")).click();
	}
	
	@After
	
	public void teardown()
	{
		ob.quit();
	}

}
