package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class AddPropertyPage {
	
	WebDriver driver;
	
	@FindBy(xpath = "/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement add;
	@FindBy(id = "proptype")
	WebElement fordropdown;
//	@FindBy(id = "listtype")
//	WebElement plandropdown;
	
	public AddPropertyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	public void addClick()
	{
		add.click();
		
	}
	
	public void dropDown(String value)
	{
		Select fordrop=new Select(fordropdown);
		fordrop.selectByValue(value);	
		
		
	}

//	public void plandropDown(String value)
//	{	
//		
//		Select plandrop=new Select(plandropdown);
//		plandrop.selectByValue(value);
//	}

}
