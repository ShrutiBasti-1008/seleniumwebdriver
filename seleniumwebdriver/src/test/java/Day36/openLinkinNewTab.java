package Day36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class openLinkinNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		WebElement onlinetrainLink =  driver.findElement(By.xpath("//a[normalize-space()='Online Trainings']"));
		//onlinetrainLink.click();
		Actions act = new Actions(driver);
		//ctrl+onlinetraininglink
	    act.keyDown(Keys.CONTROL).click(onlinetrainLink).keyUp(Keys.CONTROL).perform();
	    
	    //switch to onlinetraining page
	    Set<String> ids = driver.getWindowHandles();
	    //convert  Set into list array collection
	    List<String> WindIds = new ArrayList<String>(ids);
	     // switch to the Id of second browser window
	    driver.switchTo().window(WindIds.get(1));
	    
	    
	    
	}

}
