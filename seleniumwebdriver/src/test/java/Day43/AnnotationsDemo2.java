package Day43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*1) login ----@BeforeClass
 * 2) Search----@Test
 * 3) Adv Search---@Test
 * 3) logout----@AfterClass
 * 
 * 
 */

public class AnnotationsDemo2 {

	@BeforeClass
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
	
	@AfterClass
	void logout() {
		System.out.println("Logged out....");
	}
	
	
}
