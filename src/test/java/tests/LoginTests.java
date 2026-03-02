package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import test_components.BaseTest;
import wrapper.LoginPageResponce;

public class LoginTests extends BaseTest{
	//DDT or cause effect table
//username t,password t
//username t,password f		
//username f,password t
//username f,password f
		
//testcase writing numbers, alphanumric ,special charater or combinations instead  email ID
				
SoftAssert softAssert=new SoftAssert();	
	
@Test(priority = 0,description = "valid login test")	
public void loginValidTest()
{
	LoginPageResponce loginPageResponce = loginPage.login("demouser@gmail.com","test");
	String username = loginPageResponce.getMessage();
	softAssert.assertEquals(username,"demouser");
}
	

@Test(priority = 1,description = "invalid password and valid username")	
public void loginInvalidTest()
{
		
	LoginPageResponce loPageResponce = loginPage.loginIvalid("demouser@gmail.com","wrongpass");
	
	String message = loPageResponce.getMessage();
	
	softAssert.assertEquals(message,"Invalid username or password !!");
	
}


	
	
	
	
	
	
	
	
	
	
	
}
