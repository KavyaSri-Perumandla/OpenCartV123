package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Loginpage;
import pageObjects.MyaccountPage;

public class TC_002_LoginTest extends BaseClass
{

	@Test(groups={"sanity" , "Master"})
	public void Verigy_login()
	{
		try
		{
	
	//Home page
		logger.info("******starting TC002_LoginTest*********");
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		logger.info("***clicked on my account***");
		hp.clicklogin();
		logger.info("***clicked on login***");
		
     //Login page
		Loginpage lp = new Loginpage(driver);
		lp.setemail(p.getProperty("email"));
		logger.info("***entered email***");

		lp.setpassword(p.getProperty("password"));
		logger.info("***entered password***");

		lp.ClickLogin();
		logger.info("***clicked on login button***");

		//MyAccount
		MyaccountPage macc = new MyaccountPage(driver);
		boolean targetpage = macc.isMyAccountPageExists();
		Assert.assertTrue(targetpage); 
		//Assert.assertEquals(statuspage, true, "login failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("***FinishedTC002_LoginTest***");

	}
	
}
