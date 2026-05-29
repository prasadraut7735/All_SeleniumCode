package com.qa.ecommerce.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountsPage {

	private WebDriver driver;
	private final By header = By.tagName("h2");
	private By search = By.name("search");
	private By searchIcon = By.cssSelector("button.btn-default");

	public AccountsPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getAccPageTitle() {
		String title = driver.getTitle();
		System.out.println("Login Page Title is: " + title);
		return title;
	}

	public String getAccPageUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Login Page Title is: " + url);
		return url;
	}

	public List<String> getAccPageHeader() {
		List<String> textList = new ArrayList<String>();
		List<WebElement> eleList = driver.findElements(header);
		for (WebElement e : eleList) {
			String text = e.getText();
			textList.add(text);
		}
		System.out.println(textList);
		return textList;
	}

	public SearchResultsPage doSearch(String Searchkey) {
		driver.findElement(search).clear();
		driver.findElement(search).sendKeys(Searchkey);
		driver.findElement(searchIcon).click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return new SearchResultsPage(driver);
	}
}
