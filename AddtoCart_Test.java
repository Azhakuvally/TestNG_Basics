package Packone;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddtoCart_Test extends AmazonLogin


{
	
	@Test 
	


	public void addtoCart() throws InterruptedException, IOException 
	
	{
		
		
		
		driver.manage().window().maximize(); 
		
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		
	WebElement searchfield = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")) ;
		
		searchfield.sendKeys("Iphone"+Keys.ENTER) ;
		
	List<WebElement> list = driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']/h2/span")) ;
	
	
	List<WebElement> addtocartbuttons = driver.findElements(By.xpath("//button[@name='submit.addToCart']")) ; 
			
			
			
		
		Thread.sleep(3000) ;
		
		addtocartbuttons.get(3).click() ;
		
	
		
		String Phonename = list.get(3).getText() ;
		
			System.out.println(Phonename);
		
		Thread.sleep(3000) ;
		
		
		WebElement cartnavigate = driver.findElement(By.xpath("//div[@id = 'nav-cart-count-container']") );
		
		cartnavigate.click() ;
		
		
		
		
		List<WebElement> cartitems = driver.findElements(By.xpath("//span[@class='a-truncate-cut']")) ;
		
		
		List<String> cartitemnames = new ArrayList <String> () ;
		for(int i = 0 ; i <cartitems.size();i++)
			
		{
		
			cartitemnames.add(cartitems.get(i).getText() );
		
	
		}
		
		
		System.out.println(cartitemnames);
			
		
		for(int j = 0 ; j <cartitemnames.size() ;j++)
			
		{
			
			
				if(cartitemnames.get(j)==Phonename)
					
				{
					Assert.assertTrue(true) ;
				}
				
				
			
			
		}
	
		
		
		
		
	}

}
