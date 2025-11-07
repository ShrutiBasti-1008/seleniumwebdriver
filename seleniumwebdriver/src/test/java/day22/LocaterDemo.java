package day22;

import java.awt.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//https://opensource-demo.orangehrmlive.com/
//"https://automationbookstore.dev/
//https://petstore.octoperf.com/actions/Catalog.action

public class LocaterDemo {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//get the url of the browser
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
		
		System.out.println("Enter..............");
		
		// name locater --> used jpetstore.com website
		//driver.findElement(By.name("keyword")).sendKeys("fish");
		//driver.get("https://demo.opencart.com/");
		//driver.findElement(By.name("search")).sendKeys("MacBook");
		
		//id locator --> used jpetstore.com website
		//boolean status = driver.findElement(By.id("Logo")).isEnabled();
		//System.out.println(status);
		
		
		//linkText and partialLinkTest -->used only for links
		
		//driver.findElement(By.linkText("Sign In")).click();
		
		//driver.findElement(By.partialLinkText("Sign")).click(); //partialLinkTest--> we can pass only a partial name
		
		//classname locator--> used to locate multiple web elements
		//java.util.List<WebElement>  headerlinks= driver.findElements(By.className("list-in-item"));
		//System.out.println(headerlinks.size());
		
		//tagname -locater
		
		java.util.List<WebElement> links=  driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		java.util.List<WebElement> imglink=  driver.findElements(By.tagName("img"));
		System.out.println(imglink.size());
		
		
		
		System.out.println("Exit............");
		
		
		
		
		
		
		
		
	}
}
