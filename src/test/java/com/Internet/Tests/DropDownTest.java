package com.Internet.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Internet.TestBase.BaseClass;

public class DropDownTest extends BaseClass {

	@BeforeMethod(alwaysRun = true)
	public void openDropDownPage() 
	{
		dropDownPage = homepage.openDropDownPage();
	}

	@Test(groups = "regression")
	public void openDropdownPage() 
	{
		Assert.assertTrue(getPage().url().contains("/dropdown"), "Dropdown page did not open");
	}

	@Test(groups = { "regression", "smoke" })
	public void verifyOptionSelectionUsingValue() 
	{
		dropDownPage.selectOptionByValue("2");
		Assert.assertEquals(dropDownPage.selectedOptionbyValue(), "2");
	}

	@Test(groups = { "regression", "smoke" })
	public void verifyOptionSelectionUsingVisibleText() {
		dropDownPage.selectOptionByVisibleText("Option 1");
		Assert.assertEquals(dropDownPage.selectedOptionbyValue(), "1");
	}
}
