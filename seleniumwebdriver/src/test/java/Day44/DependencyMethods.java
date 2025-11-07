package Day44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {

	@Test(priority = 1)
	void openapp() {
		Assert.assertTrue(false);   // if openapp method fails, then all the dependency methods should not execute
		
	}
	
	@Test(priority = 2, dependsOnMethods = {"openapp"})  //mention the dependency class 
	void login() {
		Assert.assertTrue(true);
	}
	
	@Test(priority = 3, dependsOnMethods = {"login"})
	void search() {
		Assert.assertTrue(true);
	}
	
	@Test(priority = 4, dependsOnMethods = {"login","search"})
	void advsearch() {
		Assert.assertTrue(true);
	}
	
	@Test(priority = 5, dependsOnMethods = {"login"})
	void logout() {
		Assert.assertTrue(true);
	}
}
