package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UpdatedInnfoPage
{
	WebDriver driver;
	public UpdatedInnfoPage(WebDriver driver)
	{
        this.driver = driver;

		 PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Update Contact Info']")// 
	private WebElement updateinfolink;
	public  void updateinfolink()
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(updateinfolink));
		    updateinfolink.click();
	}
	@FindBy(xpath = "//input[@id=\"customer.address.street\"]")// 
	private WebElement updatedAddress;
	public  void updatedAddress(String updatedaddress)
	{
		updatedAddress.sendKeys(updatedaddress);
	}
	@FindBy(xpath = "//input[@id=\"customer.address.street\"]")// 
	private WebElement updatedAddress1;
	public  void updatedAddress1()
	{
		updatedAddress1.clear();
	}
	

	@FindBy(xpath = "//input[@id=\"customer.address.zipCode\"]")// 
	private WebElement Zipcode;
	public  void Zipcode(String zipcodedata)
	{
		Zipcode.sendKeys(zipcodedata);
	}
	@FindBy(xpath = "//input[@id=\"customer.address.zipCode\"]")// 
	private WebElement Zipcode1;
	public  void Zipcode1()
	{
		Zipcode1.clear();
	}
	
	
	
	
	
	
	@FindBy(xpath = "//input[@value=\"Update Profile\"]")// 
	private WebElement UpdateProfilebutton;
	public  void UpdateProfilebutton()
	{
		UpdateProfilebutton.click();
	}
	
	
	@FindBy(xpath = "//input[@name=\"customer.address.street\"]")// 
	private WebElement customername;
	public  String customername()
	{
		return customername.getAttribute("value");
	}  
	
	@FindBy(xpath = "//input[@name=\"customer.address.zipCode\"]")// 
	private WebElement Zipcodename;
	public  String Zipcodename()
	{
		return Zipcodename.getAttribute("value");
	}  
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
