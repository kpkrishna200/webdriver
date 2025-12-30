package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Responsecode {

	String link="https://www.facebook.com/";
	
	
	@Test
	public void response() throws  Exception
	{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200)
		{
			System.out.println("pass= "+link);
		}
		else
		{
			System.out.println("fail= "+link);
		}
	}
}
