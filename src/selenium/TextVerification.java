package selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class TextVerification {

	public static void main(String[] args) {
		ChromeDriver ob=new ChromeDriver();
		ob.get("https://www.google.com/");
		String source=ob.getPageSource();
		if(source.contains("Gmail"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		ob.quit();//to close entire browser
		//ob.close();//to close current tab
	}

}
