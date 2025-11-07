package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		//to maximize the browser window
		driver.manage().window().maximize();
		
		System.out.println("Enter....");
		
		//tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("smartphone"); //using "tag#id"
		
		//driver.findElement(By.cssSelector("#customerCurrency")).sendKeys("Euro"); //tagname is optional 
		
		//tag.classname
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Desktops");
		
		//tag attribute --> tag[atrribute ='value']
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("computers");
		
		//tag.classname[attribute='value']
		driver.findElement(By.cssSelector("input.search-box-text[id='small-searchterms']")).sendKeys("smartphone");
		
		
		System.out.println("Exit.....");

	}

}
