package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Herbal {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	}
	
	@Test (priority = 1)
	public void testlogo()
	{
		WebElement logo=driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img"));
		if(logo.isDisplayed())
		{
			System.out.println("logo is present");
		}
		else
		{
			System.out.println("logo is not present");
		}
	}
	
	@Test (priority = 2)
	public void linksCount()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("total no of links= "+links.size());
		
	}
	
	@Test (priority = 3)
	public void text()
	{
		String source=driver.getPageSource();
		if(source=="help")
		{
			System.out.println("help text is present");
		}
		else
		{
			System.out.println("help text is not present");
		}
		
		driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a")).click();
		
	}
	
	
	@Test (priority = 4)
	public void dropdown()
	{
		Select sort=new Select(driver.findElement(By.xpath("//*[@id=\"input-sort\"]")));
		sort.selectByValue("price-asc");	
		
	}
	@Test (priority = 5)
	public void myAccount()
	{
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		
		WebElement linklist=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul"));
				linklist.click();
		//driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")).click();	
	}
	@Parameters({"email","pass"})
	@Test (priority = 6)
	public void login(String email,String pass) throws InterruptedException 
	{
		//System.out.println("Email: " + email);
		//System.out.println("Pass: " + pass);
	
		Thread.sleep(1000); 
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys(email);
		Thread.sleep(1000); 
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys(pass);
		Thread.sleep(1000); 
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
	}

}
