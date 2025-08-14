package Packone;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ExamQuestion {
	
	
	@Test
	
	public static void Flipkarttesting() throws InterruptedException, IOException 
	
	
	
	{
		
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.navigate().refresh(); 
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		WebElement Searchfield = driver.findElement(By.name("q")) ;
		
		
		Searchfield.sendKeys("mouse");
		
		Thread.sleep(4000) ;
		
		List<WebElement>  autosuggestion  = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']/child::li")) ;
		
		
		autosuggestion.get(1).click() ;
		
		Thread.sleep(2000) ;
		
		 List<WebElement> searchresults = driver.findElements(By.xpath("//div[@class='_4WELSP']")) ;
		 
		 
		 for(int i = 0 ; i<5 ; i++)
			 
		 {
			 WebElement mouse = searchresults.get(i) ;
			 
			 mouse.click() ;
			 
			 Thread.sleep(2000) ;
		 }
		
		 
		Set<String> browserID=   driver.getWindowHandles() ;
		
		Iterator<String> i1 = browserID.iterator() ;
		
		String parentbrowserid = i1.next() ;
		
		String child1browserID = i1.next() ;
		
		String child2browserID = i1.next() ;
		String child3browserID = i1.next() ;
		String child4browserID = i1.next() ;
		String child5browserID = i1.next() ;
		
		
		driver.switchTo().window(child1browserID).close() ;
		
		Thread.sleep(2000) ;
		
		driver.switchTo().window(child2browserID).close() ;
		
		Thread.sleep(2000) ;
		
		driver.switchTo().window(child3browserID).close() ;
		
		Thread.sleep(2000) ;
		
		driver.switchTo().window(child4browserID).close() ;
		
		Thread.sleep(2000) ;
		
		driver.switchTo().window(child5browserID).close() ;
		
		Thread.sleep(2000) ;
		
		driver.switchTo().window(parentbrowserid) ;
		
		 TakesScreenshot ts = driver ;
		 
		 
		File srcfile =  ts.getScreenshotAs(OutputType.FILE) ;
		
		File Dest = new File("C:\\Users\\chock\\eclipse-workspace\\TestNGCodes\\src\\Packone\\ScreenshotsofPassedTestcases\\"+Math.random()+"grotechminds.png") ;
		 
		 
		FileHandler.copy(srcfile, Dest) ;
		
		
	}
	
	
		
		
		
		
		
		
	
	
	

}
