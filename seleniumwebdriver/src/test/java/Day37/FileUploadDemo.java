package Day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://testautomationpractice.blogspot.com/");  
		driver.manage().window().maximize();
		
		/*driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Selenium Automation Testing Udemy course - Pavan Kumar\\study materials\\shruti.txt");
		String filename = driver.findElement(By.xpath("//input[@id='singleFileInput']")).getText();
		System.out.println("Filename:"+filename);
		
		if(filename.equals("shruti.txt")) {
			
			System.out.println("File is successfully uploaded");
		}
		else
		{
			System.out.println("File is not uploaded");
		}
		*/
		//Multiple files upload
		String file1 = "C:\\Selenium Automation Testing Udemy course - Pavan Kumar\\study materials\\shruti.txt";
		String file2 ="C:\\Selenium Automation Testing Udemy course - Pavan Kumar\\study materials\\Aryan.txt";
		
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1 + "\n" + file2);
		int no_of_files = driver.findElements(By.xpath("//input[@id='multipleFilesInput']")).size();
		System.out.println("files uploaded: "+no_of_files);
		if(no_of_files ==2) {
			System.out.println("All files uploaded successfully");
		}
		else
		{
			System.out.println("Files not uploaded");
		}
	}

}
