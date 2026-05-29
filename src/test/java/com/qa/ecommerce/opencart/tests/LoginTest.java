package com.qa.ecommerce.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.ecommerce.opencart.base.BaseTest;

public class LoginTest extends BaseTest {

	@Test
	public void loginPageTitleTest() {
		String actTitle = loginpage.getLoginPageTitle();
		Assert.assertEquals(actTitle, "Account Login");
	}

	@Test
	public void loginPageUrlTest() {
		String actUrl = loginpage.getLoginPageUrl();
		Assert.assertTrue(actUrl.contains("route=account/login"));
	}

	@Test
	public void forgetPwdLinkExistTest() {
		Assert.assertTrue(loginpage.isForgetPwdLinkExist());
	}

	@Test(priority = Short.MAX_VALUE)
	public void loginTest() {
		accpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertEquals(accpage.getAccPageTitle(), "My Account");
	}

}
