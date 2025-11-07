package Day32;


import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentonTables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://blazedemo.com/");  
		driver.manage().window().maximize();
		
		 WebElement city =  driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select deptcity = new Select(city);
		
		deptcity.selectByVisibleText("Boston");
		
		WebElement CityTo =	driver.findElement(By.xpath("//select[@name='toPort']"));
		Select destcity = new Select(CityTo);
		
		destcity.selectByVisibleText("Rome");
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		//calculate total no of rows
		
		int rows=driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
		System.out.println("No of rows :"+rows);
		
		//calculate total no of columns
		int columns =driver.findElements(By.xpath("//table[@class='table']//tbody//th")).size();
		System.out.println("No of rows :"+columns);
		

		//Find the least PRICE on the flight and choose that flight
		//get the prices of all flights
		String priceArayy[] = new String[rows];  //0-4
		for(int r=1; r<=rows; r++) 
		{
			String  prices =  driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[6]")).getText();
			System.out.println("Prices of the flights:"+prices);
			
			 priceArayy[r-1] =prices;  //adding prices into Array
		}
		//sort the prices in Ascending order - from cheapest to costliest price
		Arrays.sort(priceArayy);
		 String lowestprice =  priceArayy[0];
		 System.out.println(lowestprice);
		
		 //find the record from the table that has lowest price
		 for(int r=1; r<=rows; r++) {
			 
			String price =	driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			if(price.equals(lowestprice)) {
				
				driver.findElement(By.xpath("//table[@class='table']//tbody/tr["+r+"]/td[1]/input")).click();
				break;
			}
		 }
		 System.out.println("Enter the details");
		 //fill in the details
		 driver.findElement(By.id("inputName")).sendKeys("Joseph");
		driver.findElement(By.id("address")).sendKeys("11 main street");
		 driver.findElement(By.id("city")).sendKeys("Rome");
		 driver.findElement(By.id("state")).sendKeys("Romania");
		 driver.findElement(By.id("zipCode")).sendKeys("41022455");
		 WebElement creditcard = driver.findElement(By.xpath("//select[@id='cardType']"));
		 Select  cc = new Select(creditcard);
		 cc.selectByVisibleText("American Express");
		 driver.findElement(By.id("creditCardNumber")).sendKeys("10080089");
	
		 driver.findElement(By.id("creditCardMonth")).sendKeys("09");
		 driver.findElement(By.id("creditCardYear")).sendKeys("2025");
		 driver.findElement(By.id("nameOnCard")).sendKeys("Joseph Smith");
		 driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		 
		 //validate the message displayed on the screen
		 
		String msg= driver.findElement(By.xpath("//h1")).getText();
		 if(msg.equals("Thank you for your purchase today!")) {
			 
			 System.out.println("Test Passed");
		 }
		 else {
			 System.out.println("Test failed");
		 }
	}

}
