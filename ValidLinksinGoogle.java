package Packone;

import java.io.IOException;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class ValidLinksinGoogle {
	
	
	
	@Test

	
	
	public void totalLinks(String url) throws IOException
	
	
	
	{
		
		ValidLinksinGoogle ob = new ValidLinksinGoogle() ;
		
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.get("https://google.com");
		
		List <WebElement> list = driver.findElements(By.tagName("a")) ;
		
		System.out.println(list);
		for(int i = 0; i < list.size() ;i++ )
			
		{
			
			WebElement e1 = list.get(i) ;
			
			String link = e1.getDomAttribute("href") ;
			
			if(link.matches("http(.*)"))
				
				
			{
				ob.totalLinks(link) ;
				
			}
			
			else
				
			{
				
				String protocol = "Https://" ;
				String link1 = protocol+link ;
				
				ob.totalLinks(link1) ;
				
			}
			
			
		}
		
	
		
		
		
			URL ob1 = new URL(url) ;
			
			 HttpsURLConnection h1 = (HttpsURLConnection) ob1.openConnection() ;
			 
		int responsecode = 	 h1.getResponseCode() ;
		
		String Responsemessage = h1.getResponseMessage() ;
		
		
		System.out.println("ResponseCode is "+responsecode+" ans Response message is "+Responsemessage);
			
			
			
		}
		
		
		
		
		
		
		
	}


