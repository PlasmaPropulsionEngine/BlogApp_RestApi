package test_components;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.RegistrationPage;

public class BaseTest {

public WebDriver driver;	

public LoginPage loginPage;

public RegistrationPage registrationPage;

public HomePage homePage;

public HashMap<String,Object>pageObjects;
		
public WebDriver initilizeWebDriver() throws IOException
{
		
	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resourses\\globalData.properties");
	
	Properties pro=new Properties();
	pro.load(fis);
	
	//String browserName = pro.getProperty("browser");
	
	
	String browserName=System.getProperty("browserName")!=null ? System.getProperty("browserName") : pro.getProperty("browser");
	
	String mode=System.getProperty("mode")!=null ? System.getProperty("mode") : pro.getProperty("visible");
	
	if(browserName.equalsIgnoreCase("chrome"))
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();

		if(mode.equalsIgnoreCase("headless"))
		{
			options.addArguments("headless");
			options.addArguments("--window-size=1920,1080"); // ✅ this actually affects layout in headless
		}
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-infobars");
		options.addArguments("--disable-save-password-bubble");
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
						
	}
	else if(browserName.equalsIgnoreCase("edge"))
	{
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
		
	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.manage().window().maximize();
	
	return driver;
}
	
@BeforeMethod(alwaysRun = true)	
public HashMap<String, Object> launch() throws IOException
{
	driver=initilizeWebDriver();
	pageObjects=new HashMap<String, Object>();	
	loginPage=new LoginPage(driver);
	registrationPage=new RegistrationPage(driver);
	homePage=new HomePage(driver); 
	loginPage.goTo();
	
	pageObjects.put("login",loginPage);
	pageObjects.put("register",registrationPage);
	pageObjects.put("home",homePage);
	return pageObjects;	
}

@AfterMethod(alwaysRun = true)
public void stop()
{
	driver.close();
	
}
	
	
public String getScreenShot(String testcaseName ,WebDriver driver) throws IOException
{
	
	TakesScreenshot takescreenshot=(TakesScreenshot)driver;	
	File source=takescreenshot.getScreenshotAs(OutputType.FILE);
	File file=new File(System.getProperty("user.dir")+"//reports//"+ testcaseName+".png");
	FileUtils.copyFile(source,file);
	
	return System.getProperty("user.dir")+"//reports//"+ testcaseName+".png";
	
	
}
	
public List<HashMap<String, String>> getJsonDataToMap(String path) throws IOException
{
	
	String jsoncontent= FileUtils.readFileToString(new File(path),StandardCharsets.UTF_8);
	
	// To convert String to HashMap we need Jackson Databind
	
			ObjectMapper mapper=new ObjectMapper(); 
			
			List<HashMap<String,String>>data=mapper.readValue(jsoncontent,new TypeReference<List<HashMap<String,String>>>(){});
			
			return data;  //return list of hashmap
	
}
	
	
}
