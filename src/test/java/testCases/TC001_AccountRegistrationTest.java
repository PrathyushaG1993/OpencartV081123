package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test
	public void verify_Account_Registration() {
		HomePage hp = new HomePage(driver);

		hp.clickMyAccountLink();
		hp.clickRegisterLink();

		AccountRegistrationPage arp = new AccountRegistrationPage(driver);
		arp.setFirstName(randomAlphabetic());
		arp.setLastName(randomAlphabetic());
		arp.setEmail(randomAlphabetic() + "@gmail.com");
		arp.setTelephone(randomNumber());

		String password = alphaNumeric();
		arp.setPassword(password);
		arp.setConfirmPassword(password);
		arp.setPrivacyPolicy();
		arp.clickContinueBtn();

		String cnfmessage = arp.getconfirmMessage();
		Assert.assertEquals(cnfmessage, "Your Account Has Been Created!");
	}

}
