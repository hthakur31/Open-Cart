package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a[@title='My Account']")
	WebElement myAccount;
	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement register;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement login;
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement note;
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement noteContinueBtn;

	public void clickMyAccount() {
		myAccount.click();
	}

	public void clickRegister() {
		register.click();
	}

	public String getNote() {
		return note.getText();
	}

	public void clickNoteContinueBtn() {
		noteContinueBtn.click();
	}

	public void clickLogin() {
		login.click();
	}
}
