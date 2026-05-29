package com.qa.ecommerce.opencart.pages;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductInfoPage {

	private WebDriver driver;
	private By productHeader = By.cssSelector("div#content h1");
	private By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
	private By productPriceData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");
	private By productImages = By.cssSelector(".thumbnails >li>a>img");
	private Map<String, String> productMap;

	public ProductInfoPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getProductHeader() {
		String header = driver.findElement(productHeader).getText();
		System.out.println("Product Header is: " + header);
		return header;
	}

	public int getProductImagesCount() {
		int imgCount = driver.findElements(productImages).size();
		System.out.println("Product Image Count is: " + imgCount);
		return imgCount;
	}

	public Map<String, String> getProductMetaData() {
		productMap = new LinkedHashMap<String, String>();
		List<WebElement> eleList = driver.findElements(productMetaData);
		for (WebElement e : eleList) {
			String meta[] = e.getText().split(":");
			String key = meta[0].trim();
			String value = meta[1].trim();
			productMap.put(key, value);
		}
		System.out.println(productMap);
		return productMap;
	}

	public Map<String, String> getProductPriceDate() {
		productMap = new LinkedHashMap<String, String>();
		List<WebElement> eleList = driver.findElements(productPriceData);
		String productPrice = eleList.get(0).getText().trim();
		String extaxPrice = eleList.get(1).getText().split(":")[1].trim();
		productMap.put("Product Price", productPrice);
		productMap.put("Product Ex Tax Price", extaxPrice);
		System.out.println(productMap);
		return productMap;
	}

}
