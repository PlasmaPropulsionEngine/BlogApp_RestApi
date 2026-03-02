package pageobjects;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import reusableUtility.ResusableUtility;

public class HomePage extends ResusableUtility
{

WebDriver driver;	
	
public HomePage(WebDriver driver)
{
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
	

@FindBy(css="button.write-post-btn")
private WebElement createPostBtn;

@FindBy(css = "input#search")	
private WebElement searchPostinput;	
	
@FindBy(css="button.search-btn")
private WebElement searchBtn;
	
@FindBy(id="category")
private WebElement categoryDrop;

@FindBy(css="select#category option")
private List<WebElement>options;

@FindBy(xpath ="//div[@class='post-card']/p[2]")
private List<WebElement>displyedPostsBycategory;

@FindBy(xpath ="//p[@class='no-results-message']")
private List<WebElement> NoPostFound; 

// search post	
public void searchPost(String keyword)
{
	searchPostinput.sendKeys(keyword);
	searchBtn.click();
	
}


// filter by category
public void filterBycategory(String category)
{
	Select s=new Select(categoryDrop);
	s.selectByValue(category);
	WebElement firstSelectedOption = s.getFirstSelectedOption();
	Assert.assertTrue(firstSelectedOption.isDisplayed());
}


public List<String> checkAllPostPresentByCategoryDropDown()
{
	List<String>categoryOptions=new ArrayList<String>();
	Select s=new Select(categoryDrop);
	for(int i=1;i<options.size();i++)
	{
		s.selectByIndex(i);
		WebElement firstSelectedOption = s.getFirstSelectedOption();
		String text = firstSelectedOption.getText();
		Assert.assertTrue(firstSelectedOption.isSelected());
		
		categoryOptions.add(text);
	
	}	
	return categoryOptions;
}

public List<String> getCategoryNamesFromPosts()
{
	
	List<WebElement> posts = waitForPostPresentBycategoryDropDown(displyedPostsBycategory);
	
	List<String> categoryNames = posts.stream().map(c->c.getText().split(":")[1].trim()).collect(Collectors.toList());
	
	if(!categoryNames.isEmpty())
	{
		return categoryNames;	
	}
	return NoPostFound.stream().map(s->s.getText()).collect(Collectors.toList());
	
	
}




public CreatePostPage clickOncreatePostBtn()
{
	createPostBtn.click();

	CreatePostPage createPostPage=new CreatePostPage(driver);
	
	return createPostPage;
	
	
}








	
	
}
