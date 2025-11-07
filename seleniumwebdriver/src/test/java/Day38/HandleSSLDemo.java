package Day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleSSLDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);  //accepts SSL Certificates
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://expired.badssl.com/"); 
		System.out.println("Title of the page:"+driver.getTitle()); //privacy errors

	}

}
