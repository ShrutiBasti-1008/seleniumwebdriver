package Day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		
		//https://username:password@testpages.herokuapp.com/styled/auth/basic-auth-test.html
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		 WebElement drpCountryElement =  driver.findElement(By.xpath("//select[@id='country']"));
		 
		 Select drpCountry = new Select(drpCountryElement);
		 
		 //select options from the dropdown
		 // selectbyVisibleText()
		 //selectByValue()
		 //slectByIndex()
		 
		 //drpCountry.selectByVisibleText("Japan");
		 //drpCountry.selectByValue("uk");  //passing the value of the element
		 //drpCountry.selectByIndex(4);
		 
		 //capture all the options from the dropdown
		List<WebElement> options = drpCountry.getOptions();
		System.out.println("total no of options in dropdown:"+options.size());
		 
		//printing the captured options on window
		for(int i=0; i<options.size(); i++)
		{
			System.out.println(options.get(i).getText());
		}
		
		 //using enhanced for loop
		/*for(WebElement opt:options) {
			
			System.out.println(opt.getText());
		}*/

	}

}
