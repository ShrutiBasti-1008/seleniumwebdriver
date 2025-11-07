package Day47;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageUsingPageFactory {

	WebDriver driver;
	//constructor
	LoginPageUsingPageFactory(WebDriver driver){
		
		this.driver = driver;
		PageFactory.initElements(driver, this);  //mandatory requirement for pagefactory
		
	}
	
	//Locators
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement txt_username;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btn_login;
	
	
	//Action methods
	public void setUserName(String user) {
		txt_username.sendKeys(user);
	}
	
	public void setPassword(String pwd) {
		txt_password.sendKeys(pwd);
	}
	
	public void setbtnLogin() {
		btn_login.click();
	}
	
}
