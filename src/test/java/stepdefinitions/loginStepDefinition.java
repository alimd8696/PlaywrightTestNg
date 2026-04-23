package stepdefinitions;

import static org.testng.Assert.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import Page.LoginPage;
import io.cucumber.java.en.Given;

public class loginStepDefinition {
	private static Playwright playwright;
	private static Browser browser;
	private static BrowserContext browserContext;
	private static Page page;
	LoginPage loginPage;
	
	
	
	
	@Given("login with creds")
	public void login() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		browserContext = browser.newContext();
		page = browserContext.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		loginPage = new LoginPage(page);
		loginPage.loginPage("Admin", "admin123");
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			// TODO: handle exception
		}
		assertTrue(page.locator(".oxd-main-menu-item").first().isVisible());	
		}
	@Given("Invalid creds login {string} and {string}")
	public void invalid_creds_login_and(String name, String pass) {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		browserContext = browser.newContext();
		page = browserContext.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		loginPage = new LoginPage(page);
		loginPage.loginPage(name, pass);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			// TODO: handle exception
		} 
		assertTrue(page.locator("//*[text()='Invalid credentials']").isVisible());
	}

}
