package day28;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//navigate method internally calls get method()
public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/");   //Get method Accepts url only in the string format
		
		//driver.navigate().to("https://demo.nopcommerce.com/"); //accepts the url in string format 
		
		//URL myurl = new URL("https://demo.nopcommerce.com/");  //accepts the url in object format also
		//driver.navigate().to(myurl);
		
		driver.navigate().to("https://demo.nopcommerce.com/");
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();	
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
}

}
