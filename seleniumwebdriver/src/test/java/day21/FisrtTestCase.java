package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* Test Case:
 * 1)Launch Browser (chrome)
 * 2) open the url https://demo.opencart.com/
 * 3) Validate the title as " Online Courses - Learn Anything, On Your Schedule | Udemy"
 * 4) close browser
 */

public class FisrtTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1)Launch Browser (chrome)
		
		//create chrome driver object
		//ChromeDriver driver = new ChromeDriver();
		
		//we can also lauch chrome drive using web driver
		WebDriver driver = new ChromeDriver();    //Upcasting
		
		//2) open the url https://democart.com/
		 driver.get("https://www.udemy.com");
		 
		 //3) validate the title 
		 String act_title = driver.getTitle();
		 if(act_title.equals("Online Courses - Learn Anything, On Your Schedule | Udemy")) {
			 
			 System.out.println("Test passed..");
		 }
		 else {
			 System.out.println("Test failed..");
		 }
		 //4) close driver
		 	driver.close();
		 
	}

}
