package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstName;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastName;
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement eMail;
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telephone;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement password;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement passwordConfirm;
	@FindBy(xpath = "//input[@value='0']")
	WebElement newsletter;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement agree;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueBtn;

	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}

	public void setLastName(String lname) {
		lastName.sendKeys(lname);
	}

	public void setEmail(String e) {
		eMail.sendKeys(e);
	}

	public void setTelePhone(String tele) {
		telephone.sendKeys(tele);
	}

	public void setPassword(String pass) {
		password.sendKeys(pass);
	}

	public void serPasswordConfirm(String confirm_pass) {
		passwordConfirm.sendKeys(confirm_pass);
	}

	public void clickNewsletter() {
		newsletter.click();
	}

	public void clickAgree() {
		agree.click();
	}

	public void clickContinueBtn() {
		continueBtn.click();
	}
}
