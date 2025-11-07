package Day47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//this method is without using page factory
public class LoginPage {
	
	WebDriver driver;
	
	//constructor to initiate the web driver
	LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	//Locators to locate the web elements
	By txt_usrname_loc = By.xpath("//input[@placeholder='Username']");
	By txt_pwd_loc =  By.xpath("//input[@placeholder='Password']");
	By btn_login_loc =  By.xpath("//button[normalize-space()='Login']");
	
	//Action Methods
	public void setUsername(String user) {
		driver.findElement(txt_usrname_loc).sendKeys(user);
		
	}
	
	public void setPassword(String pwd) {
		driver.findElement(txt_pwd_loc).sendKeys(pwd);
	}
	
	public void setLoginBtn() {
		driver.findElement(btn_login_loc).click();
	}
	
	
}
