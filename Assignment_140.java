package Packone;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignment_140 {
	
	//WAP to login to amazon search a a product->and print he price of each product in decending orderWAP
	//to login to amazon search a a product->and print he price of each product in decending order
	@Test
	
	
	public void AmazonSearch() throws InterruptedException
	
	{
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize() ;
		
		Thread.sleep(3000) ;
		driver.navigate().refresh();
		
		Thread.sleep(3000) ;
		
		WebElement searchfield = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")) ;
		
		searchfield.sendKeys("Iphone"+Keys.ENTER) ;
		
		List<WebElement> list = driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']/h2/span")) ;
		
		Thread.sleep(3000) ;
		
		List<WebElement> list2 = driver.findElements(By.xpath("//span[@class='a-price-whole']")) ;
		
		//HashMap <String,String> map = new HashMap <String,String> () ;
		
	List<String> productnames = new ArrayList<String>() ;
	List<String> productprices1 = new ArrayList<String>() ;
	
	List<Integer> productprices2 = new ArrayList<Integer>() ;
	
	Map<String,String> map = new HashMap<String,String>() ;

	int prices;
	
	String abc = "" ;
	
	List<String> price = new ArrayList <String>() ;
		
		for(int i = 0 ; i <list.size();i++)
			
		{
			
			WebElement e1 =  list.get(i) ;
			WebElement e2 = list2.get(i) ;
			
			String productname = e1.getText() ;
			String productprice1 = e2.getText() ;
			
			map.put(productname, productprice1) ;
			 
		
			
			productnames.add(productname) ;
			productprices1.add(productprice1) ;
			
			
					
				for (int k = 0 ; k <productprice1.length();k++)
					
				{
				if(productprice1.charAt(k)==',')
					
				{
					continue ;
					
				}
				
				else
				{
				
				abc = abc+productprice1.charAt(k) ;
				
				
				
				
				
				}
				
				
				
				
				
				}
				
				price.add(abc);
				prices=	Integer.parseUnsignedInt(abc);
				productprices2.add(prices) ;
				Collections.sort(productprices2,Collections.reverseOrder()) ;
				abc ="" ;
				
				
			}
			
			
			
				
		
		
		
		
System.out.println(map);	
		
		System.out.println(productnames);
		
		// phone prices in descending order 
		System.out.println(productprices2);
		
		
		 
	}

}
