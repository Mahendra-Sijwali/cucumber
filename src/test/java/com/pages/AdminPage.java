package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage{
	@FindBy(xpath="a[href='/web/index.php/admin/viewAdminModule']']")
	WebElement adminBtn;

}
