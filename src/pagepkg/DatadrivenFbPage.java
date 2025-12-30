package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DatadrivenFbPage {

WebDriver driver;
	
	@FindBy(id = "email")
	WebElement email;
	@FindBy(id="pass")
	WebElement password;
	@FindBy(name = "login")
	WebElement button;
	
	public DatadrivenFbPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void setValues(String emailvalue,String pswd)
	{
		email.clear();
		email.sendKeys(emailvalue);
		password.clear();
		password.sendKeys(pswd);
	}
	
	public void buttonClick()
	{
		button.click();
	}
}
