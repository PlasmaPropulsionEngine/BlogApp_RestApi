package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import test_components.BaseTest;
import wrapper.LoginPageResponce;

public class CategoryPostTest extends BaseTest{

		
@Test(description = "category wise post present on page")	
public void categorySeletionTest()
{
	//get home page object form basetest
	 HomePage homePage = (HomePage) pageObjects.get("home");
	
	 //go to main homepage without login pre-login
	 homePage.goToMainHomePage();
	 
	 //select category dropdown by index and returning category dropdown options 
	 List<String> categoryOptions = homePage.checkAllPostPresentByCategoryDropDown();
	
	 //returning category from posts 
	List<String> categoryPosts = homePage.getCategoryNamesFromPosts();
	
	
	if(!categoryPosts.contains("No posts found."))
	{	
		for(String post: categoryPosts)
		{
			//post category name should be same as category dropdown
			Assert.assertTrue(categoryOptions.contains(post));
		}
			
	}
		
	if(categoryPosts.contains("No posts found."))
	{
		System.out.println(categoryPosts);
			
	}
	
	
	
	
	
	
	
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
}
