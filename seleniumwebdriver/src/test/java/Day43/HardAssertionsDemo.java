package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionsDemo {

	@Test
	void test() {
		
	 //Assert.assertEquals("abc", "abc");
	// Assert.assertEquals("xyz", 1235);
	 
	 //Assert.assertNotEquals(123, 123);  //failed
	 //Assert.assertNotEquals(154, 256);  //passed
		
	//Assert.assertTrue(false);  //failed
	//Assert.assertTrue(true);   //pass
	
	Assert.assertTrue(1==2);  //fail
	Assert.assertTrue(1==1);  //true
	
	Assert.fail();  // simply fails the assertions
	Assert.assertFalse(1==2); //pass
	
	
	
 	 
		
	}
}
