package Day39;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinksDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		//capture all the links from website
	  List<WebElement> linklists =	driver.findElements(By.tagName("a"));
	  System.out.println("Total no of links:"+linklists);
	  
	  int no_of_brokenlinks =0;
	  for(WebElement linkelements:linklists) {
		  
		 String hrefattval=  linkelements.getAttribute("href");
		 
		 if(hrefattval == null || hrefattval.isEmpty()) {
			 
			 System.out.println("href attribute value is empty");
			 continue;
		 }
		 
		 //if href contains a value then hit the url on the server and the get the status code
		 // we need to convert href attribute from string to url format
		 
		 URL linkURL = new URL(hrefattval);
		 HttpURLConnection connlinkURL =  (HttpURLConnection) linkURL.openConnection();  //establishes the connection to the server
		 connlinkURL.connect();    //connect to the server and send the request
		 
		 if(connlinkURL.getResponseCode()>=400)
		  {
		    System.out.println(hrefattval+ "---->Broken Link");	 
		    no_of_brokenlinks++;
		  }
		 else {
			 System.out.println(hrefattval+ "---->Not a broken link");
		 }
	  }
		
	  	System.out.println("Total no of broken links:"+no_of_brokenlinks);
	}

}
