package com.Internet.Tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Internet.TestBase.BaseClass;

public class AutoCompleteTests extends BaseClass {
	
	@BeforeMethod
	public void openTheAutoCompeltePage()
	{   //1. Open the homepage
		autocomplete = homepage.openAutoCompletePage();
    }
	
	@Test(priority = 2, groups = {"regression"})
	public void testAutoCompleteFunctionalityWithExactFruitName()
	{  
		List<String> ExpectedfruitNames = List.of("Cantaloupe","Cherry","Coconut","Cranberry");
		
		autocomplete.enterFruitName("C");
		getPage().waitForTimeout(2000);
		
		List<String> actualFruitNameStrings = autocomplete.getActualFruitsName(); 
		getPage().waitForTimeout(2000);
		getPage().keyboard().press("Escape");
        Assert.assertEquals(actualFruitNameStrings, ExpectedfruitNames); 
    }
	
	
	@Test(priority = 2, groups = {"regression"})
	public void testAutoCompleteFunctionalityWithComparingFirstCharacter()
	{  
		autocomplete.enterFruitName("D");
		getPage().waitForTimeout(2000);
		
		List<String> actualFruitNameStrings = autocomplete.getActualFruitsName(); 
		getPage().waitForTimeout(2000);
		getPage().keyboard().press("Escape");

		boolean result = actualFruitNameStrings.stream().allMatch(fruit -> fruit.startsWith("D"));

        Assert.assertTrue(result, "All fruit names start with 'D'"); 
    }
	
	
	
	
	
	
	
	

}
