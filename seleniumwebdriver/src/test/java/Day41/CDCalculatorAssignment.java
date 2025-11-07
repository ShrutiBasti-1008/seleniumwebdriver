package Day41;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CDCalculatorAssignment {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		
		//get the location of the file
		String filepath =  System.getProperty("user.dir")+ "\\testdata\\CDCalculator.xlsx";
		
		//get total no of rows from ExcelUtilis class
		int rows= ExcelUtilis.getRowCount(filepath, "Sheet1");
		
		for(int i=0; i<=rows; i++) {
			//1) read the data from Excel
			 String DepositAmt = ExcelUtilis.getCellData(filepath, "Sheet1", i, 0);
			 String Months = ExcelUtilis.getCellData(filepath, "Sheet1", i, 1);
			 String InterestRate = ExcelUtilis.getCellData(filepath, "Sheet1", i, 2);
			 String Compunding = ExcelUtilis.getCellData(filepath, "Sheet1", i, 3);
			 String Total = ExcelUtilis.getCellData(filepath, "Sheet1", i, 4);
			 String ExpectedRes = ExcelUtilis.getCellData(filepath, "Sheet1", i, 5);
			
			//2) pass the above info to application
			driver.findElement(By.xpath("//input[@id='mat-input-0']")).clear();
			 driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys(DepositAmt);
			 
			 driver.findElement(By.xpath("//input[@id='mat-input-1']")).clear();
			 driver.findElement(By.xpath("//input[@id='mat-input-1']")).sendKeys(Months);
			 
			 driver.findElement(By.xpath("//input[@id='mat-input-2']")).clear();
			 driver.findElement(By.xpath("//input[@id='mat-input-2']")).sendKeys(InterestRate);
			 
			 Thread.sleep(3000);
			 
			 //driver.findElement(By.xpath("//input[@id='mat-input-2']")).clear();
			 //Dropdown (Boostrap) - Not having Select Tag
				WebElement compoundrp = driver.findElement(By.xpath("//mat-select[@id='mat-select-0']"));   //select class object compounddrp will find elelment by id
				compoundrp.click();
				
				List<WebElement> options=driver.findElements(By.xpath("//div[@id='mat-select-0-panel']//mat-option"));
				
				for(WebElement option:options)
				{
					if(option.getText().equals(Compunding))
						option.click();
				}

			 
			 //driver.findElement(By.xpath("//span[@id='cdAPY']")).clear();
			 driver.findElement(By.xpath("//span[@id='cdAPY']")).sendKeys(Total);
			 
			 driver.findElement(By.xpath("//button[@id='CIT-chart-submit']")).click();
			 
			 //validation
			  String Act_amt = driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();
			  if(ExpectedRes.equals(Act_amt))
			  {
				  
				  System.out.println("Test Passed..");
				  //update Result column in excel
				  ExcelUtilis.SetCellData(filepath, "Sheet1", i, 6, "passed");
				  
				  
			  }
			  else {
				  System.out.println("Test Failed");
				  ExcelUtilis.SetCellData(filepath, "Sheet1", i, 6, "failed");
			  }
			  
			 
			
		}
		
		
		
		
		
		
		
	}

}
