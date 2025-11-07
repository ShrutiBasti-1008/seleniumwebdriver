package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//https://www.demoblaze.com/index.html -->use this website 

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		
		System.out.println("Enter......");
		
		//Total no of links
		List<WebElement> links =  driver.findElements(By.className("nav-item"));
		System.out.println(links.size());
		
		//total no images
		List<WebElement> images= driver.findElements(By.tagName("img"));
		System.out.println(images.size());
		
		//productlink using linktext or partialLink text
		driver.findElement(By.linkText("Contact")).click();
		
		System.out.println("Exit......");

	}

}
