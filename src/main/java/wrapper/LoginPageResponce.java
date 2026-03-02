package wrapper;

import pageobjects.HomePage;

public class LoginPageResponce {

	
private String message;

private HomePage homePage;

public LoginPageResponce(String message, HomePage homePage) {
	super();
	this.message = message;
	this.homePage = homePage;
}

public String getMessage() {
	return message;
}

public void setMessage(String message) {
	this.message = message;
}

public HomePage getHomePage() {
	return homePage;
}

public void setHomePage(HomePage homePage) {
	this.homePage = homePage;
}


	
	
	
	
	
	
	
}
