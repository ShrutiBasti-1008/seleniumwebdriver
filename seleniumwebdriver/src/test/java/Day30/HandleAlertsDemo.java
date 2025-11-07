package Day30;

import java.security.cert.X509Certificate;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlertsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
		driver.manage().window().maximize();
		
		//Normal button with OK button
		//driver.findElement(By.xpath("//input[@id='alertexamples']")).click(); //opens the alert box
		//Thread.sleep(5000);
		//Alert myalert =  driver.switchTo().alert(); // storing the alert locater in a variable which is of the type Alert
		//myalert.accept();
		
		//another way 
		//driver.switchTo().alert().accept();

		// how to handle confirmation alert box
		/*driver.findElement(By.xpath("//input[@id='confirmexample']")).click();
		Thread.sleep(3000);
		//driver.switchTo().alert().accept();  //closes alert box using OK button
		driver.switchTo().alert().dismiss(); // closes the alert box using cancel button*/
		
		
		// how to handle prompt alert box
		driver.findElement(By.xpath("//input[@id='promptexample']")).click();  
		Thread.sleep(5000);
		Alert myalert =  driver.switchTo().alert();
		  
		System.out.println("Text msg on alert:"+  myalert.getText());
		myalert.sendKeys("welcome to automation testing");
		myalert.accept();
		
		String result=  driver.findElement(By.xpath("//p[@id='promptreturn']")).getText();
		System.out.println("Result: "+result); 
		
		
	}

}
