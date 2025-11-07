package Day36;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		driver.switchTo().newWindow(WindowType.TAB); //opens another webpage in a new tab
		
		driver.get("https://w3c.github.io/uievents/tools/key-event-viewer.html");
		driver.manage().window().maximize();
		 
	}

}
