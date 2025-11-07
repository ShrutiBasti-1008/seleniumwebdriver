package Day38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsatRuntime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				ChromeOptions options = new ChromeOptions();
				
				
				File filepath = new File("C:\\Selenium Automation Testing Udemy course - Pavan Kumar\\study materials\\CRX EXTENSIONs\\SelectorsHub-Chrome-Web-Store.crx");
				options.addExtensions(filepath);
				
				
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
				 	//driver.quit();

	}

}
