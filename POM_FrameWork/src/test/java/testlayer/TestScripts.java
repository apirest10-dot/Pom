package testlayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import HRMPages.AddEmpPage;
import HRMPages.AdminLoginPage;
import HRMPages.AdminLogout;

public class TestScripts {
	WebDriver driver;
	@BeforeTest
	public void setUp() throws Throwable
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://orangehrm.qedgetech.com/");
		//create object for pageclass
		AdminLoginPage login =PageFactory.initElements(driver, AdminLoginPage.class);
		login.HRM_Login("Admin", "Qedge123!@#");
	}
	@Test
	public void ValodateEmp() throws Throwable
	{
		AddEmpPage emp = PageFactory.initElements(driver, AddEmpPage.class);
		boolean res = emp.HRm_Emp("Akhilesh", "PlayWright", "Selenium");
		if(res)
		{
			Reporter.log("Add Employee Success",true);
		}
		else
		{
			Reporter.log("Add Employee UnSuccess",true);
		}
		
	}
	@AfterTest
	public void tearDown() throws Throwable
	{
		AdminLogout logout = PageFactory.initElements(driver, AdminLogout.class);
		logout.HRM_Logout();
		driver.quit();
	}

}
