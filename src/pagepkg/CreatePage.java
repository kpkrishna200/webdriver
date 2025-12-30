package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatePage {

	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"reg_pages_msg\"]/a")
	WebElement createpagelink;
	@FindBy(xpath = "/html/body/div[1]/div[1]/div/div/div[2]/div/div/span/a")
	WebElement signupbtn;
	@FindBy(tagName = "a")
	List<WebElement> list;
	
	public CreatePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void createClick()
	{
		createpagelink.click();
		
	}
	
	
	public String titleVerification()
	{
		return driver.getTitle();
	}
	
	public void signUpClick()
	{
		signupbtn.click();
	}
	
	public String containCheck()
	{
		return driver.getPageSource();
	}
	
	public int linkCount()
	{
		return list.size();
	}
}
