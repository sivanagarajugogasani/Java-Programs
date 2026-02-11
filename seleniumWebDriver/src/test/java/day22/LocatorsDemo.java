package day22;
import java.time.Duration;
// Program to find out total number of links and images
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
	//	ChromeOptions options =new ChromeOptions();
	//	options.addArguments("--headless=new");
	//	WebDriver driver = new ChromeDriver(options);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/index.html");
		
		List<WebElement> totalLinks = driver.findElements(By.tagName("a"));
		System.out.println(totalLinks.size());
		
		List<WebElement> totalImages = driver.findElements(By.tagName("img"));
		System.out.println(totalImages.size());
		
		WebElement product1 = driver.findElement(By.linkText("Samsung galaxy s6"));
		product1.click();
		
		driver.findElement(By.linkText("Add to cart")).click();
		
		//Alert alert = driver.switchTo().alert();
		//alert.accept();
	}

}
