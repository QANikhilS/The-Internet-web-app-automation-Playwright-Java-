
package com.Internet.TestBase;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.Internet.Page.AddDeletePage;
import com.Internet.Page.AdvancedFramesPage;
import com.Internet.Page.AdvancedShadowRootPage;
import com.Internet.Page.AutocompleteTextBoxPage;
import com.Internet.Page.DropDownPage;
import com.Internet.Page.HomepagePage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseClass {

	// ThreadLocal browser resources
	private static final ThreadLocal<Playwright> threadLocalPlaywright = new ThreadLocal<>();

	private static final ThreadLocal<Browser> threadLocalBrowser = new ThreadLocal<>();

	private static final ThreadLocal<BrowserContext> threadLocalBrowserContext = new ThreadLocal<>();

	private static final ThreadLocal<Page> threadLocalPage = new ThreadLocal<>();

	// Test-specific objects
	protected Logger log;
	protected Properties prop;

	protected HomepagePage homepage;
	protected AddDeletePage addDeletePage;
	protected AdvancedFramesPage adviframePage;
	protected AdvancedShadowRootPage advShadowRoot;
	protected DropDownPage dropDownPage;
	protected AutocompleteTextBoxPage autocomplete;

	// ThreadLocal getters
	public static Playwright getPlaywright() {
		return threadLocalPlaywright.get();
	}

	public static Browser getBrowser() {
		return threadLocalBrowser.get();
	}

	public static BrowserContext getBrowserContext() {
		return threadLocalBrowserContext.get();
	}

	public static Page getPage() {
		return threadLocalPage.get();
	}

	// Setup before every test method
	@BeforeMethod(alwaysRun = true)
	@Parameters({ "os", "browser" })
	public void setup(@Optional("windows") String os, @Optional("chromium") String browserName) throws Exception 
	{
		log = LogManager.getLogger(getClass());

		prop = new Properties();
		try (FileReader file = new FileReader("src/test/resources/config.properties")) 
		 {
			prop.load(file);
		 } 

		// 1. Create Playwright
		Playwright playwright = Playwright.create();
		threadLocalPlaywright.set(playwright);

		// 2. Launch browser
		LaunchOptions launchOptions = new LaunchOptions().setHeadless(false);

		Browser browser;

		switch (browserName.toLowerCase()) {

		case "chrome":
		case "chromium":
			browser = playwright.chromium().launch(launchOptions);
			break;

		case "firefox":
			browser = playwright.firefox().launch(launchOptions);
			break;

		case "safari":
		case "webkit":
			browser = playwright.webkit().launch(launchOptions);
			break;

		default:
			throw new IllegalArgumentException("Unsupported browser: " + browserName);
		}

		threadLocalBrowser.set(browser);

		// 3. Fetch screen resolution dynamically
		int screenWidth = 1440;
		int screenHeight = 900;

		try {
			Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

			screenWidth = (int) screenSize.getWidth();
			screenHeight = (int) screenSize.getHeight();

		} catch (Exception e) {
			log.warn("Unable to fetch screen resolution. Using default viewport.", e);
		}

		// 4. Create BrowserContext with viewport options
		Browser.NewContextOptions contextOptions = new Browser.NewContextOptions().setViewportSize(screenWidth,
				screenHeight);

		BrowserContext context = browser.newContext(contextOptions);
		threadLocalBrowserContext.set(context);

		// 5. Create Page
		Page page = context.newPage();
		threadLocalPage.set(page);

		// 6. Navigate to application
		String appURL = prop.getProperty("appURL");

		if (appURL == null || appURL.isBlank()) {
			throw new IllegalStateException("appURL is missing in config.properties");
		}

		page.navigate(appURL);

		// 7. Initialize Homepage Page Object
		homepage = new HomepagePage(page);

		log.info("Browser setup completed: " + browserName);
		log.info("Viewport size: {} x {}", screenWidth, screenHeight);
	}

	// Random test data generation
	public String randomString() {
		return RandomStringUtils.secure().nextAlphabetic(5);
	}

	public String randomNumbers() {
		return RandomStringUtils.secure().nextNumeric(10);
	}

	public String randomPassword() {
		return RandomStringUtils.secure().nextAlphabetic(3) + "@" + RandomStringUtils.secure().nextNumeric(3);
	}

	public static String takeScreenshot(String testName) {
		Page page = getPage();

		if (page == null) {
			throw new IllegalStateException("Cannot capture screenshot: Page is null.");
		}

		try {
			// Keep screenshots alongside the Extent HTML report so relative links work.
			Path screenshotDirectory = Paths.get("Reports", "screenshots");
			Files.createDirectories(screenshotDirectory);

			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
			String safeTestName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
			String threadName = Thread.currentThread().getName().replaceAll("[^a-zA-Z0-9_-]", "_");
			String fileName = safeTestName + "_" + threadName + "_" + timestamp + ".png";

			Path screenshotPath = screenshotDirectory.resolve(fileName).toAbsolutePath().normalize();
			page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));

			// ExtentReport.html is in Reports/, so this relative path is portable.
			return "screenshots/" + fileName;

		} catch (Exception e) {
			throw new RuntimeException("Unable to save screenshot for: " + testName, e);
		}
	}

	// Close resources after the listener has had a chance to capture failure
	// screenshots.
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		try {
			if (getBrowserContext() != null) {
				getBrowserContext().close();
			}
		} finally {
			try {
				if (getBrowser() != null) {
					getBrowser().close();
				}
			} finally {
				try {
					if (getPlaywright() != null) {
						getPlaywright().close();
					}
				} finally {
					threadLocalPage.remove();
					threadLocalBrowserContext.remove();
					threadLocalBrowser.remove();
					threadLocalPlaywright.remove();
					homepage = null;
					addDeletePage = null;
					adviframePage = null;
					advShadowRoot = null;
					dropDownPage = null;
				}
			}
		}
		if (log != null) {
			log.info("Browser session closed.");
		}
	}

}
