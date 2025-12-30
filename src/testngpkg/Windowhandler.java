package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
	}
	
	@Test
	public void test()
	{
	String current=	driver.getWindowHandle();//currentwindow
	
	driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	
     Set<String> tabs=driver.getWindowHandles();
     for(String handle:tabs)
     {
    	 if(!handle.equalsIgnoreCase(current))
    	 {
    		 driver.switchTo().window(handle);
      		 driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc@gmail.com");
    		 driver.close();
    	 }
     }
     driver.switchTo().window(current);
	}

}
