package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class LinksCount {
	
	ChromeDriver ob;
	@Before
	public void setUp()
	{
		ob=new ChromeDriver();
		ob.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void linksCount()
	{
		List<WebElement> links=ob.findElements(By.tagName("a"));
		System.out.println("total no of links="+links.size());
		for(WebElement vn:links)
		{
			//System.out.println(vn);
			String href=vn.getAttribute("href");
			String text=vn.getText();
			System.out.println("links="+href+"  text="+text);
		}
		
		
	}

}
