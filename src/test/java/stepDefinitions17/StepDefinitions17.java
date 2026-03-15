package stepDefinitions17;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageRepository.LoginPage;
import pageRepository.NewAccount;
import pageRepository.NewCustomerPage;
import utilities.BaseClass;
import utilities.FetchDataFromExcel;

public class StepDefinitions17 extends BaseClass {
	
	WebDriver driver = initialiseDriver();
	LoginPage obj = new LoginPage(driver);
	NewCustomerPage obj1 = new NewCustomerPage(driver);
	NewAccount obj3 = new NewAccount(driver);
	
	@Given("user opens the application")
	public void user_opens_the_application() {	
		getTitle();
	}

	@Given("user enters the username as {string}")
	public void user_enters_the_username_as(String username) {  
		obj.enterUserName(username);
	}

	@Given("user enters the password as {string}")
	public void user_enters_the_password_as(String password) {
		obj.enterPassword(password);
	}

	@When("user clicks on the login button")
	public void user_clicks_on_the_login_button() {
		obj.clickLogin();
	}

	@Then("user navigated to the homepage")
	public void user_navigated_to_the_homepage() {
		
		String URL = getCurrentURL();
		if (URL.contains("homepage"))
		{
			System.out.println("User is navigated to the home page");
		}
		else
		{
			throw new NullPointerException("Page navigation is not successful");
		}       
	}
	
	@Given("user is on the home page of the application")
	public void user_is_on_the_home_page_of_the_application() {
		getTitle();
	}

	@Given("user clicks on the New Customer link")
	public void user_clicks_on_the_new_customer_link() {
        obj1.clickOnNewCustLink();
	}

	@Given("user enters the customer name as {string}")
	public void user_enters_the_customer_name_as(String cust_name) {
        obj1.enterCustomerName(cust_name);
	}
	
	@Given("user selects a gender")
	public void user_selects_a_gender() {
	 obj1.selectGender();
	}
	
	@Given("user enters address as {string}")
	public void user_enters_address_as(String address) {
	   obj1.enterAddress(address);
	}
	
	@Given("user enters a date of birth as {string}")
	public void user_enters_a_date_of_birth_as(String dob) {
	obj1.enterDOB(dob);
	}

	@Given("user enters city name as {string}")
	public void user_enters_city_name_as(String city) {
	obj1.enterCity(city);
	}

	@Given("user enters phone number as {string}")
	public void user_enters_phone_number_as(String phone) {
	obj1.enterMobile(phone);
	}

	@Given("user enters state as {string}")
	public void user_enters_state_as(String state) {
	   obj1.enterState(state);
	}
	
	@Given("user enters pin as {string}")
	public void user_enters_pin_as(String pin) {
	   obj1.enterPIN(pin);
	}
	
	@Given("user enters email as {string}")
	public void user_enters_email_as(String email) {
	  obj1.enterEmail(email);
	}

	@Given("user enters password as {string}")
	public void user_enters_password_as(String password) {
	   obj1.enterPassword(password);
	}

	@Then("user a new customer is created")
	public void user_a_new_customer_is_created() {
		String URL = getCurrentURL();
		if (URL.contains("CustomerRegMsg"))
		{
			System.out.println("Customer Registered Successfully!!!");
		}
		else
		{
			throw new NullPointerException("Customer not registered");
		}       
	}

	@Then("user captures the cust_id")
	public void user_captures_the_cust_id() throws IOException {
	String customerId= obj1.getCust_id();
	FetchDataFromExcel.writeCustomerIDFirstSheet(customerId);
	}
	
	@When("user clicks on the submit button")
	public void user_clicks_on_the_submit_button() throws InterruptedException {
		Thread.sleep(3000);
	  obj1.clickSubmit();
	}
	
	@Given("user enters customer details")
	public void user_enters_customer_details(io.cucumber.datatable.DataTable dataTable) {
          
	   List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

	    Map<String, String> row = data.get(0);	
	    obj1.enterCustomerName(row.get("cust_name"));
	    obj1.enterDOB(row.get("dob"));
	    obj1.enterAddress(row.get("address"));
	    obj1.enterCity(row.get("city"));
	    obj1.enterState(row.get("state"));
	    obj1.enterPIN(row.get("pin"));
	    obj1.enterMobile(row.get("phone"));
	    obj1.enterEmail(generateRandomEmail());
	    obj1.enterPassword(row.get("password"));
	}
	
	@Given("user clicks on the New Account link")
	public void user_clicks_on_the_new_account_link() {    
	   obj3.clickOnAccountLink();
	}

	@Given("user enters account details")
	public void user_enters_account_details(io.cucumber.datatable.DataTable dataTable) throws IOException, InterruptedException {

		List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
	    Map<String, String> row = data.get(0);	    	
	   String custID =  FetchDataFromExcel.getCustomerIDFromFirstSheet();   
	   obj3.enterCustID(custID);
	   obj3.selectCurrentAccount();
	   obj3.enterInitialDepost(row.get("Initial deposit"));	
	}
	
	@When("user clicks on the submit button of the account form")
	public void user_clicks_on_the_submit_button_of_the_account_form() {
		obj3.clickOnSubmit();
	}

	@Then("account is created succesfully")
	public void account_is_created_succesfully() {
		String URL = getCurrentURL();
		if (URL.contains("AccCreateMsg"))
		{
			System.out.println("Account Generated Successfully!!!");
		}
		else
		{
			throw new NullPointerException("Account is not generated");
		}      
       
	}
	
	@Then("user captures account_id")
	public void user_captures_account_id() throws IOException {
		String accountID=  obj3.getCustomerID();
		FetchDataFromExcel.writeAccountNo(accountID);
	}
	
	@When("user clicks on the logout button")
	public void user_clicks_on_the_logout_button() {
       obj3.clickOnLogout();
	}
	
	@Then("user is logged out and an aleter pop-up is displayed")
	public void user_is_logged_out_and_an_aleter_pop_up_is_displayed() {
       obj3.succesfullLogout();
	}



}
