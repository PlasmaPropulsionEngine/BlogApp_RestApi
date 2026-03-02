package tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageobjects.RegistrationPage;
import test_components.BaseTest;

public class RegistrationTests extends BaseTest {

//soft assert
SoftAssert softAssert=new SoftAssert();	
	
@Test(priority = 0,description = "valid registration test")	
public void registrationValidTest()
{
	
	RegistrationPage registrationPage = (RegistrationPage) pageObjects.get("register");
	registrationPage.clickOnRegisterBtnNavbar();
	
	String msg = registrationPage.registerUser("doremon","dpremon@gmail.com","test");
	
	softAssert.assertEquals(msg,"Registration successful! Please log in.");	
}
	
@Test(priority = 1,description = "Invalid registration test")	
public void registrationInValidTest()
{
	
	RegistrationPage registrationPage = (RegistrationPage) pageObjects.get("register");
	registrationPage.clickOnRegisterBtnNavbar();
	
	String msg = registrationPage.registerUserInvalid("cartoon","cartoon@gmail.com","test");
	
	softAssert.assertEquals(msg,"User already registered. Please log in.");	
	
	softAssert.assertAll();
}	
	

@AfterTest	
public void softAssertAll()
{
	softAssert.assertAll();

}
	
	
	
	
	
	
	
	
	
}
