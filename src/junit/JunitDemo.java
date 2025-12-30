package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	
	ChromeDriver ob;
	@Before
	public void setup()
	{
		ob=new ChromeDriver();
		ob.get("https://facebook.com");
		
	}
	@Test
	public void titleVerification()
	{
		String actualresult=ob.getTitle();
		String exp="facebook";
		if(actualresult.equals(exp))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
		
	}
	@Test
	public void textVerification()
	{
		String source=ob.getPageSource();
		if(source.contains("facebook"))
		{
			System.out.println("pass you");
		}
		else
		{
			System.out.println("fail you");
		}
	}
	@After
	public void tearDown()
	{
		ob.quit();
	}
	

}
