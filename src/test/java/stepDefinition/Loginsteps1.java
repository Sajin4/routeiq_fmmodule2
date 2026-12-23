package stepDefinition;

import org.testng.Assert;

import driverFactory.Driverfactory1;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Loginpage1;

public class Loginsteps1 {

	Loginpage1 lp = new Loginpage1(Driverfactory1.getDriver());
	
 
	 @Given("user is on the RouteIQ login page")
	 public void user_is_on_the_route_iq_login_page() {
	     
		 System.out.println("user is on the RouteIQ login page");
		
	 }

	//1st scenario 
	 @When("user enters organization code {string}")
	 public void user_enters_organization_code(String orgCode ) {
	     
		 lp.enterOrgCode(orgCode);
	 }

	 @When("user enters work email {string}")
	 public void user_enters_work_email(String email) {
	    
		 lp.enterEmail(email);
	 }

	 @When("user enters password {string}")
	 public void user_enters_password(String password) {
	    
		 lp.enterPassword(password);
	 }

	 @When("user clicks the login button")
	 public void user_clicks_the_login_button() {
	    
		 lp.clickLogin();
	 }
	 
	 @Then("the user should login & {string} message should be displayed")
	 public void the_user_should_login_message_should_be_displayed(String expectedResult) {
	     
		 System.out.println("user should login");
		 String actualResult = lp.getMessageText(expectedResult);
			Assert.assertEquals(actualResult, expectedResult, "Message mismatch");
			System.out.println(actualResult + " message is displayed");
	 }
	 
	 
	 //2nd scenario
	 @When("user logs in with valid credentials")
	 public void user_logs_in_with_valid_credentials() {
	     
		    lp.enterOrgCode("MAH-LOGIX");
			lp.enterEmail("testingteamkiaq@gmail.com");
			lp.enterPassword("Testing@123456");
			lp.clickLogin();
	 }
	 
	 @When("user selects the Hub")
	 public void user_selects_the_hub() {
	     
		 //lp.selectBhiwandiHub();
		 //lp.clickLaunchDashboard();
		 lp.selectAnyHub();
	 }

	 @When("user clicks the Launch Operation Dashboard button")
	 public void user_clicks_the_launch_operation_dashboard_button() {
	     
		 //lp.clickContinueToRoles();
		 //lp.clickConfirmRoles();
		 //lp.clickEnterDashboard();
		 lp.clickLaunchDashboard();
	 }

	 @Then("Operations dashboard page should be displayed")
	 public void operations_dashboard_page_should_be_displayed() {
	     
		 Assert.assertTrue(lp.isDashboardPageDisplayed(), "Operations dashboard page is not displayed");
		  System.out.println("Operations dashboard page is displayed");
	 }
	 
	 
	//3rd scenario	 
	 @When("user selects the pimary Hub")
	 public void user_selects_the_pimary_hub() {
	    
		 lp.selectPrimaryHub();
	 }
	 
	 //4th scenario
	 @When("user clicks the Sign out button")
	 public void user_clicks_the_sign_out_button() {
	     
		 lp.clickSignOut();
	 }
	 
	 @Then("user should be signed out successfully and the login page should be displayed")
	 public void user_should_be_signed_out_successfully_and_the_login_page_should_be_displayed() {
	     
		 String actualHeading = lp.getSignInHeading();
			Assert.assertEquals(actualHeading, "Sign in to RouteIQ", "Login page heading mismatch");
			System.out.println("User signed out successfully");
	 }

	
	 //5th scenario
	 @When("user clicks the Forgot password link")
	 public void user_clicks_the_forgot_password_link() {
	     
		 lp.clickForgotPassword();
	 }
	 @When("user is on the Reset your password page")
	 public void user_is_on_the_reset_your_password_page() {
	    
		 Assert.assertTrue(lp.isResetPasswordPageDisplayed(), "Reset your password page is not displayed");
			System.out.println("Reset your password page is displayed");
	 }
	 @When("user enters reset organization code {string}")
	 public void user_enters_reset_organization_code(String orgCode) {
	     
		   lp.enterResetOrgCode(orgCode);
	 }
	 @When("user enters reset work email {string}")
	 public void user_enters_reset_work_email(String email) {
	   
		 lp.enterResetEmail(email);
	 }
	 @When("user clicks the Send recovery link button")
	 public void user_clicks_the_send_recovery_link_button() {
	   
		 lp.clickSendRecoveryLink();
	 }
	 @Then("user should be redirected to Check your email page & {string} message should be displayed")
	 public void user_should_be_redirected_to_check_your_email_page_message_should_be_displayed(String string) {  
		 
	 }

 }
