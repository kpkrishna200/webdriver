package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Rediffmail {

ChromeDriver ob;
	
	@Before
	public void setUp()
	{
		ob=new ChromeDriver();
		ob.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	
	@Test
	public void login()
	{
		//ob.findElement(By.xpath("//form[@name='register_mail']/div/div[2]/input")).sendKeys("krishnapriya");
		ob.findElement(By.xpath("//input[contains(@name,'name')and(@placeholder='Enter your full name')]")).sendKeys("helen");
		ob.findElement(By.xpath("//form[@name='register_mail']/div/div[3]/div/input")).sendKeys("krishna");
		ob.findElement(By.xpath("//form[@name='register_mail']/div/div[6]/div/input")).sendKeys("12345");
		ob.findElement(By.xpath("//form[@name='register_mail']/div/div[7]/div/input")).sendKeys("12345");
		Select day=new Select(ob.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select")));
		day.selectByValue("30");
		Select month=new Select(ob.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select[2]")));
		month.selectByValue("09");
		Select year=new Select(ob.findElement(By.xpath("//form[@name='register_mail']/div/div[8]/select[3]")));
		year.selectByValue("2000");
		//gender
		WebElement male=ob.findElement(By.xpath("//input[@checked='checked']"));
		WebElement fe=ob.findElement(By.xpath("//input[@value='f']"));
		if(male.isSelected())
		{
			fe.click();
		}
		
		
		
		
		
//		Select cout=new Select(ob.findElement(By.xpath("//select[contains(@name,'country')]")));
//		cout.selectByValue("99");
//		Select city=new Select(ob.findElement(By.xpath("//select[contains(@name,'city')]")));
//		city.selectByVisibleText("Thiruvananthapuram");
//		ob.findElement(By.xpath("//input[contains(@name,'altemail')]")).sendKeys("hello@gmail.com");
//		ob.findElement(By.xpath("//input[contains(@name,'mobno')]")).sendKeys("7685463845");
//		ob.findElement(By.xpath("//input[@id='Register']")).click();
//		
	}
}
