package com.Internet.Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DropDownPage {
	
	//1. Initialize page object
	private Page page;
	
	public DropDownPage(Page page)
	{
		this.page = page;
	}
	
	//2. Initialize locators
	private Locator dropDown()
	{ return this.page.locator("#dropdown"); } 
	
	
	//3. Page Action methods
	public void selectOptionByValue(String value)
	{
		dropDown().selectOption(value);
	}
	
	public void selectOptionByVisibleText(String visibleOptionName)
	{
		dropDown().selectOption(visibleOptionName);
	}
	
	public String selectedOptionbyValue()
	{
		return dropDown().inputValue();
	}

}
