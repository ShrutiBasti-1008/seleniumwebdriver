package Day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculatorDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
		 String filepath = System.getProperty("user.dir")+"\\testdata\\Calulator.xlsx";
		 int rows = ExcelUtilis.getRowCount(filepath, "Sheet1");  //call rowcount method from ExcelUtilis class
		 
		 for(int i=0; i<=rows; i++) {
			 
			 //1) read the data from excel
			  String princ =  ExcelUtilis.getCellData(filepath, "Sheet1", i, 0);
			 String rateofinterest = ExcelUtilis.getCellData(filepath, "Sheet1", i, 1);
			  String period = ExcelUtilis.getCellData(filepath, "Sheet1", i, 2);
			 String year = ExcelUtilis.getCellData(filepath, "Sheet1", i, 3);
			 String  fre =  ExcelUtilis.getCellData(filepath, "Sheet1", i, 4);
			 String exp_maturityval = ExcelUtilis.getCellData(filepath, "Sheet1", i, 5);
			 
			 //2) pass above data into application
			 driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(princ);
			 driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofinterest);
			 driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period);
			Select yrdropdown = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			yrdropdown.selectByVisibleText(year);
			
			Select fredropdown = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fredropdown.selectByVisibleText(fre);
			
			driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click();     //click on calcuate button
			
			//3) validation part
			
			String act_mat_val =  driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			
			if(Double.parseDouble(exp_maturityval) == Double.parseDouble(act_mat_val)) {
				
				System.out.println("Test passed");
				ExcelUtilis.SetCellData(filepath, "Sheet1", i, 7, "passed");
			}
			
			else {
				System.out.println("Test failed");
				ExcelUtilis.SetCellData(filepath, "Sheet1", i, 7, "failed");
				
			}
			
			driver.findElement(By.xpath("//img[@class='PL5']")).click();  //click on the clear button
			 
		 }
		  driver.quit();
		 
	}

}
