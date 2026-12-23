package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Elementutils1;

public class Loginpage1 {
	
	private final WebDriver driver;
	private Elementutils1 elementUtils1;

	public Loginpage1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementUtils1 = new Elementutils1(driver);
	}
		
	// store in byxpath
	
	//1.login locators
	
	//orgfield
	@FindBy(xpath = "//input[@autocomplete='organization']")
	public WebElement orgcodeField;
	
	//username
	@FindBy(xpath = "//input[@autocomplete='username']")
	public WebElement emailField;

	//password
	@FindBy(xpath = "//input[@autocomplete='current-password']")
	public WebElement passwordField;
	
	//submit
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement loginButton;
	
	//login toast invalid message
	@FindBy(xpath = "//div[contains(@class,'Toastify__toast--error')]")
	public WebElement toastinvaliderrorMessage;
	
	//orgCodeError
	@FindBy(xpath = "//div[@id='orgCode-error']")
	public WebElement orgCodeErrorMessage;
	
	//emailError //change this locator
	@FindBy(xpath = "////div[@id='email-error']")
	public WebElement emailError;
	
	//passwordError
	@FindBy(id = "password-error")
	public WebElement passwordError;
	
	//operationalhub screen
	@FindBy(xpath = "//h1[text()='Select operational hub']")
	public WebElement hubPageHeading;
	
	//forgot password link
	@FindBy(linkText = "Forgot password?")
	public WebElement forgotPasswordLink;
	
	//reset password header
	   @FindBy(xpath = "//h1[text()='Reset your password']")
	   public WebElement resetPasswordHeader;
	   
		//reset orgcode
		@FindBy(id = "orgCode")
		public WebElement resetOrgCode;
		
		//reset email
		@FindBy(id = "email")
		public WebElement resetEmail;
			
		//send recovery link
		@FindBy(xpath = "//button[text()='Send recovery link']")
		public WebElement sendRecoveryLinkButton;
		
		//routeIqdropdown
		@FindBy(xpath = "//p[text()='RouteIq']")
		public WebElement routeIqdropdown;
				
		//logout
		@FindBy(xpath = "//button[text()='Logout']")
	    public WebElement logoutButton;
	
	//2.Select operational hub locators
	
	//bhiwandihub
	@FindBy(xpath = "(//input[@name='operationalHub'])[1]")
	public WebElement bhiwandiHub;
	
	//launchDashboard
	@FindBy(xpath = "//span[text()='Launch Operations Dashboard']")
	public WebElement launchDashboard;
	
	//continue to roles button
		@FindBy(xpath = "//button[text()='Continue to roles']")
		public WebElement continueToRolesButton;
		
		//confirm roles and finish setup button
		@FindBy(xpath = "//button[text()='Confirm Roles & Finish Setup']")
		public WebElement confirmRolesButton;
		
		//enter operations dashboard button
		@FindBy(xpath = "//button[text()='Enter Operations Dashboard']")
		public WebElement enterDashboardButton;
	
	//Operations dashboard
	
	@FindBy(xpath = "//h1[text()='Operations dashboard']")
	public WebElement dashboardHeading;
	
	
	
//-------------	
	
//login
	
public void enterOrgCode(String orgCode) {
	elementUtils1.sendKeys1(orgcodeField, orgCode);
}

public void enterEmail(String email) {
	elementUtils1.sendKeys1(emailField, email);
}

public void enterPassword(String password) {
	elementUtils1.sendKeys1(passwordField, password);
}

public void clickLogin() {
	elementUtils1.clickaftervisible(loginButton);
}

public String getToastMessage() {
	elementUtils1.explicitWaitVisible(toastinvaliderrorMessage);
	return Elementutils1.getText(toastinvaliderrorMessage);
}

public String getOrgCodeError() {
	elementUtils1.explicitWaitVisible(orgCodeErrorMessage);
	return Elementutils1.getText(orgCodeErrorMessage);
}

public String getEmailError() {
	elementUtils1.explicitWaitVisible(emailError);
	return Elementutils1.getText(emailError);
}

public String getPasswordError() {
	elementUtils1.explicitWaitVisible(passwordError);
	return Elementutils1.getText(passwordError);
}

public boolean isHubPageDisplayed() {
	elementUtils1.explicitWaitVisible(hubPageHeading);
	return Elementutils1.isDisplayed(hubPageHeading);
}

public String getHubHeadingText() {
	elementUtils1.explicitWaitVisible(hubPageHeading);
	return Elementutils1.getText(hubPageHeading);
}

public String getMessageText(String expectedResult) {

	if (expectedResult.contains("Organization")) {
		return getOrgCodeError();

	} else if (expectedResult.contains("email")) {
		return getEmailError().replace("\"", "");      // remove quotes

	} else if (expectedResult.contains("password")) {
		return getPasswordError().replace("\"", "");   // remove quotes

	} else if (expectedResult.contains("Unable")) {
		return getToastMessage();

	} else if (expectedResult.contains("Select operational hub")) {
		return getHubHeadingText();                     // login successful

	} else {
		return "Unknown expected result : " + expectedResult;
	}
}


public void clickForgotPassword() {
	elementUtils1.clickaftervisible(forgotPasswordLink);
}

public boolean isResetPasswordPageDisplayed() {
	elementUtils1.explicitWaitVisible(resetPasswordHeader);
	return Elementutils1.isDisplayed(resetPasswordHeader);
}

public void enterResetOrgCode(String orgCode) {
	elementUtils1.sendKeys1(resetOrgCode, orgCode);
}

public void enterResetEmail(String email) {
	elementUtils1.sendKeys1(resetEmail, email);
}

public void clickSendRecoveryLink() {
	elementUtils1.clickaftervisible(sendRecoveryLinkButton);
}

public String getResetMessageText(String expectedResult) {

	if (expectedResult.contains("Organization")) {
		return getOrgCodeError();                          // ORGANIZATION CODE field

	} else if (expectedResult.contains("email")) {
		return getEmailError().replace("\"", "");          // WORK EMAIL field

	} else {
		return "Unknown expected result : " + expectedResult;    // no matching field //check this
	}
}


//----------

//Select operational hub locators

public void selectBhiwandiHub() {
	elementUtils1.clickaftervisible(bhiwandiHub);
}

public void clickLaunchDashboard() {
	elementUtils1.clickaftervisible(launchDashboard);
}

public boolean isDashboardPageDisplayed() {
	elementUtils1.explicitWaitVisible(dashboardHeading);
	return Elementutils1.isDisplayed(dashboardHeading);
}

public void clickContinueToRoles() {
	elementUtils1.clickaftervisible(continueToRolesButton);
}

public void clickConfirmRoles() {
	elementUtils1.clickaftervisible(confirmRolesButton);
}

public void clickEnterDashboard() {
	elementUtils1.clickaftervisible(enterDashboardButton);
}

//-------

public void clickRouteIq() {
	elementUtils1.clickaftervisible(routeIqdropdown);
}

public void clickLogout() {
    elementUtils1.clickaftervisible(logoutButton);   
}


}

