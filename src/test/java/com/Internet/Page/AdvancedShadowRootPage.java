package com.Internet.Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AdvancedShadowRootPage {

	//1. initializing the page object
	private Page page;
	
	public AdvancedShadowRootPage(Page page)
	{
		this.page=page;	
	}
	
	//2. Locators for the elements on the page.
	private Locator elementFromShadowRoot()
	{ return this.page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Click me"));	} 

	private Locator conformationMsfOfElementClick()
	{ return this.page.getByText("You clicked the button in the inner shadow root") ;	} 

	
	
	
   	//3. Page Action methods.
    public void verifyShadowRootElement()
    {
    	elementFromShadowRoot().click();
    }
    
    public String messageAfterClickingShadowDOMelement()
	{
		return conformationMsfOfElementClick().textContent();
	}


}