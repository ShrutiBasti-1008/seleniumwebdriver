package Day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragnDropAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://demo.guru99.com/test/drag_drop.html");  
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement bank= driver.findElement(By.xpath("//a[normalize-space()='BANK']"));  //*[@id='credit2']/a
		WebElement debitside=  driver.findElement(By.xpath("//ol[@id='bank']"));
		//Thread.sleep(8000);
		act.dragAndDrop(bank, debitside).build().perform();
		
		
		WebElement drag2=  driver.findElement(By.xpath("//*[@id='fourth']/a"));  // drag 5000
		WebElement drop2 =  driver.findElement(By.xpath("//ol[@id='amt7']"));  
		//Thread.sleep(8000);
		act.dragAndDrop(drag2, drop2).build().perform();
		
		WebElement drag3 = driver.findElement(By.xpath("//a[normalize-space()='SALES']"));
		WebElement drop3 =  driver.findElement(By.xpath("//ol[@id='loan']"));
		
		act.dragAndDrop(drag3, drop3).build().perform();
		
		WebElement drag4=  driver.findElement(By.xpath("//*[@id='fourth']/a"));  // drag 5000
		WebElement drop4 =  driver.findElement(By.xpath("//ol[@id='amt8']"));
		act.dragAndDrop(drag4, drop4).build().perform();
		

	}

}
