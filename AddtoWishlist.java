package Packone;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddtoWishlist extends AmazonLogin


{
	
	@Test
	public static void addtowishlist() throws InterruptedException
	
	{
		driver.manage().window().maximize();
		driver.navigate().refresh();
		
	WebElement serchfield	= driver.findElement(By.id("twotabsearchtextbox")) ;
	
	serchfield.sendKeys("HandBags"+Keys.ENTER);
	
	Thread.sleep(3000);
	
	List <WebElement> handbags = driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']")) ;
	
	handbags.get(10).click() ;
	
	
	
	Thread.sleep(2000) ;
	
	
	
	WebElement wishlist = driver.findElement(By.xpath("//span[@id='wishListMainButton']")) ;
	
	wishlist.click() ;
	
	Thread.sleep(2000) ;
	
	Assert.assertEquals(driver.findElement(By.xpath("//span[.='Shopping List']")).getText(), "Shopping List");
	
	}
	

}
