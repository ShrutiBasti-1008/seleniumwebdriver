package Day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/* Test Case:
 * 1)Launch Browser (chrome)
 * 2) open the url https://demo.opencart.com/
 * 3) Validate the title as " Online Courses - Learn Anything, On Your Schedule | Udemy"
 * 4) close browser
 */

public class HeadlessTesting {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");     //setting for headless mode of execution
		
		//we can also lauch chrome drive using web driver
		WebDriver driver = new ChromeDriver(options);    
		
		//2) open the url https://democart.com/
		 driver.get("https://testautomationpractice.blogspot.com/");
		 
		 //3) validate the title 
		 String act_title = driver.getTitle();
		 System.out.println("Title:"+act_title);
		 if(act_title.equals("Automation Testing Practice")) {
			 
			 System.out.println("Test passed..");
		 }
		 else {
			 System.out.println("Test failed..");
		 }
		 //4) close driver
		 	driver.quit();
		 
	}

}
