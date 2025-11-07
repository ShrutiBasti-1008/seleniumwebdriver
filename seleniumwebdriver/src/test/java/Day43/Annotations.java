package Day43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*1) login ----@BeforeMethod
 * 2) Search----@Test
 * 3) logout----@AfterMethod
 * 4) login
 * 5) Adv Search
 * 6) logout
 * 
 * 
 */

public class Annotations {

	@BeforeMethod
	void login() {
		
		System.out.println("Logged in....");
	}
	
	@Test(priority = 1)
	void Search()
	{
		System.out.println("Search....");

}
	@Test(priority = 2)
	void AdvSearch() {
		
		System.out.println("Advanced Search..");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("Logged out....");
	}
	
	
}
