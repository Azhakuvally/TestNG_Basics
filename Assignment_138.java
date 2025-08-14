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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Assignment_138 {
	
	@DataProvider ()
	
	
	public static Object [] [] RegDetails() throws EncryptedDocumentException, IOException
	
	{
		
		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Registration_Details.xlsx") ;
		
	Workbook wb = 	WorkbookFactory.create(F1) ;
	
	
	Object [] [] data = new Object [10] [6] ;
	
	for(int i = 0 ;i<10 ; i++)
		
	{
	
	String Firstname = wb.getSheet("RegDetails").getRow(i).getCell(0).getStringCellValue() ;
	
	data [i][0] = Firstname ;
	
	
	
	}
	
    for(int i = 0 ;i<10 ; i++)
		
	{
	
	String Lastname = wb.getSheet("RegDetails").getRow(i).getCell(1).getStringCellValue() ;
	
	data [i][1] = Lastname ;
	
	
	
	}
	
    
    for(int i = 0 ;i<10 ; i++)
		
   	{
   	
   	String email = wb.getSheet("RegDetails").getRow(i).getCell(2).getStringCellValue() ;
   	
   	data [i][2] = email ;
   	
   	
   	
   	}
    
  for(int i = 0 ;i<10 ; i++)
		
   	{
   	
   	String Phonenumber =NumberToTextConverter.toText(wb.getSheet("RegDetails").getRow(i).getCell(3).getNumericCellValue()) ;
   	
   	data [i][3] = Phonenumber ;
   	
   	
   	
   	}
	
	/*
	
	 for(int i = 0 ;i<10 ; i++)
			
	   	{
	   	
	   	String gender = wb.getSheet("RegDetails").getRow(i).getCell(4).getStringCellValue() ;
	   	
	   	data [i][4] = gender ;
	   	
	   	
	   	
	   	}
	 
	 
	 for(int i = 0 ;i<10 ; i++)
			
	   	{
	   	
	   	String state = wb.getSheet("RegDetails").getRow(i).getCell(5).getStringCellValue() ;
	   	
	   	data [i][5] = state ;
	   	
	   	
	   	
	   	}
	 */
	 
	 for(int i = 0 ;i<10 ; i++)
			
	   	{
	   	
	   	String aadhar = wb.getSheet("RegDetails").getRow(i).getCell(4).getStringCellValue() ;
	   	
	   	data [i][4] = aadhar ;
	   	
	   	
	   	
	   	}
	 
	 for(int i = 0 ;i<10 ; i++)
			
	   	{
	   	
	   	String pan = wb.getSheet("RegDetails").getRow(i).getCell(5).getStringCellValue() ;
	   	
	   	data [i][5] = pan ;
	   	
	   	
	   	
	   	}
	 
	 
	 return data;
		
	}
	
	
	
	@Test(dataProvider ="RegDetails")
	
	public static void GrotechRegistration (String firastname,String Lastname,String email,String phonenum,
			String Aadhar,String pan) throws InterruptedException
	
	
	{
		
		ChromeDriver driver = new ChromeDriver() ;
		
		driver.get("https://grotechminds.com/registeration-form/");
		
		driver.manage().window().maximize() ;
		
		driver.navigate().refresh() ;
		
		Thread.sleep(1000) ;
		
		WebElement FN =  driver.findElement(By.id("firstName")) ;
		
		FN.sendKeys(firastname) ;
		
		
		Thread.sleep(1000) ;
		
		
		WebElement LN = driver.findElement(By.id("lastName")) ;
		
		LN.sendKeys(Lastname) ;
		
		Thread.sleep(1000) ;
		
		WebElement Email = driver.findElement(By.id("email")) ;
		
		Email.sendKeys(email) ;
		
		Thread.sleep(1000) ;
		
		WebElement phoneNum = driver.findElement(By.id("phone")) ;
		
		phoneNum.sendKeys(phonenum) ;
		
		Thread.sleep(4000) ;
		
		WebElement Gender = driver.findElement(By.name("gender")) ;
		
		Select s1 = new Select(Gender) ;
		
		s1.selectByValue("male") ;
		
		/*
		
		Thread.sleep(4000) ;
		
		
		WebElement State = driver.findElement(By.name("state")) ;
		
         Select s2 = new Select(State) ;
		
		s2.selectByVisibleText("kerala") ;
		
		/*/		
		Thread.sleep(1000) ;
		
		
		WebElement AadharID = driver.findElement(By.id("aadhaar")) ;
		
		AadharID.sendKeys(Aadhar) ;
		
		Thread.sleep(1000) ;

		
		WebElement PanNum = driver.findElement(By.id("pan")) ;
		
		PanNum.sendKeys(pan) ;
		
		Thread.sleep(4000) ;

		
		WebElement Checkbox = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")) ;
		
		Checkbox.click() ;
		
		Thread.sleep(4000) ;

		
		WebElement Register = driver.findElement(By.xpath("//button[@name='Submit']")) ;
		
		Register.click() ;
		
		Thread.sleep(4000) ;

		
		
		driver.close() ;
		
		

		
		
		
	}

}
