package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastname;
	 
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txtphone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpwd;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtcnfpwd;
	
	@FindBy(xpath="//label[normalize-space()='Yes']")
	WebElement chkdpolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btncontinue;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdagree;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgconfirmation;
	
	public void SetFirstName(String fname)
	{
		txtFirstname.sendKeys(fname);
	}
	public void SetlastName(String lname)
	{
		txtLastname.sendKeys(lname);
	}
	public void Setemail(String email)
	{
		txtemail.sendKeys(email);
	}
	
	public void Setphone(String phone)
	{
		txtphone.sendKeys(phone);
	}
	public void Setpassword(String pwd)
	{
		txtpwd.sendKeys(pwd);
	}
	public void Setconfirmpwd(String pwd)
	{
		txtcnfpwd.sendKeys(pwd);
	}
	public void Setpolicy()
	{
		chkdpolicy.click();
	}
	
	public void clickcontinue()
	{
		btncontinue.click();
	}
	
	public void checkboxs()
	{
		chkdagree.click();
	}
	public String getconfirmmsg()
	{
		try
		{
			return(msgconfirmation.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
		}
	}
	

