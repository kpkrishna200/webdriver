package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	
	
	 ChromeDriver driver;
	 
	 @BeforeTest
	 public void setUp()
	 {
		 driver=new ChromeDriver();
		 driver.get("https://demo.automationtesting.in/Datepicker.html");
	 }
	 
	 @Test
	 public void datepicker()
	 {
		 driver.findElement(By.xpath("/html/body/section/div[1]/div/div/form/div[2]/div[2]/img")).click();
		 while(true)
		 {
			 
		 
		 String month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
		 String exp="April 2025";
		 if(month.equals(exp))
		 {
			 System.out.println(month);
			 break;
		 }
		 else
		 {
			 driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]/span")).click();
		 }
	 }
		 
		 List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		 for(WebElement dateelement:dates)
		 {
			 String date=dateelement.getText();
			 if(date.equals("26"))
			 {
				 dateelement.click();
				 break;
			 }
		 }
		 
	 }
	 
	 @AfterTest
	 public void teardown()
	 {
		 driver.quit();
	 }
	 

}
