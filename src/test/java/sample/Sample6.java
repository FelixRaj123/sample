package sample;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Sample6{

public static void main(String[] args) throws Exception {
	
	System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
	
	WebDriver driver = new EdgeDriver();
	
	driver.get("https://vinothqaacademy.com/iframe/");
	
	WebElement table = driver.findElement(By.xpath("//iframe[@name=\"employeetable\"]"));
	
	driver.switchTo().frame(table);
	
	WebElement table1 = driver.findElement(By.xpath("//table[@id=\"myTable\"]"));
	
	List<WebElement> row = table1.findElements(By.xpath("//tbody//tr"));
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	for(int i=0;i<row.size();i++) {
		
		List<WebElement> checkboxCell = row.get(i).findElements(By.xpath("//td//input[@type=\"checkbox\"]"));
			   
			WebElement click =checkboxCell.get(i);
			
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", click);
			
			click.click();
			
		}
	
		
			}
		
	}
	
