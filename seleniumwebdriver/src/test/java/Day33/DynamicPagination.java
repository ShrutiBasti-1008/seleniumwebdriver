package Day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagination {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		
		driver.manage().window().maximize();
		//get the total no of pages
		
		int no_of_pages =driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
		System.out.println("text length:"+no_of_pages);
		//int no_of_pages = text.length();
		
		//repeating pages
		for(int p=1; p<=no_of_pages; p++) {
			
			if(p>1) {
				 WebElement pagination= driver.findElement(By.xpath("//a[normalize-space()="+p+"]"));
				pagination.click();
				Thread.sleep(3000);
			}
			//count the no of rows in a table
			int no_of_rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
			
			for(int i=1; i<= no_of_rows; i++) {
				
				//get the Name column data
				String Name =  driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[2]")).getText();
				
				//get the price column data
				String Price=  driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[3]")).getText();
			
			
				//select the checkbox
				
				WebElement selectbox =driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]//td[4]"));
				 if(!selectbox.isSelected()) {
					 
					 driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr["+i+"]/td[4]/input[@type='checkbox']")).click();
				 }
				
				
				System.out.println("Name:"+Name +"\t" +"Price:"+Price);
			}
			
			
		}
		
		
	}

}
