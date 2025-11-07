package Day34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatepickerDemo {

	//select future date method
	 static void selectFutureDate(WebDriver driver, String month, String date, String year) 
	 {
		 driver.findElement(By.xpath("//input[@id='datepicker']")).click();
			
			//capture the current month and year and compare it with expected month and year
			
			while(true) {
				
				String currentMonth =  driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				String currentyear =  driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				
				if(currentMonth.equals(month) && currentyear.equals(year)) 
				{
					break;  //if it matches break the while loop 
					
				}
					
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //click on next arrow icon
			}
			
			//select the data
			List<WebElement> Dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
			
			for( WebElement dt:Dates) {
				
				if(dt.getText().equals(date)) {
					
					dt.click();
					break;
				}
				
			}
			
	 }
	
	//select previous date
	//select future date method
		 static void selectPreviousDate(WebDriver driver, String month, String date, String year) 
		 {
			 driver.findElement(By.xpath("//input[@id='datepicker']")).click();
				
				//capture the current month and year and compare it with expected month and year
				
				while(true) {
					
					String currentMonth =  driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
					String currentyear =  driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
					
					if(currentMonth.equals(month) && currentyear.equals(year)) 
					{
						break;  //if it matches break the while loop 
						
					}
						
					driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //click previous arrow button
				}
				
				//select the data
				List<WebElement> Dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				
				for( WebElement dt:Dates) {
					
					if(dt.getText().equals(date)) {
						
						dt.click();
						break;
					}
					
				}
				
		 }
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://jqueryui.com/datepicker/");  
		driver.manage().window().maximize();
		
		//switch to frame
		driver.switchTo().frame(0);  //we can use index 0 since we have only one frame in a page
		
		//Method1 : using sendkeys()
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("07/03/2025"); //mm//dd//yyyy
		
		
		//Method 2 : using Datepicker
		//give the expected date
		 String month ="March";
		 String date ="21";
		 String year ="2026";
		 
		selectFutureDate(driver, month, date, year);  //call the method
		 selectPreviousDate(driver, month, date, year);  
		 
		 
		 
		
	}

}

