package Day32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableDemo {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		//find the total no of rows in a table
		int rows=	driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("all the rows:"+rows);
		
		//find total no of columns in a table
		int columns=	driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("all the columns:"+columns);
		
		//read data from specific rows and columns
		//capture the data from 5th row 1st column
		
		WebElement tabledata =  driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]"));
		//System.out.println("BookName:"+tabledata.getText());  
		
		WebElement data =  driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]//td[3]"));
		//System.out.println("BookName:"+data.getText());  
	
		//read data from all the rows and columns
		/*for(int r=2; r<=rows; r++)
		{
		  for(int c=1; c<=columns; c++) {
			   String value= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			   System.out.print(value+"\t");
		  }
				System.out.println();
		}*/
		
		//print book names whose author is Mukesh
		/*for(int r=2 ;r<=rows;r++) {
			
			String authornames =driver.findElement(By.xpath(" //table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(authornames.equals("Mukesh")) {
				
			  String BookName =	driver.findElement(By.xpath(" //table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
			  System.out.println("Bookname :"+BookName);
			}
		}*/
		
		//find the total price of each book
		
		int total =0;
		for(int r=2 ;r<=rows;r++) {
		String prices =driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
		//System.out.println("prices:"+prices); //prints the price of each book
		
		total =total+Integer.parseInt(prices);  //converting  from String to Integer
		
	}
		System.out.println("Total price of all books:"+total);

}
	
	
}
