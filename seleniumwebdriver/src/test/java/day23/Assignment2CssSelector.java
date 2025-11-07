package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2CssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
		System.out.println("Enter....");
		
		// tag#id
		//driver.findElement(By.cssSelector("#login2")).click();	
		
		//tag classname
		//driver.findElement(By.cssSelector("a.navbar-brand")).click();
		
		//tag [attribute ='value']
		//driver.findElement(By.cssSelector("a[data-target='#exampleModal']")).click();
		
		//tag classname[attribute='value']
		driver.findElement(By.cssSelector("a.nav-link[id='cartur']")).click();
		
		
		
		System.out.println("Exit....");

	}

}
