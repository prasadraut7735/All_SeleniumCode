package com.qa.ecommerce.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.ecommerce.opencart.base.BaseTest;

public class RegistrationTest extends BaseTest {

	@BeforeClass
	public void regSetUp() {
		regpage = loginpage.navigateToRegPage();
	}

	@Test
	public void userReg() {
		Assert.assertTrue(regpage.registerTheUser("Prasad", "Raut", "4567543", "Passport1", "Yes"));
	}
}
