package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import pageObject.RegistrationPage;
import testBase.BaseTest;

public class TP02_LoginTest extends BaseTest{
	
	@Test(groups= {"sanity", "master"} )
	public void TC01_Verify_Login() {
		
		try {
		logger.info("-------Starting TC01_Verify_Login---------");
		HomePage hp = new HomePage(driver);
		LoginPage lp = new LoginPage(driver);
		
		//home page
		hp.clickMyAccount();
		hp.clickLogin();
		
		//login page
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLoginBtn();
		
		//my account page
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExist();
		
		//validation
		Assert.assertEquals(targetPage, true);
		}catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("-------Finished TC01_Verify_Login---------");
	}

}
