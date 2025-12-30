package junit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotprg {

ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Admin/Desktop/alert.html");
	}
	
	@Test
	public void screenshot() throws Exception
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("F://alertscreenshot.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File s=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./Screenshots/buttonscreenshot.png"));
	}
}
