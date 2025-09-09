package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Loginpage;
import pageObjects.MyaccountPage;
import utilities.DataProviders;

public class TC_003_LoginDatadrivenTest extends BaseClass {
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven") //getting data provider from different class
	public void Verify_LoginDDT(String email, String pwd, String Expresult)
	{
		try
		{
			//home page
		logger.info("******starting TC003_LoginDatadrivenTest*********");
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		logger.info("***clicked on my account***");
		hp.clicklogin();
		logger.info("***clicked on login***");
		
     //Login page
		Loginpage lp = new Loginpage(driver);
		lp.setemail(email);
		logger.info("***entered email***");

		lp.setpassword(pwd);
		logger.info("***entered password***");

		lp.ClickLogin();
		logger.info("***clicked on login button***");

		//MyAccount
		MyaccountPage macc = new MyaccountPage(driver);
		boolean targetpage = macc.isMyAccountPageExists();
		
		/*
		Data is valid -- login success --- test pass--logout
		Data is valid -- login failed --- test fail
		
		Data is invalid -- login success --- test fail--logout
		Data is invalid -- login failed --- test pass
		*/


		if(Expresult.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				macc.ClickLogout();

				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);

			}
		}
		
		if(Expresult.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				macc.ClickLogout();
				Assert.assertTrue(false);

			}
			else
			{
				Assert.assertTrue(true);


			}
		}
	
	}
	catch(Exception e)
	{
		Assert.fail();
	}
		logger.info("******finished TC003_LoginDatadrivenTest*********");


}
}