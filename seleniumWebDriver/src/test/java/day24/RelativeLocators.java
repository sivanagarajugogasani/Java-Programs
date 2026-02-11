package day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators
{

	public static void main(String[] args)
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement pwField = driver.findElement(By.xpath("//input[@name='password']"));
		
		WebElement userIdField = driver.findElement(RelativeLocator.with(By.tagName("input")).above(pwField));
		userIdField.sendKeys("Admin");
		pwField.sendKeys("admin123");
		
		
		
		WebElement btn = driver.findElement(RelativeLocator.with(By.cssSelector("button[type='submit']")).below(pwField));
		btn.click();

	}
}