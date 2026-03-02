package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import reusableUtility.ResusableUtility;

public class CreatePostPage extends ResusableUtility{

	WebDriver driver;
	
	public CreatePostPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(name = "title")
	private WebElement title;
	
	@FindBy(xpath ="//select[@name='categoryTitle']")
	private WebElement categoryDropDown;
	
	@FindBy(xpath = "//button[@class='save-category-btn']")
	private WebElement categorysavebtn; 
	
	@FindBy(name="content")
	private WebElement content;
	
	@FindBy(css="div.top-center-popup")
	private WebElement categorySuccessMsg;
	
	@FindBy(xpath = "//p[normalize-space()='Blog saved successfully! You can now upload an image.']")
	private WebElement postCreatedSuccessMsg;
	
	@FindBy(css="button.save-blog-btn")
	private WebElement postsaveBtn;
	
	@FindBy(xpath="//input[@type='file']")
	private WebElement fileUpload;
	
	@FindBy(css="button.upload-image-btn")
	private WebElement clickOnUploadbtn;
//select category
	
public void selectCategory(String category)
{
	Select s=new Select(categoryDropDown);
	s.selectByVisibleText(category);	
	//check option is selected 
	WebElement firstSelectedOption = s.getFirstSelectedOption();
	Assert.assertTrue(firstSelectedOption.isSelected());
	
}
	
	
public ViewPostPage makePost(String Title,String Content,String categoryName)
{
	
	title.sendKeys(Title);
	selectCategory(categoryName);
	categorysavebtn.click();
	
	waitForCategorySuccessMessageAppearesAndDisAppears(categorySuccessMsg);
	
	content.sendKeys(Content);
	postsaveBtn.click();
	
	waitForCategorySuccessMessageAppearesAndDisAppears(postCreatedSuccessMsg);
	
	String path=System.getProperty("user.dir")+"\\uploadimage\\monomicro.jpeg";
	fileUpload.sendKeys(path);
	
	clickOnUploadbtn.click();
	
	ViewPostPage viewPostPage=new ViewPostPage(driver);	
	return viewPostPage;
	
}
	
	
	
	
	
	
	
	
	
}
