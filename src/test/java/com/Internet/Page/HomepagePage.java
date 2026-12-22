package com.Internet.Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Locator.WaitForOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class HomepagePage {
	
	//1. initializing the page object
	private Page page;
		
	public HomepagePage(Page page)
	{
       this.page = page;
	}
	
	//2. Locators for the elements on the page.
	private Locator homeLink()
	{ return this.page.locator("xpath=//a[@class='home-link']");}
	
	private Locator homepageTitle()
	{ return this.page.getByText("Welcome to the-internet"); }
	
	private Locator searchInputTab()
	{  return this.page.locator("input#example-filter");  } 
	
	private Locator filteredOption()
	{  return this.page.locator("li"); }
	
	private Locator addDeleteElementLocator()
	{  return this.page.getByText("Add/Remove Elements");	} 
		
	private Locator AdvancedIframesPageLocator() 
	{  return this.page.getByText("Advanced Iframes").first();  }
	
	private Locator advancedShdowDomLocator()
	{ return this.page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Advanced Shadow DOM"));	} 
	 
	private Locator dropDownPageLocator()
	{ return this.page.locator("xpath=//ul//li[21]/a");} 	
     
	private Locator AutoComplete()
	{ return this.page.getByText("Autocomplete").last();     } 	
     
	
	//3. Page Action methods.
	public String getHomePageTitle()
	{
		return page.title();
	}
	
	public String getHomePageURL()
	{
		return page.url();
	}
	
	
	public void clickOnHomePageIcon()
	{
		homeLink().click();
		homepageTitle().waitFor(new WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));		
	}

	
	public String doSearch(String toNavigatePage)
	{
		searchInputTab().fill(toNavigatePage);
		Locator result = filteredOption()
				.filter(new Locator.FilterOptions().setHasText(toNavigatePage))
				.first();
		result.waitFor(new WaitForOptions()
				.setState(WaitForSelectorState.VISIBLE)
				.setTimeout(10000));
		return result.innerText().trim();
	}
	
	
	public AddDeletePage openAddDeletePage()
	{
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Add/Remove Elements").setExact(true)).click();
		page.waitForURL("**/add_remove_elements/**");
		return new AddDeletePage(page);
	}

	public AdvancedFramesPage openAdvancedIFramePage()
	{
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Advanced Iframes").setExact(true)).click();
		return new AdvancedFramesPage(page);
	}

	public AdvancedShadowRootPage openAdvancedShadoDOMPage()
	{
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Advanced Shadow DOM").setExact(true)).click();
		return new AdvancedShadowRootPage(page);
	}

	public DropDownPage openDropDownPage()
	{
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dropdown").setExact(true)).click();
		page.waitForURL("**/dropdown");
		return new DropDownPage(page);
	}

	public AutocompleteTextBoxPage openAutoCompletePage()
	{
		AutoComplete().click();
		page.waitForURL("**/autocomplete");
		return new AutocompleteTextBoxPage(page);
	}
}