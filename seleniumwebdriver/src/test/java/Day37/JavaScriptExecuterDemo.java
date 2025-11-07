package Day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecuterDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//WebDriver driver = new ChromeDriver();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		WebElement inputbox =  driver.findElement(By.xpath("//input[@id='name']")); // alternative for sendkeys or when we get ElementIntrepreted exception, we can go for this method
		
		JavascriptExecutor js = driver; //parent variable is stored into child variable
		js.executeScript("arguments[0].setAttribute('value','Shruti')", inputbox);
		
		//alternative for click()
		 WebElement radiobtn = driver.findElement(By.xpath("//input[@id='male']"));
		 js.executeScript("arguments[0].click()", radiobtn);
	}

}
