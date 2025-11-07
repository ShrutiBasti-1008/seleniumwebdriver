package Day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		WebElement pointme= driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
		WebElement mobiles = driver.findElement(By.xpath("//div[@class='dropdown-content']//a[1]"));
		WebElement Laptops = driver.findElement(By.xpath("//div[@class='dropdown-content']//a[2]"));
		
		
		Actions act = new Actions(driver);
		Thread.sleep(10000);
		act.moveToElement(pointme).moveToElement(mobiles).click().build().perform();  //to perform the action on hovered element
		
		
		
		
		
		
		
	}

}
