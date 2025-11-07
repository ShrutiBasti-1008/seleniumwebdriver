package day28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowserWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//Thread.sleep(5000);
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click(); //child window
		
		//driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")).click();
		
		Set<String> windowIDs= driver.getWindowHandles(); //Set do not have get() method to extract individual methods.
		
		for(String winIds :windowIDs) {
			
			String titles = driver.switchTo().window(winIds).getTitle();
			System.out.println(titles);
			
			if(titles.equals("OrangeHRM")) {   //close the parent window
				driver.close();
			}
		}
		

	}

}
