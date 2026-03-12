package pageObject;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.utility.RandomString;

public class BasePage {
	public WebDriver driver;
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public String randomString() {
		return RandomStringUtils.randomAlphabetic(8);
	}
	public String randomNumber() {
		return RandomStringUtils.randomNumeric(10);
	}
	public String randomAlphaNumeric() {
		String s =  RandomStringUtils.randomAlphabetic(8);
		String n = RandomStringUtils.randomNumeric(8);
		return s+n;
	}
}

