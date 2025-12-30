package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertion {


	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void titletest()
	{
		String actual=driver.getTitle();
		String exp="ebay";
		Assert.assertEquals(actual, exp,"title verification failed");
	}
	
	@Test
	public void logotest()
	{
		WebElement logo= driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
		boolean display=logo.isDisplayed();
		Assert.assertTrue(display,"logo is not present");
	}
	
	@Test
	public void texttest()
	{
		WebElement text= driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]"));
		String actual=text.getText();
		String exp="Search";
		Assert.assertEquals(actual,exp,"text is failed");
		
	}
}
