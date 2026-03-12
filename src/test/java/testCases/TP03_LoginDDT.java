package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseTest;
import utility.DataProviders;

public class TP03_LoginDDT extends BaseTest {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void TC01_LoginDDT(String email, String pass, String exp) {
		logger.info("-------Starting TC01_Verify_Login---------");
		HomePage hp = new HomePage(driver);
		LoginPage lp = new LoginPage(driver);

		try {
			// home page
			hp.clickMyAccount();
			hp.clickLogin();

			// login page
			lp.setEmail(email);
			lp.setPassword(pass);
			lp.clickLoginBtn();

			// my account page
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExist();

			/* Data is Valid  - login Success - test pass - logout
            login failed - test fail
Data is invalid - login success - test fail - logout
           login failed - test pass*/
			
			if (exp.equalsIgnoreCase("Valid")) {
				if (targetPage == true) {
				
					macc.clickLogout();
					Assert.assertTrue(true);
					
				} else {
					Assert.assertTrue(false);
				}
			}

			if (exp.equalsIgnoreCase("Invalid")) {
				if (targetPage == true) {
					macc.clickLogout();
					Assert.assertTrue(false);
				} else {
					Assert.assertTrue(true);
				}
			}
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("----------Finish TC01_LoginDDT----------");
	}
}
