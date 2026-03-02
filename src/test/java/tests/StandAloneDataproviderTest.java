package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageobjects.CreatePostPage;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.ViewPostPage;
import test_components.BaseTest;
import wrapper.LoginPageResponce;

public class StandAloneDataproviderTest extends BaseTest {

@Test(dataProvider = "dataset")	
public void endToEndDataProviderTest(HashMap<String,String>map)
{
	
	//enter valid login credentials
			LoginPage loginPage = (LoginPage) pageObjects.get("login");
		LoginPageResponce loginPageResponce = loginPage.login(map.get("username"),map.get("password"));
		
		//verify username appears on homepage nav bar
		Assert.assertEquals(loginPageResponce.getMessage(),"demouser");
		
		//get homepage pageobject
		HomePage homePage = loginPageResponce.getHomePage();
		
		//click on create post button form homepage
		CreatePostPage createPostPage = homePage.clickOncreatePostBtn();
		
		//add title and content,category of post
		ViewPostPage viewPostPage = createPostPage.makePost(map.get("title"),map.get("content"),map.get("categoryName"));
		
		//after creating post get displyed title of post
		String titleOfPost = viewPostPage.getTitleOfPost();	
		
		System.out.println(titleOfPost);
		//assert entered title and captured title is same
		Assert.assertEquals(titleOfPost,map.get("title"));
		
		//create comment in commnetBox and get saved comment and compare
		String actual = viewPostPage.enterComments("good information");
		
		//assert actual and entered comment 
		Assert.assertEquals(actual,"good information");
		System.out.println(actual);
				
}
	
@DataProvider(name = "dataset")	
public Object[][] dataSet() throws IOException
{
	
	List<HashMap<String, String>> map = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\jsonTestData\\testData.json");
	
	return new Object[][] {{map.get(0)},{map.get(1)}};
}
	
	
	
	
	
	
	
	
	
	
	
	
}
