package day28;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) provide some string search for it
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//2) count the number of links
		List<WebElement> searchlinks=driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div/a"));

		System.out.println("Number of search links:"+searchlinks.size());
		
		
		//3) click on the each link using for loop
		for(WebElement links : searchlinks) {
			System.out.println(links.getText());
			links.click();
		}
		
		//4) get the window IDs for every browser window
		Set<String> windowIds =  driver.getWindowHandles();
		
		for(String winIds :windowIds) {
			
			String title =  driver.switchTo().window(winIds).getTitle();
			System.out.println("Title of browser:"+title);
		}
		//5) close the specific browser window
		driver.quit();
		
	}

}
