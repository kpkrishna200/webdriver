package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitlogin {

	ChromeDriver ob;
	@Before
	public void setUp()
	{
		ob=new ChromeDriver();
		ob.get("https://www.facebook.com");
	}
	
	@Test
	public void login()
	{
		ob.findElement(By.name("email")).sendKeys("abc@gmail.com");
		ob.findElement(By.id("pass")).sendKeys("abc123");
		ob.findElement(By.name("login")).click();
	}
	
	
	
}
