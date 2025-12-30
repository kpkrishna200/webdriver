package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertmessage {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Admin/Desktop/alert.html");
	}
	
	@Test
	public void test()
	{
		driver.findElement(By.xpath("//input[@type='button']")).click();
		Alert a=driver.switchTo().alert();
		String alertmsg=a.getText();
		a.accept();
		System.out.println("Alert message= "+alertmsg);
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("krishna");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("priya");
	}

}
