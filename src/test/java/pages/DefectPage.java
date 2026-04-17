package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DefectPage 
{
	
	public DefectPage(WebDriver driver)
	{
		 PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Accounts Overview']")// 
	private WebElement AccountBalancelink;//encapsulation
	public  void AccountBalancelink()
	{
		AccountBalancelink.click();
		
	}
	@FindBy(xpath = "//table[@id='accountTable']//a")// 
	private WebElement IDlink;//encapsulation
	public  void IDlink()
	{
		IDlink.click();
		
	}
	@FindBy(xpath = "//a[text()='Log Out']")// 
	private WebElement logoutlink;//encapsulation
	public  void logoutlink()
	{
		logoutlink.click();
		
	}
	
	
	
	
	
	
	
	
	
	
}
