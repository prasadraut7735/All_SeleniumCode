package com.qa.ecommerce.opencart.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.ecommerce.opencart.base.BaseTest;
import com.qa.ecommerce.opencart.constants.AppConstants;

public class AccountTest extends BaseTest {

	@BeforeClass
	public void accPageSetup() {
		accpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void accPageTitleTest() {
		String actTitle = accpage.getAccPageTitle();
		Assert.assertEquals(actTitle, "My Account");
	}

	@Test
	public void accPageUrlTest() {
		String actUrl = accpage.getAccPageUrl();
		Assert.assertTrue(actUrl.contains("route=account/account"));
	}

	@Test
	public void accPageHeaderTest() {
		List<String> actHeader = accpage.getAccPageHeader();
		Assert.assertEquals(actHeader, AppConstants.EXPECTED_HEADER);
	}
}
