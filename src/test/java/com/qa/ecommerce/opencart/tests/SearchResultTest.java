package com.qa.ecommerce.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.ecommerce.opencart.base.BaseTest;

public class SearchResultTest extends BaseTest {

	@BeforeClass
	public void searchResultSetUp() {
		accpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void productResultCountTest() {
		searchresultpage = accpage.doSearch("MacBook");
		int actCount = searchresultpage.getProductResultCount();
		Assert.assertEquals(actCount, 3);
	}

}
