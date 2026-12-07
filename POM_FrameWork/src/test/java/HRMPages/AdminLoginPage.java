package HRMPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class AdminLoginPage {
	WebDriver driver;
	public AdminLoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//define repository for login
	@FindBy(id="txtUsername") WebElement username;
	@FindBy(name = "txtPassword") WebElement password;
	@FindBy(xpath = "//input[@id='btnLogin']") WebElement clickLogin;
	@FindBy(xpath = "//h1[normalize-space()='Dashboard']") WebElement dashboardtext;
	//write a method
	public void HRM_Login(String user,String pass) throws Throwable
	{
		this.username.sendKeys(user);
		this.password.sendKeys(pass);
		this.clickLogin.click();
		Thread.sleep(2000);
		if(!this.dashboardtext.isDisplayed())
		{
			Reporter.log("Login Unsuccess",true);
		}
		else
		{
			Reporter.log("Login success",true);
		}
		
	}
	
	

}
