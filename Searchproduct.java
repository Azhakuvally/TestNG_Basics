package Packone;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Searchproduct extends BaseClass


{
	
	
	@Test(retryAnalyzer = RetryLogic.class)
	@Parameters("searchproduct")
	
	public void search(String searchitem) throws InterruptedException
	
	{
		
		driver.navigate().refresh() ;
		 WebElement e1 = driver.findElement(By.xpath("//input[@role='searchbox']")) ;
		 
		 e1.sendKeys(searchitem+Keys.ENTER) ;
		 
		 
		 Thread.sleep(2000) ;
		
	}

}
