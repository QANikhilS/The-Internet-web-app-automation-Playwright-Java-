package com.Internet.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Internet.TestBase.BaseClass;

public class AddDeleteTests extends BaseClass{
	

	@BeforeMethod
	public void openAddDeleteElementPage() {
	    addDeletePage = homepage.openAddDeletePage();
	}

    @Test(groups = "smoke")
    public void verifyAddDeleteElementPageIsOpened() 
    {
        Assert.assertTrue(getPage().url().contains("add_remove_elements"), "Add/Remove Elements page did not open");
    }

    @Test(groups = {"regression", "smoke"})
    public void verifyAddElementFunctionality() 
    {
        addDeletePage.clickOnAddElementBtn();
        Assert.assertTrue(addDeletePage.visibilityOfDeleteBtn(),  "Delete button should appear after clicking Add Element");
    }

    @Test(groups = "regression")
    public void verifyDeleteElementFunctionality() 
    {
        // Each test gets a fresh browser context, so create the element in this test.
        addDeletePage.clickOnAddElementBtn();
        Assert.assertTrue(addDeletePage.visibilityOfDeleteBtn());
        addDeletePage.clickOnDeleteElementBtn();
        Assert.assertFalse(addDeletePage.visibilityOfDeleteBtn(), "Delete button should disappear after clicking Delete");
    }

}
