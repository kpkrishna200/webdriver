package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	ChromeDriver ob;
	
	@Before
	public void setUp()
	{
		ob=new ChromeDriver();
		ob.get("https://keralaproperty.in/member/login/");
	}
	
	
	@Test
	public void login()
	{
		ob.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("username");
		ob.findElement(By.xpath("//input[@name='upass']")).sendKeys("password");
		ob.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
	}
	
	@After
	public void tearDown()
	{
		ob.quit();
	}
}
