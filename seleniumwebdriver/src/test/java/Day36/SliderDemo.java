package Day36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   //Implicit wait method
		driver.get("https://simeydotme.github.io/jQuery-ui-Slider-Pips/");  
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement min_slider = driver.findElement(By.xpath("//body/section[@class='content']/section[@class='content__main']/section[@id='styling']/section[@id='styling-alternating-labels']/div[@class='tabs-content']/div[@id='styling-alternating-labels-result']/div[@id='alternating-slider']/span[1]"));
		System.out.println("range of min slider:"+min_slider.getLocation());
		
		act.dragAndDropBy(min_slider, 100, 0).perform();
		
		System.out.println("range of min slider after moving:"+min_slider.getLocation());
		
		WebElement max_slider =  driver.findElement(By.xpath("//div[@id='styling-alternating-labels-result']//span[4]"));
		System.out.println("Range of max_slider:"+max_slider.getLocation());
		act.dragAndDropBy(max_slider, -100, 0).perform();  //decrease the x axis value
		System.out.println("range of max slider after moving:"+max_slider.getLocation());
		
	}

}
