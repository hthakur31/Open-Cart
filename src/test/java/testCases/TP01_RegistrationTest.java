package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegistrationPage;
import testBase.BaseTest;

public class TP01_RegistrationTest extends BaseTest {

	@Test(groups = {"regression", "master"})
	public void TC01_Valid_Registration() {
		
		logger.info("---------Start TC01_Valid_Registration-------");
		
		try {
		HomePage hp = new HomePage(driver);
		RegistrationPage rp = new RegistrationPage(driver);
		
		hp.clickMyAccount();
		logger.info("Click my account ---");
		
		hp.clickRegister();
		logger.info("Click Registration ---");
		
		logger.info("Providing customer details ---");
		rp.setFirstName(hp.randomString());
		rp.setLastName(hp.randomString());
		rp.setEmail(hp.randomString() + "@gmail.com");
		rp.setTelePhone(hp.randomNumber());
		String password = hp.randomAlphaNumeric();
		rp.setPassword(password);
		rp.serPasswordConfirm(password);
		rp.clickNewsletter();
		rp.clickAgree();
		rp.clickContinueBtn();
		
		logger.info("Validating Expectes Message");
		String confirmMsg = hp.getNote();
		Assert.assertEquals(confirmMsg, "Your Account Has Been Created!");
		}
		catch(Exception e) {
			logger.error("Test failed---");
			Assert.fail();
		}
	}

}
