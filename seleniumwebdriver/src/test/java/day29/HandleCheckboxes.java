package day29;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//how to select the check box
		WebElement checkbox =  driver.findElement(By.xpath("//input[@id='sunday']"));
		System.out.println("Before .."+checkbox.isSelected());
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		System.out.println("After..:"+checkbox.isSelected());
		
		//capturing all the checkboxes
		List<WebElement> checkboxes =  driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Total no of checkboxes:"+checkboxes.size());

		//selecting all the checkboxes
		/*for(int i=0;i<checkboxes.size();i++) {
			
			checkboxes.get(i).click();
			
		}*/
		
		//using for-each loop
		/*for(WebElement chckbox:checkboxes) {
			chckbox.click();
			
		}*/
	
		// selecting last 3 checkboxes from the end
		//7-3 =4 
		/*for(int i=checkboxes.size()-3; i<checkboxes.size(); i++) {
			
			checkboxes.get(i).click();
		}*/
		
		//select first 3 checkboxes
		/*for(int i=0 ;i<checkboxes.size()-4; i++) {
			checkboxes.get(i).click();
		}
		 Thread.sleep(5000);
		
		//Select or unselect checkboxes
		for(WebElement chkbox :checkboxes) {
			if(chkbox.isSelected())
			{
				chkbox.click();  // here it performs unselect 
			}
			else {
				chkbox.click();  //select
			}
		}*/
		
		
		//get the label 
		
		String weekname ="Sunday";
		
		switch(weekname) {
		
			case "Sunday" : driver.findElement(By.xpath("//input[@id='sunday']")).click();
					  		break;
			case "Monday" : driver.findElement(By.xpath("//input[@id='monday']")).click();
							break;
			case "Tuesday" : driver.findElement(By.xpath("//input[@id='tuesday']")).click();
							break;
			case "Wednesday" : driver.findElement(By.xpath("//input[@id='wednesday']")).click();
							break;
			case "Thursday" : driver.findElement(By.xpath("//input[@id='thursday']")).click();
							break;
			case "Friday" : driver.findElement(By.xpath("//input[@id='friday']")).click();
							break;
			case "Saturday" : driver.findElement(By.xpath("//input[@id='saturday']")).click();
							break;
			default :System.out.println("Invalid week name");
	  	
		}
	}

}
