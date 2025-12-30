package basepkg;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.CreatePage;

public class BaseClass {

	public static WebDriver driver;
	public CreatePage cp;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	
	@BeforeMethod
	public void method()
	{
          cp=new CreatePage(driver);
	}
}
