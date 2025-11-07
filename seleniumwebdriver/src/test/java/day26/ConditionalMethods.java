package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed
		
		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("LogoStatus:"+logo.isDisplayed()); 

		//IsEnabled()
		boolean TextboxEnabled =driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println("Textbox Enabled:"+TextboxEnabled);
		
		//isSelected()
		WebElement maleRdobtn=   driver.findElement(By.xpath("//input[@id='gender-male']"));
		System.out.println("beforeSelecting :"+maleRdobtn.isSelected());
		
		WebElement femaleRdoBtn =  driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("beforeSelecting:"+femaleRdoBtn.isSelected());
		
		
		System.out.println("After Selecting male radio btn");
		//maleRdobtn.click();  //select the male radio button
		femaleRdoBtn.click(); //select the female radio button
		System.out.println("maleRadioBtn :"+maleRdobtn.isSelected());
		System.out.println("FemaleRadioBtn:"+femaleRdoBtn.isSelected());
		
		
		boolean selected =driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("NewsletterstatusEnabled:"+selected);
	}

}
