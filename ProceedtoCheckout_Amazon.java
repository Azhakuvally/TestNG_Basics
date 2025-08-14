package Packone;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


@Listeners(ListenerClass.class)

public class ProceedtoCheckout_Amazon extends AmazonLogin




{
	

	
	@Parameters("ProductName")
	@Test
	
	public static void proceedtoPayment(String product) throws InterruptedException
	
	{
		
		
		
		Thread.sleep(2000);
		WebElement serchfield	= driver.findElement(By.id("twotabsearchtextbox")) ;
		
		serchfield.sendKeys(product+Keys.ENTER);
		
		Thread.sleep(3000);
		
		List <WebElement> handbags = driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']")) ;
		
		handbags.get(10).click() ;
		
		
		
		Thread.sleep(2000) ;
		
		 WebElement buynow= driver.findElement(By.xpath("//input[@id='buy-now-button']")) ;
		 
		 buynow.click() ;
		 
		 Assert.assertEquals(driver.getTitle(), "Place Your Order - Amazon Checkout") ;
		 
		 
		
		
		
		
	}
	
	
	

}
