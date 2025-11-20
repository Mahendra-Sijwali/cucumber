package com.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.setup.BaseSteps;



public class LoginPage extends BasePage {
	
	JavascriptExecutor ex = (JavascriptExecutor)BaseSteps.getDriver();
	
	
	@FindBy(css = "input[name='username']")
	WebElement usernameInput;
	
	@FindBy(css = "input[name='password']")
	WebElement passwordInput;
	
	@FindBy(css = "button[class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
	WebElement loginBtn;
	
	@FindBy(css= "h5[class$='login-title']")
	WebElement loginTitle;
	
	@FindBy(css = "span > h6")
	WebElement dashboardLink;
	
	@FindBy(css="i[class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement dropdown;
	
	@FindBy(xpath = "//a[text()='Logout']")
	WebElement logout;
	
	public void enterUsername(String username) {
		usernameInput.clear();
		usernameInput.sendKeys(username);
	}
	public void enterPassword(String pass) {
		passwordInput.clear();
		passwordInput.sendKeys(pass);
	}
	
	public void clickLogin() {
		ex.executeScript("arguments[0].scrollIntoView();", loginBtn);
		loginBtn.click();
	}
	
	
	
	public void verifyLoginPage() {
		Assert.assertTrue(loginTitle.isDisplayed());
	}
	
	public void verifyDashboardPage() {
		
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		waitForClickable(dashboardLink);
		if (dashboardLink.isDisplayed()) {
			Assert.assertTrue(true);
		} else
			Assert.assertTrue(false);
	}
	
	
	public void logout() throws InterruptedException {
	
		dropdown.click();
		Thread.sleep(2000);
		ex.executeScript("arguments[0].click();",logout);
	}
}
