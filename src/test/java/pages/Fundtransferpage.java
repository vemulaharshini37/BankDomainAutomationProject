package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import testClasses.RegisterTest;
import utilities.BaseClass;
import utilities.ReadExcelData;

public class Fundtransferpage
{  
    private WebDriver driver;

	public Fundtransferpage(WebDriver driver)
	{
        this.driver = driver;                  // store driver
		 PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Transfer Funds']")// 
	private WebElement Transfer_Fund;//encapsulation
	public  void Transfer_Fund()
	{
		Transfer_Fund.click();
	}
	
	@FindBy(xpath = "//input[@id=\"amount\"]")// 
	private WebElement amountfield;//encapsulation
	public void amountfield(int num)
	{
		  amountfield.sendKeys(String.valueOf(num));
	}
	@FindBy(xpath = "//input[@value=\"Transfer\"]")// 
	private WebElement Transferbutton;//encapsulation
	public void Transferbutton()
	{
		Transferbutton.click();
	}
	@FindBy(xpath = "//h1[text()=\"Transfer Complete!\"]")// 
	private WebElement TransferComplete;//encapsulation
	public void TransferComplete()
	{
		String msg = TransferComplete.getText();
		Assert.assertEquals(msg, "Transfer Complete!");
	}
	@FindBy(xpath = "//input[@value=\"Log In\"]")
	private WebElement loginLink;
	public void loginlink()
	{
		loginLink.click();
	}
	@FindBy(name="username")
	private WebElement usernamefieldforlogin;
	public void usernamefieldforlogin(String uname1)
	{
		usernamefieldforlogin.sendKeys(uname1);
		}
	@FindBy(xpath="//input[@name=\"password\"]")
	private WebElement pwdforlogin;
	public void pwdforlogin(String pwdforlogin1)
	{
		pwdforlogin.sendKeys(pwdforlogin1);
		}
	
	public void login() throws Exception
	  {
	
		int rowNum = 1;
	
     String usernameforloginp = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 8);
		usernamefieldforlogin(usernameforloginp);
		String passwordforloginp = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 9);
		pwdforlogin(passwordforloginp);
		loginlink();
		
	 }
	
}
