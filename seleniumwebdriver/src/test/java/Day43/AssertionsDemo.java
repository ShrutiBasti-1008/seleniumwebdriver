package Day43;


import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {

//below is the demo why conditional statement is not used for validation
//here the logic gets failed but the test method is still displayed as passed
//hence, we go for assertions
	
	@Test
	void testTitle() {
		
		String exp_title ="opencart";
		String act_title="openshop";
		/* if(act_title.equals(exp_title)) {
			 
			 System.out.println("Test passed");
		 }
		 else
		 {
			 System.out.println("Test failed");
		 }*/
		
		Assert.assertEquals(act_title, exp_title);
	}
	
	
}
