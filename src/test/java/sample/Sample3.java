package sample;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

import javax.lang.model.element.Element;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sample3 {
	
	public static void main(String[] args) throws IOException, InterruptedException, AWTException {
		
		 System.setProperty("webdriver.edge.driver", "C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\msedgedriver.exe");
		 
		 WebDriver driver = new EdgeDriver();
		 
		 driver.navigate().to("https://www.facebook.com/");
		 
		 driver.manage().window().maximize();
		 
		 Actions a = new Actions(driver);
		 
		 WebElement email= driver.findElement(By.xpath("//input[@type=\"text\"]"));
	      
		 a.moveToElement(email).perform();
		 
		 Thread.sleep(3000);
		 
		 a.sendKeys(email, "felix@gmail.com").build().perform();
		 
		 WebElement pass = driver.findElement(By.xpath("//input[@type=\"password\"]"));
		 
		 a.moveToElement(pass).sendKeys(pass, "1234tg").build().perform();
		 
		// WebElement login =driver.findElement(By.xpath("//button[text()=\"Log in\"]"));
		 
		 //a.moveToElement(login).click().build().perform();
		 
		 a.contextClick(email).build().perform();
		 
		Robot r = new Robot();
		 
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		a.contextClick(email).perform();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		a.click(pass).perform();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		
		driver.navigate().to("https://demo.guru99.com/test/drag_drop.html");
		WebElement debacc = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[1]"));
		WebElement debamt = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[2]"));
		WebElement crdacc = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[3]"));
		WebElement crdamt = driver.findElement(By.xpath("(//li[@class=\"placeholder\"])[4]"));
		WebElement bank = driver.findElement(By.xpath("//a[text()=\" BANK \"]"));
		WebElement sales = driver.findElement(By.xpath("//a[text()=\" SALES \"]"));
		WebElement amt1 = driver.findElement(By.xpath("//a[text()=\" 5000\"]"));
		WebElement amt2 = driver.findElement(By.xpath("(//a[@class=\"button button-orange\"])[2]"));
		
		a.clickAndHold(amt1).moveToElement(debamt).release().perform();
		a.dragAndDrop(amt2, crdamt).build().perform();
		a.dragAndDrop(bank, debacc).build().perform();
		a.dragAndDrop(sales, crdacc).build().perform();
		
		TakesScreenshot ss = (TakesScreenshot)driver;
		
		File tss = ss.getScreenshotAs(OutputType.FILE);
		File tss1 = new File("C:\\Users\\felix\\eclipse-workspace\\Demo\\target\\ss.png");
		FileUtils.copyFile(tss, tss1);
		
		//driver.quit();
		
	}
	

}
