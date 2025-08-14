package Packone;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Assignment_137 {
	

	
	@DataProvider()
	
	
	public Object[] [] logindetails() throws EncryptedDocumentException, IOException
	
	{
		
		Object[] [] data = new Object [5][2] ;
		
		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Credentials.xlsx") ;
		
		 Workbook wb = WorkbookFactory.create(F1) ;
		
		for(int i = 0 ; i < 5 ; i++)
			
		{
			
		String username = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(i).getCell(0).getNumericCellValue()) ;
			
			data[i][0] = username ;
		}
		
		
	for(int i = 0 ; i < 5 ; i++)
			
		{
			
		String password = wb.getSheet("Logindetails").getRow(i).getCell(1).getStringCellValue() ;
			
			data[i][1] = password ;
		}
	
	
		return data;
		
		
	}
	
	
	
	
	
	
	
	
	
	
	@Test(dataProvider ="logindetails")
	
	public static void InstaLogin(String username ,String Password) throws InterruptedException
	
	{
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.get("https://www.instagram.com/");
		
		Reporter.log("Launching the application") ;
		
		driver.manage().window().maximize() ;
		
		Thread.sleep(2000);
		
		WebElement un = driver.findElement(By.xpath("//input[@name='username']")) ;
		
		
		un.sendKeys(username) ;
		
		Reporter.log("Entering username") ;
		
		Reporter.log("UserName is "+username) ;
		
		Thread.sleep(2000) ;
		
		WebElement pw = driver.findElement(By.xpath("//input[@name='password']")) ;
		
		pw.sendKeys(Password) ;
		
		Reporter.log("Entering Password") ;
		
		Reporter.log("Password is "+Password) ;
		
		Thread.sleep(2000);
		
		driver.quit() ;
		
		Thread.sleep(2000);
		
				
				
	}

}
