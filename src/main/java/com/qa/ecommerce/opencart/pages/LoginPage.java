package com.qa.ecommerce.opencart.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;
	private final By email = By.cssSelector("#input-email");
	private final By pwd = By.cssSelector("#input-password");
	private final By loginBtn = By.cssSelector("input.btn-primary");
	private final By forgetPwdLink = By.linkText("Forgotten Password");
	private final By registerLink = By.linkText("Register");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getLoginPageTitle() {
		String title = driver.getTitle();
		System.out.println("Login Page Title is: " + title);
		return title;
	}

	public String getLoginPageUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Login Page Title is: " + url);
		return url;
	}

	public boolean isForgetPwdLinkExist() {
		return driver.findElement(forgetPwdLink).isDisplayed();
	}

	public AccountsPage doLogin(String username, String password) {
		driver.findElement(email).sendKeys(username);
		driver.findElement(pwd).sendKeys(password);
		driver.findElement(loginBtn).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("My Account"));
		return new AccountsPage(driver);
	}

	public RegistrationPage navigateToRegPage() {
		driver.findElement(registerLink).click();
		return new RegistrationPage(driver);
	}
}
