package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC_001_AccountRegistrationTest extends BaseClass {
		@Test(groups={"Regression", "Master"})
	public void Verify_account_registration ()
	{
		try
		{
		logger.info("******starting TC_001_AccountRegistrationTest*********");
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		logger.info("***clicked on my account***");
		hp.ClickRegister();
		logger.info("***clicked on Register***");

		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("***providing customer details***");

		regpage.SetFirstName(randomeString().toUpperCase());
		regpage.SetlastName(randomeString().toUpperCase());
		regpage.Setemail(randomeString()+"@gmail.com");
		regpage.Setphone(randomenumber());
		
		String password = randomealphanumeric();
		
		regpage.Setpassword(password);
		regpage.Setconfirmpwd(password);
		regpage.Setpolicy();
		regpage.checkboxs();
		regpage.clickcontinue();

		logger.info("***validating expected message***");

		String confirmationmessage = regpage.getconfirmmsg();
		if(confirmationmessage.equals( "Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed");
			logger.debug("Debug logs");
			Assert.assertTrue(false);

		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****finished TC_001_AccountRegistrationTest ****");
	}
}
