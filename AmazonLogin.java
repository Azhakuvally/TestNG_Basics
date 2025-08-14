package Packone;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonLogin {
	
	static ChromeDriver driver  ;
	
	@BeforeMethod
	
	public static void login() throws InterruptedException, IOException
	
	
	{
		
		driver  = new ChromeDriver() ;
		
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(1000);
		
		driver.navigate().refresh() ;
		
		WebElement e1 = driver.findElement(By.xpath("//div[@id='nav-link-accountList']")) ;
		
		Actions a1 = new Actions(driver) ;
		a1.moveToElement(e1).perform() ;
		
		WebElement e2 = driver.findElement(By.xpath("//a[@class='nav-action-signin-button']/span[.='Sign in']")) ;
		
		e2.click() ;
		
		WebElement e3 = driver.findElement(By.id("ap_email_login")) ;
		
		e3.sendKeys("8301063992") ;
		
		WebElement e4 = driver.findElement(By.className("a-button-input"));
		
		e4.click() ;
		
		Thread.sleep(2000) ;
		
         WebElement e5 = driver.findElement(By.id("ap_password")) ;
		
		e5.sendKeys("Ommuruga") ;
		
		Thread.sleep(1000) ;
        WebElement e6 = driver.findElement(By.id("auth-signin-button"));
		
		e6.click() ;
		
		 
		 
		
		
	}

}
