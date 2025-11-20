package com.pages;
import com.hooks.AppHooks;
import com.parameters.ExcelReader;
import com.parameters.PropertyReader;
import com.setup.*;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;
	private WebDriverWait wait;
	public static List<Map<String,String>> data;
	
	public BasePage() {
		this.driver = BaseSteps.getDriver();
		
		PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public static void loadData() {
		String path = PropertyReader.get("TestDataPath");
		String sheet = PropertyReader.get("TestDataSheetName");
		String tag = AppHooks.currentTag;
		
		data = ExcelReader.getRowByTag(path, sheet, tag);
		if(data==null)
		{
			throw new RuntimeException("no test data found for tag"+tag);
		}
	}
	
	protected void waitForVisiblity(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	protected void waitForClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	protected void click(WebElement element) {
		waitForVisiblity(element);
		element.click();
	}
}
