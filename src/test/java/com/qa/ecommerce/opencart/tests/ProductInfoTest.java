package com.qa.ecommerce.opencart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.ecommerce.opencart.base.BaseTest;
import com.qa.ecommerce.opencart.utils.ExcelUtil;

public class ProductInfoTest extends BaseTest {

	@BeforeClass
	public void productInfoSetUp() {
		accpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@DataProvider
	public Object testData() {
		return new Object[][] { { "MacBook", "MacBook Air" }, { "MacBook", "MacBook" }, { "MacBook", "MacBook Pro" } };
	}

	@Test(dataProvider = "testData")
	public void productHeaderTest(String key, String value) {
		searchresultpage = accpage.doSearch(key);
		productinfopage = searchresultpage.selectProduct(value);
		String actHeader = productinfopage.getProductHeader();
		Assert.assertEquals(actHeader, value);
	}

	@DataProvider
	public Object getDataFromExcel() {
		return ExcelUtil.getDataFromExcel("ProductDetails");
	}

	@Test(dataProvider = "getDataFromExcel")
	public void productImageCountTest(String key, String value, String imgcount) {
		searchresultpage = accpage.doSearch(key);
		productinfopage = searchresultpage.selectProduct(value);
		int actCount = productinfopage.getProductImagesCount();
		Assert.assertEquals(actCount, Integer.parseInt(imgcount));
	}

	@Test
	public void productMetaDataTest() {
		searchresultpage = accpage.doSearch("MacBook");
		productinfopage = searchresultpage.selectProduct("MacBook Air");
		Map<String, String> actMap = productinfopage.getProductMetaData();
		Assert.assertEquals(actMap.get("Brand"), "Apple");
		Assert.assertEquals(actMap.get("Product Code"), "Product 17");
		Assert.assertEquals(actMap.get("Reward Points"), "700");
		Assert.assertEquals(actMap.get("Availability"), "Out Of Stock");
	}

	@Test
	public void productPriceDataTest() {
		searchresultpage = accpage.doSearch("MacBook");
		productinfopage = searchresultpage.selectProduct("MacBook Air");
		Map<String, String> actMap = productinfopage.getProductPriceDate();
		Assert.assertEquals(actMap.get("Product Price"), "$1,202.00");
		Assert.assertEquals(actMap.get("Product Ex Tax Price"), "$1,000.00");
	}
}
