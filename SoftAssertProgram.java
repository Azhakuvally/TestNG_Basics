package Packone;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertProgram {
	
	
	@Test
	
	public static void FlipKartSearch() throws InterruptedException
	
	{
		ChromeDriver driver = new ChromeDriver() ;
		
		SoftAssert s1 = new SoftAssert() ;
		
		driver.get("https://www.flipkart.com/");
		
		s1.assertEquals(driver.getTitle(), "123Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!","Sorry, this is not the correct link") ;
		
		Thread.sleep(2000) ;
		
	
		WebElement searchfield = driver.findElement(By.name("q")) ;
		
		searchfield.sendKeys("Fan") ;
		
		Thread.sleep(2000) ;
		
		List<WebElement> searchlist = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']/li[@class='_3D0G9a']")) ;
		
		Thread.sleep(2000) ;
		
	s1.assertEquals(searchlist.size(), 25,"Sorry , Search functionality is not working");
		
		searchlist.get(7).click() ;
		
		Thread.sleep(2000) ;
		
	List<WebElement> products	= driver.findElements(By.xpath("//div[@class='DOjaWF gdgoEp']/div[@class='cPHDOP col-12-12']/div/div"));
		
	s1.assertTrue(products.size()>10000 , "It is not listing the products") ;
	
		s1.assertAll() ;
	
		
		
		
		
		
		
		
		
	}

}

