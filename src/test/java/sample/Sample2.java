package sample;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class Sample2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe" );
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		WebElement email=driver.findElement(By.name("email"));
		
		email.sendKeys("felixraj@gmail.com");
		
		Thread.sleep(3000);
		
		WebElement password = driver.findElement(By.id("pass"));
		
		password.sendKeys("flslnlsclrj@1d");
		
		driver.findElement(By.linkText("Log in")).click();
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> elinks= driver.findElements(By.tagName("a"));
		
		for(int i=0;i<elinks.size();i++) {
			
			WebElement elink =elinks.get(i);
			
			String elink1 = elink.getText();
			
			System.out.println(elink1);
			
		}
		
		WebElement xpath= driver.findElement(By.xpath("//input[@class='lNPl8b']"));
		
		xpath.sendKeys("iphone 17");
		
		xpath.sendKeys(Keys.ENTER);
		
		driver.quit();
		
	}

}
