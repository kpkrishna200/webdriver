package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {

	WebDriver driver;
	
	@FindBy(id="email")
	WebElement fbemail;
	
	@FindBy(id="pass")
	WebElement fbpswd;
	
	@FindBy(name="login")
	WebElement fbloginbtn;
	
	public FbLoginPage(WebDriver driver) //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void setValues(String email,String pswd)
	{
		fbemail.sendKeys(email);
		fbpswd.sendKeys(pswd);
	}
	
	public void loginClick()
	{
		fbloginbtn.click();
	}
}
