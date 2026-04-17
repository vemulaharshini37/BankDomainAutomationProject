package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class RequestLoanPage
{

	public RequestLoanPage(WebDriver driver)
	{
		 PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Request Loan']")// 
	private WebElement Requestloanlink;//encapsulation
	public  void Requestloanlink()
	{
		Requestloanlink.click();
	}
	
	@FindBy(xpath = "//input[@id=\"amount\"]")
	private WebElement LoanAmountField;
	public  void LoanAmountField(String b)
	{
		 LoanAmountField.sendKeys(b);
		 
	}
	@FindBy(xpath = "//input[@id=\"downPayment\"]")
	private WebElement downpaymentfield1;
	public  void downpaymentfield1(String a)
	{
		downpaymentfield1.sendKeys(a);	 
	}
	
	@FindBy(xpath = "//input[@value=\"Apply Now\"]")
	private WebElement applynowbutton;
	public  void applynowbutton()
	{
		applynowbutton.click(); 
	}
	
	
	@FindBy(xpath = "//td[text()='Approved']")
	private WebElement loansuccessmsg;
	public  String loansuccessmsg()
	{
		return loansuccessmsg.getText();	 
	}
	
}
