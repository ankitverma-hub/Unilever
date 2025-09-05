package com.crm.Unilever.GenericLibrary;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	
	/**
	 * This method is created to maximize the browser
	 * @param driver
	 */
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * This method is created to give waiting condition 
	 * @param driver
	 */
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	
	/**
	 * This method is created to handle mouse-hover actions
	 * @param driver
	 * @param element
	 */
	public void mouseHover(WebDriver driver,WebElement element) {
		Actions a =new Actions(driver);
		a.moveToElement(element).perform();
	}
	
	
	/**
	 * This method is created to perform right-click actions
	 * @param driver
	 * @param element
	 */
	public void rightClick(WebDriver driver ,WebElement element) {
		Actions a = new Actions(driver);
		a.doubleClick(element).perform();
	}
	
	/**
	 * This method is created to perform double-click actions
	 * @param driver
	 * @param element
	 */
	public void doubleClick(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.doubleClick(element).perform();
	}
	
	/**
	 * This method is created to perform drag and drop actions
	 * @param driver
	 * @param sourceElement
	 * @param targetLocation
	 */
	public void dragAndDrop(WebDriver driver,WebElement sourceElement,WebElement targetLocation) {
		Actions a = new Actions(driver);
		a.dragAndDrop(sourceElement, targetLocation).perform();
	}
	
	/**
	 * This method is created to close the browser
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	/**
	 * This method is created to take screenshots
	 * @param driver
	 * @param name
	 * @throws IOException
	 */
	public void getScreenshot(WebDriver driver,String name) throws IOException {
		JavaUtility j = new JavaUtility();
		String format = j.getDate();
		TakesScreenshot t=(TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshot/"+name+format+".png");
		Files.copy(src, dest);
	}
	
	/**
	 * This method is created to select drop-down element by index-method
	 * @param element
	 * @param value
	 */
	public void selectByIndex(WebElement element,int value) {
		Select s = new Select(element);
		s.selectByIndex(value);
	}
	
	/**
	 * This method is created to select drop-down element by value-method 
	 * @param element
	 * @param value
	 */
	public void selectByValue(WebElement element,String value) {
		Select s = new Select(element);
		s.selectByValue(value);
	}
	
	/**
	 * This method is created to select drop-down element by visibletext-method
	 * @param element
	 * @param value
	 */
	public void selectByVisibleText(WebElement element,String value) {
		Select s = new Select(element);
		s.selectByVisibleText(value);
	}
	
	
	
}
