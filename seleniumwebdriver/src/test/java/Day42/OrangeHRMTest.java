package Day42;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* 1)open application
 * 2) test if the logo is present
 * 3)login
 * 4)close
 */


import org.testng.annotations.Test;

public class OrangeHRMTest {
  
	
	WebDriver driver ;  //class var or instance var
	@Test(priority = 1)
	void openapp() {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test(priority = 2)
	void logotest() throws InterruptedException {
		
		Thread.sleep(5000);
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		System.out.println("Logo displayed..."+status);
		
	}
	
	@Test(priority = 3)
	void login() {
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
	
	@Test (priority = 4)
	void closeApp() {
		
		driver.quit();
	}
}
