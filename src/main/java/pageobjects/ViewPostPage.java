package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableUtility.ResusableUtility;

public class ViewPostPage extends ResusableUtility {


WebDriver driver;
	
public ViewPostPage(WebDriver driver )
{
	super(driver);
	this.driver=driver; 
	
	PageFactory.initElements(driver,this);	
}
	

@FindBy(css = "h1.single-post-title")	
private WebElement title;


@FindBy(css = "div.comments-section")	
private WebElement commentsSection;

@FindBy(xpath ="//div[@class='add-comment']/textarea")
private WebElement commentsBox;

@FindBy(css="button.add-comment-btn")
private WebElement commentSubmiBtn;

@FindBy(xpath = "//div[@class='comment']")
private List<WebElement> listCommentes;

//get title of post
public String getTitleOfPost()
{
	
	String text = title.getText();
	return text;
}


public String verifyComment()
{
	int size = listCommentes.size();
	int index=size;
	System.out.println(index);

	String recentComment = driver.findElement(By.xpath("//div[@class='comment']["+index+"]/p[1]")).getText();
	return recentComment;
}


public String enterComments(String comment)
{	
	//first scroll to that comment section
	//if webelement is present lower use false and for up- true 
	scrollToSection(commentsSection, false);
	
	commentsBox.sendKeys(comment);
	commentSubmiBtn.click();
	
	String verifyComment = verifyComment();
	System.out.println(verifyComment);
	return verifyComment;
}



	
	
}
