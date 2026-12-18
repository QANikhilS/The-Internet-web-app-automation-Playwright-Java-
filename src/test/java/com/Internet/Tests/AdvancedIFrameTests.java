package com.Internet.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Internet.TestBase.BaseClass;

public class AdvancedIFrameTests extends BaseClass{
	
	@BeforeMethod
	public void openAddAdvancedIFramePage()
	{
		adviframePage = homepage.openAdvancedIFramePage();
	}
	
	
	@Test(priority = 1, groups = {"regression"})
	public void openAdvancedIframePage()
	{
         Assert.assertTrue(getPage().url().contains("iframes_advanced"));
	}

	
	@Test(priority = 2, groups = {"regression","smoke"})
	public void verifySandboxFrameButton()
	{
		adviframePage.clickOnTheSendMessageBtnFromFrame();
		Assert.assertTrue(adviframePage.messageFromFrame1().equalsIgnoreCase("Message from the sandboxed frame: hello"));
	}

	
}
