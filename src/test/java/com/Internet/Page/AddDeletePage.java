package com.Internet.Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Locator.WaitForOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class AddDeletePage {

    private Page page;
	
	public AddDeletePage(Page page)
	{
		this.page=page;	
	}
	

	private Locator addDeleteElementLocator()
	{ return this.page.getByText("Add/Remove Elements");	} 
	
	private Locator addElementBtn()
	{ return this.page.getByText("Add Element");	} 
	
	private Locator deleteElementBtn() 
	{ return this.page.getByText("Delete");} 	
	
	
	public void clickOnAddDeletePage()
	{
		addDeleteElementLocator().click();
	}
		
	public void clickOnAddElementBtn()
	{
		addElementBtn().click();
		deleteElementBtn().waitFor(new WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));		
	}
	
	public void clickOnDeleteElementBtn()
	{
		deleteElementBtn().click();
	    deleteElementBtn().waitFor(new WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(10000));	
	}
	
	public boolean visibilityOfDeleteBtn()
	{
		return deleteElementBtn().isVisible();
		
	}
}
