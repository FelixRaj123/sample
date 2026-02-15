package sample;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sample8 {
	
	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
		
		WebDriver driver =  new EdgeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		String wh = driver.getWindowHandle();
		
		System.out.print(wh);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@class=\"lNPl8b\"]")));
		
		search.sendKeys("Iphone",Keys.ENTER);
		
		List<WebElement> childwindow = driver.findElements(By.xpath("//div[@class=\"RG5Slk\"]"));
		
		for(WebElement x: childwindow) {
			
			x.click();
			
		}
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		driver.switchTo().newWindow(WindowType.TAB).get("https://ui.vision/demo/webtest/frames/");
		
		WebElement frame = driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
		
		driver.switchTo().frame(frame);
		
		WebElement button = driver.findElement(By.xpath("(//div[@class=\"vd3tt\"])[3]"));
		
		js.executeScript("arguments[0].scrollIntoView(true)", button);
		
		js.executeScript("arguments[0].click()", button);
		
		
		
	}

}
