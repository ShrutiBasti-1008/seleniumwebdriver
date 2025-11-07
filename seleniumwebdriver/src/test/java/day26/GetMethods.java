package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
	
		driver.manage().window().maximize();
	
		
		//get(url) --> returns the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//getTitle()-->returns the title of the page
		  System.out.println( driver.getTitle());
		  
		  //getCurrentUrl() --> returns the current Url on the browser
		  System.out.println(driver.getCurrentUrl());  
		 
		  // driver.getPageSource() --> returns the source code of the page
		  //System.out.println(driver.getPageSource());  
		  
		  //getWindowHandle() ==> returns the Id OF the single browser
		  String windowId=  driver.getWindowHandle();
		  System.out.println("windowId :"+windowId);  //this Id keeps on changing dynamically every time when the browser is loaded
		  
		  //getWindowHandles() ==> returns the Ids OF the multiple browser
		    
		  Set<String> winIds= driver.getWindowHandles();
		  System.out.println(winIds);
		 
		 
	}

}
