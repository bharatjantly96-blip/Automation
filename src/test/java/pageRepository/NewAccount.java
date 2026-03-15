package pageRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.BaseClass;

public class NewAccount extends BaseClass {
	
	WebDriver driver;
	
	public NewAccount (WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(xpath="//a[text()='New Account']")
	WebElement NewAccountLink;
	
	@FindBy(xpath="//input[@name='cusid']")
	WebElement Cust_id;
	
	@FindBy(xpath="//select[@name='selaccount']")
	WebElement Account_type;
	
	@FindBy(xpath="//input[@name='inideposit']")
	WebElement Initial_deposit;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement Submit;
	
	@FindBy(xpath="//table[@id='account']/descendant::tr[4]/child::td[2]")
	WebElement Account_ID;
	
	@FindBy(xpath="//a[text()='Log out']")
	WebElement Logout;
	
	public void clickOnAccountLink()
	{
		NewAccountLink.click();
	}
	
	public void enterCustID(String customerID)
	{
		Cust_id.sendKeys(customerID);
	}
	
	public void selectCurrentAccount() throws InterruptedException
	{
		Select select = new Select(Account_type);
		Thread.sleep(2000);
		select.selectByVisibleText("Current");
	}
	
	public void enterInitialDepost(String amount)
	{
		Initial_deposit.sendKeys(amount);
	}
	
	public void clickOnSubmit()
	{
		Submit.click();
	}
	
	public String getCustomerID()
	{
		return Account_ID.getText();
	}
	
	public void clickOnLogout()
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", Logout);
		js.executeScript("arguments[0].click();", Logout);
	}
	
	public void succesfullLogout()
	{
		driver.switchTo().alert().accept();
	}
	
	

}
