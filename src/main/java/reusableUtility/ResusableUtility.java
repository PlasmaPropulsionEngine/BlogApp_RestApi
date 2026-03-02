package reusableUtility;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageobjects.RegistrationPage;



public class ResusableUtility {

	
	WebDriver driver;
	
	public ResusableUtility(WebDriver driver) 
	{
		this.driver=driver;
		
		PageFactory.initElements(driver,this);	
		
	}

	
@FindBy(xpath = "//a[@href='/register']")	
private WebElement registerBtn;	
	
	
	
	
	
// wait for registration messages	
public String waitForRegistrationMsg(WebElement w)
{
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));
	
	WebElement until = wait.until(ExpectedConditions.visibilityOf(w));
	
	return until.getText();
	
}

	
public void waitForCategorySuccessMessageAppearesAndDisAppears(WebElement w)
{
	
	//wait for category success msg 
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));

		WebElement categoryMsg = wait.until(ExpectedConditions.visibilityOf(w));

		System.out.println(categoryMsg.getText());

		wait.until(ExpectedConditions.invisibilityOf(w));
			
}
	
public String waitForUsername(WebElement w)	
{
	//wait for username 
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));

	WebElement userName = wait.until(ExpectedConditions.visibilityOf(w));	
	return userName.getText();
		
}
	
//scroll to 
public void scrollToSection(WebElement target,boolean position )
{
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	
	 js.executeScript("arguments[0].scrollIntoView("+position+");", target);	
	
}

//click on register btn
public RegistrationPage clickOnRegisterBtnNavbar()
{
	registerBtn.click();
	RegistrationPage registrationPage=new RegistrationPage(driver);
	return registrationPage;
}
	
// go to main list of post page	
public void goToMainHomePage()
{
	
	driver.get("http://localhost:3000/posts");
	
}
	

//wait for when select dropdown category then post take sometime 

public List<WebElement> waitForPostPresentBycategoryDropDown(List<WebElement>categoryNames_postside)
{
	if(!categoryNames_postside.isEmpty())
	{	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));

	List<WebElement> categoryNames = wait.until(ExpectedConditions.visibilityOfAllElements(categoryNames_postside));	
	
	return categoryNames;
	}
	return categoryNames_postside;
}

	
	
}
