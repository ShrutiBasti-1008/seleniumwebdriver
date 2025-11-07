package day29;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRadioButtons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement maleradiobtn =  driver.findElement(By.xpath("//input[@id='male']"));
		WebElement femaleradiobtn =  driver.findElement(By.xpath("//input[@id='female']"));
		maleradiobtn.click();
		System.out.println(maleradiobtn.isSelected());  
		

	}

}
