package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import test_components.BaseTest;

public class StandAloneTest{

	
	WebDriver driver;
	
@Test	
public void standAloneTest()
{
	WebDriverManager.chromedriver().setup();


	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-notifications");
	options.addArguments("--disable-infobars");
	options.addArguments("--disable-save-password-bubble");
	options.addArguments("--incognito");

	driver=new ChromeDriver(options);

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	driver.get("http://localhost:3000/");
	driver.manage().window().maximize();	
		
	//click on login 
	driver.findElement(By.cssSelector("a[href='/login']")).click();	
		
	//enter username and password

	driver.findElement(By.name("username")).sendKeys("demouser@gmail.com");

	driver.findElement(By.name("password")).sendKeys("test");

	driver.findElement(By.cssSelector("button.login-btn")).click();
		
	//get username and assert
	String username = driver.findElement(By.cssSelector("div.nav span strong")).getText();

	Assert.assertEquals(username,"demouser");


	System.out.println("pass");

	// click on create post btn
	driver.findElement(By.cssSelector("button.write-post-btn")).click();

	//write the post title
	String title="demopost";
	driver.findElement(By.name("title")).sendKeys(title);

	//drop down category post
	Select s=new Select(driver.findElement(By.cssSelector("select.filter-dropdown")));

	s.selectByIndex(1);
	//check option is selected 
	WebElement firstSelectedOption = s.getFirstSelectedOption();

	Assert.assertTrue(firstSelectedOption.isSelected());

	//click on save btn
	driver.findElement(By.xpath("//button[@class='save-category-btn']")).click();

	//wait for category success msg 
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2));

	WebElement categoryMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.top-center-popup")));

	System.out.println(categoryMsg.getText());

	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.top-center-popup")));

	//write content
	driver.findElement(By.name("content")).sendKeys("demo content");

	//click on save
	driver.findElement(By.cssSelector("button.save-blog-btn")).click();


	WebElement until = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Blog saved successfully! You can now upload an image.']")));

	System.out.println(until.getText());


	driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\ASHOK\\Pictures\\monomicro.jpeg");


	driver.findElement(By.cssSelector("button.upload-image-btn")).click();


	String postTitle = driver.findElement(By.cssSelector("h1.single-post-title")).getText();

	Assert.assertEquals(title,postTitle);

	boolean displayed = driver.findElement(By.className("single-post-image")).isDisplayed();

	System.out.println(displayed);

	boolean attribute = driver.findElement(By.className("single-post-image")).getAttribute("src").isEmpty();

	System.out.println(attribute);

	driver.findElement(By.className("logout-btn")).click();

	
	driver.close();	

		
		
		
		
}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
