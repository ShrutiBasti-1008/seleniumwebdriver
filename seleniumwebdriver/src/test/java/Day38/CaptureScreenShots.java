package Day38;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
			driver.get("https://testautomationpractice.blogspot.com/");  
			driver.manage().window().maximize();
		
			//1) full page screenshot
			//TakesScreenshot ts = (TakesScreenshot) driver;
			//File srcfile=   ts.getScreenshotAs(OutputType.FILE); 
			//File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
			//srcfile.renameTo(targetfile);  //copy the srcfile to the targetfile
			
		
			//2) capturing screenshot of a particular section
			/*WebElement staticwebtable =  driver.findElement(By.xpath("//div[@id='HTML1']"));
			File srcfile =  staticwebtable.getScreenshotAs(OutputType.FILE);
			File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\staticwebpage.png");
			srcfile.renameTo(targetfile);*/
			
			//3) capture a specific logo element
			WebElement Wlogo=  driver.findElement(By.xpath("//img[@class='wikipedia-icon']"));
			File src =  Wlogo.getScreenshotAs(OutputType.FILE);
			File tar = new File(System.getProperty("user.dir")+"\\screenshots\\logo.png");
			src.renameTo(tar);

	}

}
