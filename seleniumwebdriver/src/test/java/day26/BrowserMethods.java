package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		//get(url) --> returns the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		 driver.findElement(By.linkText("OrangeHRM, Inc")).click(); //this will open new browser window
		 Thread.sleep(5000);
		 
		// driver.close();    //closes the single browser window wherever the driver is focused
		 driver.quit();		//closed all the browser windows
	}

}
