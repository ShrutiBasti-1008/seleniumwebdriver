package Day30;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthenticatedPopupAlerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		
		//https://username:password@testpages.herokuapp.com/styled/auth/basic-auth-test.html
		driver.get("https://authorized:password001@https://testpages.herokuapp.com/styled/auth/basic-auth-results.html");
		driver.manage().window().maximize();
	}

}
