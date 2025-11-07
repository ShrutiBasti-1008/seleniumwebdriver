package day28;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //parent window
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click(); //child window
		
		Set<String> windowIDs= driver.getWindowHandles(); //Set do not have get() method to extract individual methods.
		
		//Approach 1 -->convert set into List to retreive the windowIds of multiple browser
		
		List<String> winIds = new ArrayList<String>(windowIDs);
		String parentId= winIds.get(0);
		String childId = winIds.get(1);
		
		//switch to child window
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle());
		
		//switch to parent window
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		
		//Aprroach 2--> using for each loop we can retreive windowIds
		
		for(String windId :windowIDs ) {
			
			String title = driver.switchTo().window(windId).getTitle();
			
			if(title.equals("OrangeHRM")) {   //if it matches parent window
				
				//perform some action on parent window
				System.out.println(driver.getCurrentUrl());
			}
		}

	}

}
