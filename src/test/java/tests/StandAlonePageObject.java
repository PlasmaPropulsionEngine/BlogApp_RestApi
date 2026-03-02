package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.CreatePostPage;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.ViewPostPage;
import test_components.BaseTest;
import wrapper.LoginPageResponce;

public class StandAlonePageObject extends BaseTest{

@Test	
public void endToEndTest()
{
	//enter valid login credentials
		LoginPage loginPage = (LoginPage) pageObjects.get("login");
	LoginPageResponce loginPageResponce = loginPage.login("demouser@gmail.com","test");
	
	//verify username appears on homepage nav bar
	Assert.assertEquals(loginPageResponce.getMessage(),"demouser");
	
	//get homepage pageobject
	HomePage homePage = loginPageResponce.getHomePage();
	
	//click on create post button form homepage
	CreatePostPage createPostPage = homePage.clickOncreatePostBtn();
	
	//add title and content,category of post
	ViewPostPage viewPostPage = createPostPage.makePost("testing","new blog added","Education");
	
	//after creating post get displyed title of post
	String titleOfPost = viewPostPage.getTitleOfPost();	
	
	System.out.println(titleOfPost);
	//assert entered title and captured title is same
	Assert.assertEquals(titleOfPost,"testing");
	
	//create comment in commnetBox and get saved comment and compare
	String actual = viewPostPage.enterComments("good information");
	
	//assert actual and entered comment 
	Assert.assertEquals(actual,"good information");
	System.out.println(actual);
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
