package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableUtility.ResusableUtility;

public class RegistrationPage extends ResusableUtility {

	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}


	
@FindBy(css="input[name='name']")	
private WebElement userName;	


@FindBy(css="input[name='email']")	
private WebElement email;	



@FindBy(css="input[name='password']")	
private WebElement password;	

@FindBy(css="button.register-btn")
private WebElement registerBtn;

@FindBy(xpath = "//p[@class='success-message']")
private WebElement Msg;

@FindBy(css="div.popup-content p")
private WebElement popupMsg;

public String registerUser(String Username,String Email,String Password)
{	
	userName.sendKeys(Username);	
	email.sendKeys(Email);
	password.sendKeys(Password);
	registerBtn.click();
	
	String msg = waitForRegistrationMsg(Msg);
	return msg;
}

public String registerUserInvalid(String Username,String Email,String Password)
{	
	userName.sendKeys(Username);	
	email.sendKeys(Email);
	password.sendKeys(Password);
	registerBtn.click();
	
	String msg = waitForRegistrationMsg(popupMsg);
	return msg;
}

	
}
