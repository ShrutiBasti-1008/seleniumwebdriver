package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOngetMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		//Get methods
		System.out.println( driver.getTitle());
		System.out.println(driver.getCurrentUrl());  
		String winId =driver.getWindowHandle();
		System.out.println("Window ID:"+winId);
		Set<String> winIds =  driver.getWindowHandles();
		System.out.println(winIds);
		
		//conditional methods
		WebElement malebtn = driver.findElement(By.xpath("//input[@id='male']"));
		malebtn.click();
		System.out.println("Male button selected:"+malebtn.isSelected());
		
		WebElement chkbox=  driver.findElement(By.xpath("//input[@id='sunday']"));
		chkbox.click();
		System.out.println("checkbox selected:"+chkbox.isSelected());
		
		boolean dropdown = driver.findElement(By.xpath("//select[@id='country']")).isEnabled();
		System.out.println("Dropdown element:"+dropdown);
		
		//driver.findElement(By.linkText("Apple")).click();
		//driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("udemy");
		
		WebElement startDate =  driver.findElement(By.xpath("//input[@id='start-date']"));
		//startDate.click();
		System.out.println( startDate.isSelected());
		
		driver.findElement(By.xpath("//a[normalize-space()='2']")).click();
		
		//Browser methods
		//driver.findElement(By.linkText("merrymoonmary")).click(); //this will open another browser window
		//Thread.sleep(2000);
		
		//driver.close();
		
		

	}

}
