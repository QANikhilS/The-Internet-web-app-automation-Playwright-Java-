package com.Internet.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Internet.TestBase.BaseClass;

public class AdvancedShadowDomElementTests extends BaseClass{
	
	
	@BeforeMethod
	public void openAdvancedShadowDomPage()
	{
		advShadowRoot = homepage.openAdvancedShadoDOMPage();
	}
	
	@Test(priority = 1, groups = {"regression"})
	public void openDropdownPage()
	{
	      Assert.assertTrue(getPage().url().contains("shadowdom_advanced"));
	}

	@Test(priority = 2, groups = {"regression","smoke"})
	public void handleShadowRootElement()
	{
		advShadowRoot.verifyShadowRootElement();
		Assert.assertTrue(advShadowRoot.messageAfterClickingShadowDOMelement().equals("You clicked the button in the inner shadow rootXXXXXX"));   //added xxxxx to fail test case.
		 getPage().waitForTimeout(5000);
	}
	

	
}
