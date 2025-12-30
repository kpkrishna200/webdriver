package testpkg;

import org.testng.annotations.Test;

import basepkg.DatadrivenFbBase;
import pagepkg.DatadrivenFbPage;
import utilities.Excelutilities;

public class DatadrivenTest extends DatadrivenFbBase{

	@Test
	public void logintest()
	{
		DatadrivenFbPage dd=new DatadrivenFbPage(driver);
		
		String xl="C:\\Users\\Admin\\Desktop\\Book2.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutilities.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			String username=Excelutilities.getCellValue(xl, sheet, i, 0);
			System.out.println("email"+username);
			String pwd=Excelutilities.getCellValue(xl, sheet, i, 1);
			System.out.println("password"+pwd);
			dd.setValues(username, pwd);
			dd.buttonClick();
		}
	}

}
