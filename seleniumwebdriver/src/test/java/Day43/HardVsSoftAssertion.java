package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion {

	//@Test
	void test_hardassertions() {
		
		System.out.println("Testing...");
		System.out.println("Testing...");
		
		Assert.assertEquals(1, 2);  
		// After inserting hard assertions and if it fails then the following statements will not be executed
		
		System.out.println("Testing...");
		System.out.println("Testing...");
	}
	
	
	@Test
	void test_softAssertion() {
		System.out.println("Testing...");
		System.out.println("Testing...");
		
		SoftAssert sc = new SoftAssert();
		sc.assertEquals(3, 1);  //softassertion object is created
		
		
		System.out.println("Testing...");
		System.out.println("Testing...");
		
		sc.assertAll();  //mandatory 
	}
	
}
