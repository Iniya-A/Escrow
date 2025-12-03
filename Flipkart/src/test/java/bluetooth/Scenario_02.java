package bluetooth;

import java.awt.AWTException;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;

public class Scenario_02 {
	@Test
	public  void flipkart() throws InterruptedException, AWTException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      WebDriverWait ew = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Bluetooth Speakers");   
		driver.findElement(By.xpath("//button")).click();
		driver.findElement(By.xpath("//div[.='Brand']")).click();
		Thread.sleep(2000);
		WebElement boat = driver.findElement(By.xpath("//div[.='boAt']"));
		ew.until(ExpectedConditions.visibilityOf(boat)).click();
		Thread.sleep(2000);
		WebElement rating = driver.findElement(By.xpath("//div[.='4★ & above']"));
		ew.until(ExpectedConditions.visibilityOf(rating)).click();
		Thread.sleep(2000);
		WebElement price = driver.findElement(By.xpath("//div[.='Price -- Low to High']"));
		ew.until(ExpectedConditions.visibilityOf(price)).click();
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		WebElement Product = driver.findElement(By.xpath("(//div[@class='RGLWAk'])[1]"));
        ew.until(ExpectedConditions.visibilityOf(Product));
		a.contextClick(Product).perform();
		
		Robot r = new Robot();
		
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
	
		
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Set<String> tabs = driver.getWindowHandles();
		for(String tab:tabs)
		{
			driver.switchTo().window(tab);
		}
		
		Thread.sleep(2000);

		 WebElement offer = driver.findElement(By.xpath("//div[.='Available offers']"));

//		Thread.sleep(2000);

		if(offer.isDisplayed())
		{
			List<WebElement> offers = driver.findElements(By.xpath("//div[.='Available offers']/..//span/li"));
             System.out.println("Total Available Offers: " + offers.size());
		}
		else {
		    System.out.println("There are no offers.");
		}
		
		System.out.println("Product unavailable — could not be added to cart.");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		js.executeScript("window.scrollBy(0,200)");
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./screenshot/result.png");
		FileHandler.copy(temp, perm);

		
	driver.quit();
		
	}

}
