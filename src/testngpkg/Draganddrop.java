package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddrop {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
	}
	@Test
	public void drag()
	{
		WebElement source1=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement dest1=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement source2=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement dest2=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		WebElement source3=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement dest3=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement source4=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement dest4=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(source1, dest1);
		act.dragAndDrop(source2, dest2);
		act.dragAndDrop(source3, dest3);
		act.dragAndDrop(source4, dest4);
		act.perform();
		
		String display=driver.findElement(By.xpath("//*[@id=\"equal\"]/a")).getText();
		String exp="Perfect!";
		Assert.assertEquals(display, exp);
		
	}

}
