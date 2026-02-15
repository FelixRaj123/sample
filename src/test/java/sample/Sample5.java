	package sample;
	
	import java.util.*;
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.WindowType;
	import org.openqa.selenium.edge.EdgeDriver;
	
	public class Sample5 {
		
		public static void main(String[] args) throws InterruptedException {
			
			System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
			
			WebDriver driver = new EdgeDriver();
			
			driver.navigate().to("https://www.flipkart.com/");
			
			Thread.sleep(2000);
			
		    driver.findElement(By.xpath("//input[@class=\"lNPl8b\"]")).sendKeys("Iphone",Keys.ENTER);
		    
		    String parent = driver.getWindowHandle();
		    
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[1]")).click();
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[2]")).click();
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[3]")).click();
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[4]")).click();
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[5]")).click();
		    driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[6]")).click();
		    
		    Set<String> children = driver.getWindowHandles();
		    
		    List<String> children1 = new LinkedList<>(children);
		    
		    for(String x: children1){
		    	
		    	System.out.println(x);
		    	
		    }
		    
		    for(String x: children1) {
		    	
		    	if(!x.equals(parent)) {
		    		driver.switchTo().window(x);
		    		driver.close();
		    		
		    	}
		    	
		    }
		    
		    driver.switchTo().window(parent);
		    
		    
		    driver.switchTo().newWindow(WindowType.TAB);
		    
		    driver.get("https://vinothqaacademy.com/iframe/");
		    
		    Thread.sleep(5000);
		    
		    WebElement alert = driver.findElement(By.xpath("//iframe[@name=\"popuppage\"]"));
		    
		    driver.switchTo().frame(alert);
		    
		    Thread.sleep(3000);
		    
		    WebElement confirmBtn= driver.findElement(By.xpath("//button[@name=\"confirmalertbox\"]"));
		    
		    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", confirmBtn);
		    
		    Thread.sleep(3000);
		    
		    confirmBtn.click();
		    
		    Alert alert1 = driver.switchTo().alert();
		    
		    alert1.accept();
		    
		    driver.switchTo().defaultContent();
		    
		    String a1 =driver.switchTo().frame(0).getTitle();
		    
		    System.out.println(a1);
		    
		    driver.switchTo().defaultContent();
		    
		    driver.switchTo().frame("registeruser");
		    
		    driver.findElement(By.xpath("(//input[@name=\"vfb-5\"])")).sendKeys("Felix");
		    
		    driver.findElement(By.xpath("//input[@name=\"vfb-7\"]")).sendKeys("Raj");
		    
		    driver.switchTo().window(parent).close();
		   
		    driver.quit();
			
		}
	
	}
