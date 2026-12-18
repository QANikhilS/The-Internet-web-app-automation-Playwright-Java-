package com.Internet.Page;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AdvancedFramesPage {

	//1. initializing the page object
	private Page page;

	public AdvancedFramesPage(Page page)
	{
		 this.page = page;		
	}

	//2. Locators for the elements on the page.
	private Locator helloMessageFromFrame1()
	{ return this.page.getByText("Message from the sandboxed frame: hello"); }
	
	
	
	//3. Page Action methods.
	public void clickOnTheSendMessageBtnFromFrame()
	{
		FrameLocator FramesandboxFrameLocator = page.frameLocator("#sandboxed-frame"); 
		FramesandboxFrameLocator.getByText("Send a message to the page").click();
	}
	
    public String messageFromFrame1()
    {
        return helloMessageFromFrame1().textContent();
    }

}
