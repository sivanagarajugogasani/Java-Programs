package Assignments;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaleElementRetry
{

	public static void clickWithRetry(WebDriver driver, By locator)
	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		int attempts = 0;

		while (attempts < 3)
		{
			try
			{
				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
				element.click();
				break;

			} 
			catch (StaleElementReferenceException e)
			{
				attempts++;
				System.out.println("Stale element found...Retrying " + attempts);
			}
		}
	}
}
