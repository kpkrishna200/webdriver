package testngpkg;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Tabhandling {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		
	}
	
	@Test
	public void test()
	{
		driver.get("https://chatgpt.com/");
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://www.facebook.com/?_rdr");
		
		
	}

}
