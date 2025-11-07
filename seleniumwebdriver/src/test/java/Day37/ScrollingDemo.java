package Day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//1) scroll down the page by pixel number
		//js.executeScript("window.scrollBy(0,1500)", "");
	    //	System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//2) scroll the page till the element is visible
		//WebElement element = driver.findElement(By.xpath("//h2[normalize-space()='Pagination Web Table']"));
		//js.executeScript("arguments[0].scrollIntoView();", element);
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//3) scroll till the end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(5000);
		
		//4)scrolling up to the initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

	}

}
