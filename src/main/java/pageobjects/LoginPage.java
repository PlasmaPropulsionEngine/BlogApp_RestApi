package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableUtility.ResusableUtility;
import wrapper.LoginPageResponce;

public class LoginPage extends ResusableUtility {

	
WebDriver driver;	
	
public LoginPage(WebDriver driver)
{
	super(driver);
	this.driver=driver;
	
	PageFactory.initElements(driver,this);
	
	
}
	
@FindBy(name = "username")
private WebElement email;

@FindBy(name = "password")
private WebElement password;

@FindBy(css="button.login-btn")	
private WebElement loginBtn;	

@FindBy(css="div.nav span strong")
private WebElement userName;

@FindBy(css="p.error-message")
private WebElement errorMsg;

public LoginPageResponce login(String Email,String Password)	
{	
	
	email.sendKeys(Email);
	password.sendKeys(Password);
	loginBtn.click();
	
	String username =waitForUsername(userName);
	
	LoginPageResponce loginPageResponce=new LoginPageResponce(username,new HomePage(driver));
	return loginPageResponce;
}


public LoginPageResponce loginIvalid(String Email,String Password)
{
	email.sendKeys(Email);
	password.sendKeys(Password);
	loginBtn.click();
	
	String errormsg = errorMsg.getText();
	
	LoginPageResponce loginPageResponce=new LoginPageResponce(errormsg,new HomePage(driver));
	return loginPageResponce;
	
}



public void goTo()
{
	
	driver.get("http://localhost:3000/login");
}



}