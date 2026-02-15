package sample;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sample7{

public static void main(String[] args) throws Exception {
	
	System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
	
	WebDriver driver = new EdgeDriver();
	
	driver.get("https://www.flipkart.com/");
	
	driver.manage().window().maximize();
	
	Thread.sleep(2000);
	
	WebElement search = driver.findElement(By.xpath("(//input[@name=\"q\"])[1]"));
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	js.executeScript("arguments[0].setAttribute('value','Iphone')", search);
	
	WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type=\"submit\"]")));
	
	js.executeScript("arguments[0].click()", button);
	
	search.sendKeys("Iphone",Keys.ENTER);
	
	WebElement contact = driver.findElement(By.xpath("(//a[@class=\"wI1dRI\"])[1]"));
	
	js.executeScript("arguments[0].scrollIntoView(true)", contact);
	
	js.executeScript("arguments[0].click()", contact);
	
	driver.get("https://practice.expandtesting.com/shadowdom#google_vignette");
	
	WebElement shadow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"shadow-host\"]")));
	
	js.executeScript("arguments[0].shadowRoot.querySelector('button').click()", shadow);
	
	Object value = js.executeScript("return arguments[0].shadowRoot.querySelector('button').textContent.trim()", shadow);
	
	System.out.print(value);
	
	
	}
	
}