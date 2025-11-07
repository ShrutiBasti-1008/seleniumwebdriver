package Day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	
	@Test(dataProvider = "dp")
	void testLogin(String email, String pwd) throws InterruptedException {
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(2000);
		
		boolean status = driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='My Account']")).isDisplayed();
		if(status == true) {
			
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(true);
			
		}
		else {
			Assert.assertFalse(false);
		}
		
		
	}
	
	@AfterClass
	void tearDown() {
		driver.close();
		
	}
	
	@DataProvider(name="dp",indices  = {0,1})  //if we specify index then only that many rows is selected from file
	Object[][] logindata() {
		Object data[][] = {
							{"abc@gmail.com","test@009"},
							{"shruti123@gmail.com","test@123"},
							{"john@gmail.com","testing@334"},
							{"smith@gmail.com","test"},
							
						};
		
		return data;
		
	}
}
