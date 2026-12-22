package com.Internet.Page;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AutocompleteTextBoxPage {
	
	private Page page;

	public AutocompleteTextBoxPage(Page page) 
	{
     	this.page = page;
	}
	
	
	private Locator txtBxToEntrFruitName()
	{ return this.page.locator("#autocomplete").first();    }
	
	private Locator suggestedFruitsName()
	{ return this.page.locator("#suggestions").first();    }
	
	
	
	public void enterFruitName(String fruitName)
	{
		txtBxToEntrFruitName().fill(fruitName);
	}


	public List<String> getActualFruitsName()
	{
	    List<String> filteredFruits = suggestedFruitsName().allInnerTexts();

	    // Join all fruit names without brackets or commas
	    String str = String.join("", filteredFruits);

	    // Split before every uppercase letter
	    String[] words = str.split("(?=[A-Z])");

	    List<String> actualFruitsName =new ArrayList<>(Arrays.asList(words));
	    // Remove leading and trailing whitespace
	    actualFruitsName.replaceAll(String::strip);

	    return actualFruitsName;
	}
	
}
