package com.Internet.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Internet.AppConstants.AppConstants;
import com.Internet.TestBase.BaseClass;

public class HomePageTests extends BaseClass{
	
	@Test(priority = 1, groups = {"regression"})
	public void openHomePage()
	{
        Assert.assertTrue(homepage.getHomePageTitle().equals(AppConstants.APP_TITLE));
	}

	@Test(priority = 2, groups = {"regression","smoke"})
	public void checkSearchFunctionality()
	{
		String expectedPageToSearch = "Dropdown Pick an option from a select list";
		String filteredPageNameString = homepage.doSearch(expectedPageToSearch);
        Assert.assertTrue(filteredPageNameString.equals(expectedPageToSearch));	
        getPage().waitForTimeout(5000);
	}
	

	
}
