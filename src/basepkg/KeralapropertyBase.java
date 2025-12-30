package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.AddPropertyPage;
import pagepkg.KeralapropertyPage;

public class KeralapropertyBase {

	public static WebDriver driver;
	public KeralapropertyPage kp;
	public AddPropertyPage ap;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	
	@BeforeMethod
	public void method()
	{
          kp=new KeralapropertyPage(driver);
          ap=new AddPropertyPage(driver);
	}
}
