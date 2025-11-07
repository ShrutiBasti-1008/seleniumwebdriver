package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		//driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
		System.out.println("Enter....");
		//Xpath with a single attribute
		//syntax : //tagname[@attribute='value']
		//driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("laptop");
		
		//Xpath with multiple attributes
		//driver.findElement(By.xpath("//input[@id='small-searchterms'][@placeholder='Search store']")).sendKeys("Mobiles");
		
		
		//xpath with 'and' operator -->both of the attributes should be true/matched
		//xpath with 'or' operator--> any one of the attributes should be matched
		//driver.findElement(By.xpath("//input[@id='small-searchterms' and @placeholder='Search store']")).sendKeys("smartphone");
		
		
		//xpath with innerText--> text()

		//a[text()='Register']
		//Electronics 
		//driver.findElement(By.xpath("//a[text()='Phones']")).click();
		
		//xpath with contains() method
		//tagname [contains(@attribute,partialvalue)]
	
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("Desktops");
		
		//xpath with starts-with  method
		//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Camera");
		
		//handling dynamic attributes
		//1) using 'or' operator
		//2) using contains method
		//3) using starts-with method
		
		//chained xpath--> it is used when you do not have any attributes or inner text
		//we need to write the xpath from its root element
		//eg : //div[@class='header-logo']/a/img --> combination of absolute and relative xpaths
		boolean status=  driver.findElement(By.xpath("//div[@class='header-logo']/a/img")).isDisplayed();
		System.out.println(status);
		
		System.out.println("EXit....");

	}

}
