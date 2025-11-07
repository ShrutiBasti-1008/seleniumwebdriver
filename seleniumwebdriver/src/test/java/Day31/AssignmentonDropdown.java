package Day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentonDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//part1
		
		/*WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		
		WebElement list=  driver.findElement(By.xpath("//select[@id='country-list']"));
		Select countrylist = new Select(list);
		
		//count the total no of options
		List<WebElement>  county =   countrylist.getOptions();
		System.out.println(county.size());
		
		//print all the options
		for(WebElement  counlist :county) {
			   System.out.println(counlist.getText());  
		}
		
		//select one option from dropdown
		countrylist.selectByVisibleText("India");*/
		
		/*-------End of part1-----------*/
		
		
		//part2
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//login details
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		//open PIM option
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		
		//selcting the dropdown
		
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[1]")).click();
		
		//selecting single option
		driver.findElement(By.xpath("//div[@class='oxd-select-text-input'][normalize-space()='Full-Time Permanent']")).click();
		
	}

}
