package HRMPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class AddEmpPage {
	WebDriver driver;
	public AddEmpPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	@FindBy(xpath = "//b[normalize-space()='PIM']") WebElement clickPim;
	@FindBy(xpath = "//input[@id='btnAdd']") WebElement clickAdd;
	@FindBy(xpath = "//input[@id='firstName']") WebElement EnterFname;
	@FindBy(xpath = "//input[@id='middleName']") WebElement EnterMname;
	@FindBy(xpath = "//input[@id='lastName']") WebElement EnterLname;
	@FindBy(xpath = "//input[@id='employeeId']") WebElement CaptureEID;
	@FindBy(xpath = "//input[@id='btnSave']") WebElement clickSave;
	@FindBy(xpath = "//input[@id='personal_txtEmployeeId']") WebElement EmpID;
	public boolean HRm_Emp(String fname,String mname,String Lname) throws Throwable
	{
		this.clickPim.click();
		this.clickAdd.click();
		this.EnterFname.sendKeys(fname);
		this.EnterMname.sendKeys(mname);
		this.EnterLname.sendKeys(Lname);
		String Expected_Id = this.CaptureEID.getAttribute("value");
		this.clickSave.click();
		Thread.sleep(2000);
		String Actual_Id = this.EmpID.getAttribute("value");
		if(Expected_Id.equals(Actual_Id))
		{
			//Reporter.log("Add Employess Success  "+Expected_Id+"   "+Actual_Id,true);
			return true;
		}
		else
		{
			//Reporter.log("Add Employess UnSuccess  "+Expected_Id+"   "+Actual_Id,true);
			return false;
		}
		
	}
	

}
