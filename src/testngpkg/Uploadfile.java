package testngpkg;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Uploadfile {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
	}
	
	@Test(priority = 1)
	public void checkboxtest()
	{
		WebElement checkbox= driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		if(checkbox.isSelected())
		{
			System.out.println("checked");
		}
		else
		{
			System.out.println("unchecked");
		}
	}
	
	@Test(priority = 2)
	public void buttontest()
	{
		WebElement button= driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
		boolean enable=button.isEnabled();
		Assert.assertTrue(enable);
	}
	
	@Test(priority = 3)
	public void uploadtest()
	{
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\Admin\\Pictures\\Camera Roll\\food_2.png");
		driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
