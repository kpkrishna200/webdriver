package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterclass {

	@Parameters("var")
	@Test
	public void test(String var)
	{
	System.out.println("value="+var);	
	}
}
