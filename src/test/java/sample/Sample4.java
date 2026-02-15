package sample;

import java.util.Collections;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample4 {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		driver.findElement(By.xpath("//button[contains(text(),'click')]")).click();
		
		Alert alert = driver.switchTo().alert();
		
		alert.accept();
		
		driver.findElement(By.xpath("(//a[@class=\"analystic\"])[2]")).click();
		
		driver.findElement(By.xpath("//button[@class=\"btn btn-primary\"]")).click();
		
		alert.dismiss();
		
		driver.findElement(By.xpath("(//a[@class=\"analystic\"])[3]")).click();
		
		driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();
		
		String prompt = alert.getText();
		
		alert.sendKeys("felixraj");
		
		alert.accept();
		
		System.out.println(prompt);
		
		driver.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		
		WebElement dd =driver.findElement(By.tagName("select"));
		
		Select select = new Select(dd);
		
		select.selectByIndex(22);
		
		select.selectByValue("AGO");
		
		String country = select.getFirstSelectedOption().getText();
		
		System.out.print(country);
		
		List<WebElement> countrylist = select.getOptions();
		
		System.out.println("Single value dropdown");
		
		for(int i =countrylist.size();i>0;i--) {
			
			System.out.println(countrylist.get(i-1).getText());
			
		}
		
		driver.navigate().to("https://demoqa.com/select-menu");
		
		WebElement a1 = driver.findElement(By.xpath("//select[@id=\"cars\"]"));
		Select select1 = new Select(a1);
		boolean b = select1.isMultiple();
		
		System.out.println(b);
		select1.selectByIndex(0);
		Thread.sleep(3000);
		select1.selectByVisibleText("Opel");
		
		String value = select1.getFirstSelectedOption().getText();
		
		System.out.println(value);
		
		System.out.println();
				
		select1.deselectAll();
		
		List<WebElement> car = select1.getOptions();
		
		Collections.reverse(car);
		
		System.out.println("Multi value dropdown");
		
		for(WebElement x:car) {
			
			System.out.println(x.getText());
			
		}
		
		WebElement a2 = driver.findElement(By.xpath("//select[@id=\"oldSelectMenu\"]"));
		
		Select select2 = new Select(a2);
		
		System.out.println(select2.isMultiple());
		
	}

}
