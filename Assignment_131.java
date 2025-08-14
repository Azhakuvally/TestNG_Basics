package Packone;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignment_131 


{
	
	@Test
	
	public static void brokenlink() throws IOException
	
	
	{
		ChromeDriver driver = new ChromeDriver () ;
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().minimize() ;
		
	List<WebElement> hyperlinks = 	driver.findElements(By.tagName("a")) ;
	
	for(int i =  0 ; i<hyperlinks.size() ;i++)
		
	{
		
		 WebElement link= hyperlinks.get(i) ;
		 
		 
		 String hyperlink = link.getDomAttribute("href") ;
		 
	
		 
		 if(hyperlink.matches("http(.*)"))
			 
		 {
			 continue ;
		 }
		 
		 else
			 
		 {
			 
	
			  
			 System.out.println("brokenlink-->"+hyperlink);
		 
		 
			 
		 }
		 
		
	}
	
	
				
				
	}

}
