package Packone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Assignment_135 extends BaseClass_Assignment_134


{
	
	@Test
	
	
	public void TestFacebookLogin() throws InterruptedException
	
	{
		
		driver.get("https://www.facebook.com/") ;
		
	
		WebElement un = driver.findElement(By.name("email")) ;
		
		un.sendKeys("8301063992") ;
		
		Thread.sleep(1000) ;
		
		WebElement PW = driver.findElement(By.xpath("//input[@type='password']")) ;
		
		PW.sendKeys("Azhaku") ;
		

		Thread.sleep(1000) ;
		
		WebElement login = driver.findElement(By.xpath("//button[@name='login']")) ;
		
		login.click() ;
		
		
	}

}
