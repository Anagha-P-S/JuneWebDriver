package jnitpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class ResponseCode {
String link="https://www.facebook.com";
@Test
public void test() throws URISyntaxException, MalformedURLException, IOException {
	URI ob=new URI(link);
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	con.connect();
	int code=con.getResponseCode();
	System.out.println(code);
	if(code==200) {
		System.out.println("successfull "+link);
	}
	
}
}
