package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import utilities.BaseClass;

public class RegistrationonPage {
    private WebDriver driver;

    public RegistrationonPage(WebDriver driver)
    {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver cannot be null. Ensure launchBrowser() is called before creating page objects.");
        }
        this.driver = driver;                  // store driver
        PageFactory.initElements(driver, this); // initialize elements
    }

	@FindBy(id = "customer.firstName")// 
	private WebElement Firstname;//encapsulation
	public  void enterFirstName(String fname)
	{
	    Firstname.sendKeys(fname);
	}
	@FindBy(id = "customer.lastName")// 
	private WebElement Lastname;
	public void enterlastname(String lname) 
	{
		Lastname.sendKeys(lname);
	}
	@FindBy(id="customer.address.street")
	private WebElement adress;
	public void adress(String adrressname)
	{
		adress.sendKeys(adrressname);
	}
	@FindBy(id="customer.address.city")
	private WebElement city;
	public void city(String cityname)
	{
		city.sendKeys(cityname);
	}
	@FindBy(id="customer.address.state")
	private WebElement state;
	public void state(String statename)
	{
		state.sendKeys(statename);
	}
	@FindBy(id="customer.address.zipCode")// 
	private WebElement zipcode ;
	public void zipcode(String zipcodename)
	{
		zipcode.sendKeys(zipcodename);
	}
	@FindBy(id="customer.phoneNumber")
	private WebElement phonenumber;
	public void phonenumber(String phonenumb)
	{
		phonenumber.sendKeys(phonenumb);
	}
	@FindBy(id="customer.ssn")
	private WebElement ssn;
	public void ssn(String ssnname)
	{
		ssn.sendKeys(ssnname);
	}
	@FindBy(id ="customer.username")
	private WebElement username;
	public void username(String uname)
	{
		username.sendKeys(uname);
	}
	@FindBy(id="customer.password")
	private WebElement pwd;
	public void pwd(String pwdname)
	{
		pwd.sendKeys(pwdname);
	}
	@FindBy(id="repeatedPassword")
	private WebElement confirmpwd;
	public void confirmpwd(String cpwdname)
	{
		confirmpwd.sendKeys(cpwdname);
	}

	@FindBy(xpath="//input[@type=\"submit\" and @value = \"Register\"]")
	private WebElement submitbutton;
	public void submitbutton()
	{
		submitbutton.click();
		
	}
	@FindBy(xpath = "//p[text()='Your account was created successfully. You are now logged in.']")
	private WebElement successmessage;
	public void messageafterregister()
	{
		
		Assert.assertTrue(successmessage.getText().contains("Your account was created successfully. You are now logged in."));

		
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
	
	@FindBy(xpath="//a[text()='Register']")
	private WebElement registerlink;
	public void registerlink()
	{
		registerlink.click();
	}

@FindBy(xpath = "//input[@value=\"Log In\"]")
private WebElement loginLink;
public void loginlink()
{
	loginLink.click();
}

@FindBy(xpath = "//p[text()='Harshu123']")
private WebElement Welcomename;
public String Welcomename()
{
	return Welcomename.getText();
}
@FindBy(xpath = "//a[text()='home']")
private WebElement homebutton;
public void homebutton()
{
	 homebutton.click();
}

@FindBy(xpath = "//a[text()='Log Out']")
private WebElement Logoutbutton;
public void Logoutbutton()
{
	Logoutbutton.click();
}
	
	
}