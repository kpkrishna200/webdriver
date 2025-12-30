package junit;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkValidation {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void validation()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("total="+li.size());
		for(WebElement ele:li)
		{
			String link=ele.getAttribute("href");
			verify(link);
		}
		
	}

	private void verify(String link) {
		try
		{
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			int code=con.getResponseCode();
			if(code==200)
			{
				System.out.println("successful= "+link+code);
			}
			else if(code==404)
			{
				System.out.println("broken ="+link+code);
			}
			else
			{
				System.out.println("other codes");
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}
}
