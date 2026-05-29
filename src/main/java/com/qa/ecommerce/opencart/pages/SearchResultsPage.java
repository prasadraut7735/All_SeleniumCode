package com.qa.ecommerce.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {

	private WebDriver driver;
	private By resultProduct = By.xpath("//div[@class='product-thumb']//h4//a");

	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
	}

	public int getProductResultCount() {
		int productCount = driver.findElements(resultProduct).size();
		return productCount;
	}

	public ProductInfoPage selectProduct(String productKey) {
		driver.findElement(By.linkText(productKey)).click();
		return new ProductInfoPage(driver);
	}
}
