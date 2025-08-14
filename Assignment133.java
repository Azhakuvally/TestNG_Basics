package Packone;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(ListenerClass.class)

public class Assignment133

{




	
	public static ChromeDriver driver = new ChromeDriver () ;

	@Test

	public void AmazonLogin() throws InterruptedException,IOException
	
	{
		
		
		
		driver.get("https://www.amazon.in/");
		
		driver.navigate().refresh() ;
		
		Thread.sleep(4000) ;
		
		 WebElement login= driver.findElement(By.xpath("//div[@id='nav-link-accountList']")) ;
		 
		 Actions ac1 = new Actions(driver);
		 
		 ac1.moveToElement(login).perform() ;
		 
		 WebElement signup = driver.findElement(By.xpath("//span[@class='nav-action-inner']")) ;
		 
		 signup.click() ;
		 
		 
		 WebElement emailorMobilenumber = driver.findElement(By.id("ap_email_login")) ;
		 
		 emailorMobilenumber.sendKeys("8301063992"+Keys.ENTER) ;
		 
		 
		 WebElement password = driver.findElement(By.id("ap_password")) ;
		 
		 password.sendKeys("Ommuruga") ;
		 
		 WebElement signin = driver.findElement(By.id("signInSubmit")) ;
		 
		 signin.click() ;
		 
		 
		 Assert.assertEquals(driver.getTitle(), "123Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in", "Sorry the test case is failed");

	}
	

}
