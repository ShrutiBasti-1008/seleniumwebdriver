package Day34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {
	
	//select Future date
	static void selectFutureDate(WebDriver driver, String month, String date, String year) throws InterruptedException {
		
		while(true) {
		//get current year
		String currentyear=	driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
			if(currentyear.equals(year)) {
			
				break;
			}
			//Thread.sleep(3000);
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();  //click next
		}
		
			// get the current month
			WebElement currmonth=   driver.findElement(By.xpath("//select[@aria-label='Select month']"));
			Select currentmonth = new Select(currmonth);
			currentmonth.selectByVisibleText(month);
			
			
			//date selection
			List<WebElement> dates=  driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
			 for( WebElement dt:dates) {
				 
				 if(dt.getText().equals(date)) {
					 
					 dt.click();
					 break;
				 }
			 }
			
	}
	
	
	//select previous date
		static void selectPreviousDate(WebDriver driver, String rmonth, String rdate, String ryear) throws InterruptedException {
			
			while(true) {
			//get current year
			String currentyear=	driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
				if(currentyear.equals(ryear)) {
				
					break;
				}
				//Thread.sleep(3000);
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();  //click previous
			}
			
				// get the current month
				WebElement currmonth=   driver.findElement(By.xpath("//select[@aria-label='Select month']"));
				Select currentmonth = new Select(currmonth);
				currentmonth.selectByVisibleText(rmonth);
				
				
				//date selection
				List<WebElement> dates=  driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				 for( WebElement dt:dates) {
					 
					 if(dt.getText().equals(rdate)) {
						 
						 dt.click();
						 break;
					 }
				 }
				
		}
	
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://dummy-tickets.com/");  
		driver.manage().window().maximize();
		
	
		driver.findElement(By.xpath("//a[normalize-space()='Both']")).click();
		driver.findElement(By.xpath("//div[@class='radio-group']//label//input[@value='roundtripfh']")).click();
		
		
		// handle 'from_city'  auto dropdown list
		
		driver.findElement(By.xpath("(//input[@name='source[]'])[5]")).sendKeys("bhuj ");
		Thread.sleep(3000);
		
		 List<WebElement> from_city = driver.findElements(By.xpath("//div[@class='suggestion-block']//p"));
		
		 for(WebElement frm:from_city) {
			 if(frm.getText().contains("Bhuj Airport")) {
				 
				 frm.click();
				 break;
			 }
			 
		 }
		 
		 // 'To city'
		 driver.findElement(By.xpath("(//input[@name='destination[]'])[5]")).sendKeys("mumbai ");  //choose the index xpath from selector hub
			
		 Thread.sleep(3000);
		 
		 List<WebElement> to_city = driver.findElements(By.xpath("//div[@class='suggestion-block']//p"));
		 
		 for(WebElement tcity : to_city) {
			 
			 if(tcity.getText().contains("Chhatrapati Shivaji International Airport")) {
				 
				 tcity.click();
				 break;
			 }
			
		 }
		 
		//expected travel date - departure
		String month ="Aug";
		String date ="10";
		String year ="2025";
		
		//expected return dates
		String rmonth ="Feb";
		String rdate="15";
		String ryear ="2024";
		
		//open date pickers
		driver.findElement(By.xpath("(//input[@placeholder='Departure Date'])[5]")).click();  //choose the index xpath from selector hub
		selectPreviousDate(driver, rmonth, rdate, ryear);
		
		//open date pickers for return date
		driver.findElement(By.xpath("(//input[@placeholder='Return Date'])[2]")).click();
		selectFutureDate(driver, month, date, year);
		
		//city
		driver.findElement(By.xpath("(//input[@name='city[]'])[3]")).sendKeys("Mumbai");
		Thread.sleep(3000);
		List<WebElement> cityautoselect=  driver.findElements(By.xpath("//ul[@class='suggestions-cities-list']//li//p"));
		for(  WebElement city:cityautoselect) {
			
			if(city.getText().equals("Mumbai")) {
				
				city.click();
				break;
			}
		}
		
		
		//check-in
		
		driver.findElement(By.xpath("(//input[@placeholder='Check In Date'])[3]")).click();
		selectPreviousDate(driver,"Aug","20","2024");
		
		driver.findElement(By.xpath("(//input[@placeholder='Check Out Date'])[3]")).click();
		selectFutureDate(driver, "Sep", "10", "2025");
		
		
	}

}
