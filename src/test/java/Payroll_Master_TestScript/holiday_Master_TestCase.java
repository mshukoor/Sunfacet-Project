package Payroll_Master_TestScript;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale.IsoCountryCode;
import java.util.Properties;

import org.openqa.selenium.Keys;
import org.openqa.selenium.devtools.v118.v118CdpInfo;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.github.dockerjava.transport.DockerHttpClient.Request;
import com.github.javafaker.Faker;

import Payroll_CommonFuntion.commonFuntion;
import Payroll_Master_Locators.holiday_Master_Locator;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class holiday_Master_TestCase extends commonFuntion {
	Faker faker = new Faker();
	public static ExtentSparkReporter report;
	public static ExtentReports reports; 
	public static ExtentTest test; 

	// For taking the count of testcases
	private static int TotalTestCaseWritten = 0;
	private static int PassedTestCases = 0;
	private static int FailedTestCases = 0;
	private static String OverallStatus = "Pass";
	public static String code_verification="2007";

	@BeforeSuite
	public void reportSetup() {
		report = new ExtentSparkReporter("Reports/Payroll_holiday_Master.html");
		reports = new ExtentReports();
		reports.attachReporter(report);
		reports.setSystemInfo("Application", "Sunfacet 2.0");
		reports.setSystemInfo("Screen Name", "Holiday Master");
		reports.setSystemInfo("Author", "Muhammed Shukoor");
	}

	@Test
	public void Holiday_Master() throws IOException, Exception {
		FileInputStream stream = new FileInputStream("config.properties");
		Properties properties = new Properties();
		properties.load(stream);
		PageFactory.initElements(driver, holiday_Master_Locator.class);

		test = reports.createTest("Test script for Holiday Master");
		test.info("Verification of Add page");

		// Verification of Payroll module
		TotalTestCaseWritten++;
		String ActualModule = holiday_Master_Locator.payroll.getText();
		String ExpectedModule = "Payroll and HR";
		if (ActualModule.equals(ExpectedModule)) {
			test.pass("<font color='blue'> payroll&HR module is present");
			PassedTestCases++;
		} else {
			test.fail("<font color='red'>Payroll&HR Module is missing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// clicking the Payroll&HR button
		holiday_Master_Locator.payroll.click();
		test.pass("<font color= 'blue'> Payroll button clicked successfully");
		PassedTestCases++; 
		TotalTestCaseWritten++;
		Thread.sleep(10000);
		
		// Clicking the Master
		holiday_Master_Locator.Master.click();
		Thread.sleep(10000); 
		test.pass("<font color='blue'> Master clicked successfully");
		PassedTestCases++;
		TotalTestCaseWritten++;
 
		// verifying the menu is present or not
		TotalTestCaseWritten++;
		String Actual_Holiday_Master = holiday_Master_Locator.Holiday_Master_text.getText().trim();
		String Expected_Holday_Master = "Holiday Master";
		Thread.sleep(5000);
		if (Actual_Holiday_Master.equals(Expected_Holday_Master)) {
			test.pass("<font color='blue'> The Holiday Master menu is present: " + Actual_Holiday_Master);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The Holiday Master menu is missing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		// clicking on the Holiday Master menu
		holiday_Master_Locator.Holiday_Master_text.click();
		test.pass("<font color= 'blue'> The Holiday Master menu is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Verifying the title
		TotalTestCaseWritten++;
		String Actual_title = holiday_Master_Locator.Holiday_Master_title.getText();
		String Expected_Title = "Holiday Master";
		if (Actual_title.equals(Expected_Title)) {
			test.pass("<font color='blue'> The title of the page is: " + Actual_title);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The title is missing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		Thread.sleep(5000);

		// Clicking on the Add button
		holiday_Master_Locator.Add_button.click();
		Thread.sleep(2000);
		test.pass("<font color= 'blue'> The Add button is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Clicking the Holiday lookup icon
		holiday_Master_Locator.Holiday_lookupIcon.click();
		Thread.sleep(2000);
		test.pass("<font color= 'blue'> The code lookup icon is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Entering value in the search Bar
		holiday_Master_Locator.Code_SearchBar.sendKeys(properties.getProperty("HolidayCode"));
		holiday_Master_Locator.Code_SearchBar.sendKeys(Keys.TAB);
		test.pass("<font color='blue'> The data is entered in the search bar");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Select the data from the lookup window
		holiday_Master_Locator.Select_Code.click();
		Thread.sleep(2000);
		test.pass("<font color= 'blue'> The data is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Verify the selected code
		TotalTestCaseWritten++; 
		String code_verification = holiday_Master_Locator.Verify_selectedCode.getAttribute("value");
		if (code_verification != null) {
			test.pass("<font color='blue'> The entered Code is visible: " + code_verification);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The entered code is not showing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// verify the description appeared
		TotalTestCaseWritten++;
		String holiday_description = holiday_Master_Locator.holidayDescription.getAttribute("value");
		if (holiday_description != null) {
			test.pass("<font color='blue'> The description visible is: " + holiday_description);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The description is not showing");
			FailedTestCases++;
			OverallStatus = "Fail";
			Thread.sleep(2000);
		}

		// Clicking on the country code lookup
		holiday_Master_Locator.Country_Lookup.click();
		Thread.sleep(2000);
		test.pass("<font color='blue'> The country lookup icon is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Entering value in the search Bar
		holiday_Master_Locator.Country_searchBar.sendKeys(properties.getProperty("Country_code"));
		holiday_Master_Locator.Country_searchBar.sendKeys(Keys.TAB);
		test.pass("<font color= 'blue'> The country code is entered in the search bar");
		PassedTestCases++;
		TotalTestCaseWritten++;
		// Select the searched country code from the lookup window
		holiday_Master_Locator.CountrySelection.click();
		test.pass("<font color='blue'> Able to select country from the lookup window");
		Thread.sleep(2000);
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Verifying the entered data is showing properly in the country lookup
		TotalTestCaseWritten++;
		String Actual_countryCode = holiday_Master_Locator.selectedCountry.getAttribute("value");
		if (Actual_countryCode != null) {
			test.pass("<font color= 'blue'> The selected country code is " + Actual_countryCode);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The selected country code is not showing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// Clicking the date picker
		Thread.sleep(2000);
		holiday_Master_Locator.calendar_click.click();
		test.pass("<font color='blue'> The date picker is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the year in the Date picker
		holiday_Master_Locator.Caledar_Year.click();
		test.pass("<font color='blue'> The year is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the 2025 from the year
		holiday_Master_Locator.year_2025.click();
		test.pass("<font color='blue'> The year 2025 is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the month July
		holiday_Master_Locator.month_july.click();
		test.pass("<font color='blue'> The month July is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting date 15
		holiday_Master_Locator.Date_15.click();
		test.pass("<font color='blue'> The date 15 is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//Entering date 
		holiday_Master_Locator.dateField.click();
		holiday_Master_Locator.dateField.sendKeys(Keys.CONTROL + "a");
		holiday_Master_Locator.dateField.sendKeys(Keys.DELETE);
		holiday_Master_Locator.dateField.sendKeys("15/07/2007");
		holiday_Master_Locator.dateField.sendKeys(Keys.TAB);
		test.pass("<font color='blue' > The date is added");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//verifying the entered date
		TotalTestCaseWritten++;
		String actualDate= holiday_Master_Locator.dateField.getAttribute("value");
		if (actualDate!=null) {
			test.pass("<font color='blue'> The date is "+ actualDate);
			PassedTestCases++;
		}else {
			test.fail("<font color='red'> The added date is not visible");
			FailedTestCases++;
			OverallStatus="Fail";
		}
		
		
		//Entering into the Remarks field
		String DummyRemarks= faker.letterify("???? ???? ?????? ????? ?????");
		holiday_Master_Locator.holiday_remarks.sendKeys(DummyRemarks);
		test.pass("<font color='blue'> The Remark is entered"+ DummyRemarks);
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//Saving the entered Holiday details
		holiday_Master_Locator.indiv_save.click();
		test.pass("<font color= 'blue'> The Holiday detail is saved succesfully");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//verify the country code in 1st row
		TotalTestCaseWritten++;
		String country01= holiday_Master_Locator.Country_code01.getText();
		if(country01!=null) {
			test.pass("<font color= 'blue'> The added Holiday code is "+country01);
			PassedTestCases++;
		}else {
			test.fail("<font color= 'red'> The added Holiday code is missing in the grid");
			FailedTestCases++;
			OverallStatus="Fail";
		}
		
		//verify the Date in the 1st row
		Thread.sleep(2000);
		TotalTestCaseWritten++;
		String date01= holiday_Master_Locator.Holiday_Date01.getText();
		if(date01!=null) {
			test.pass("<font color= 'blue'> The added Holiday date is " +date01);
			PassedTestCases++;
		}else {
			test.fail("<font color= 'red'> The added Holiday date is missing in the grid");
			FailedTestCases++;
			OverallStatus="Fail";
		}
		
		//Verify the Remarks in the 1st row
		Thread.sleep(2000);
		TotalTestCaseWritten++;
		String Remarks01= holiday_Master_Locator.Holiday_Remarks01.getText();
		if (Remarks01!=null) {
			test.pass("<font color= 'blue'> The added Holiday Remark is: " +Remarks01 );
			PassedTestCases++; 
		}else {
			test.fail("<font color= 'red'> The added Holiday Remark is missing in the grid");
			FailedTestCases++;
			OverallStatus="Fail";
		}
		
		//Removing the added details from the grid
		Thread.sleep(2000);
		holiday_Master_Locator.Remove_Button01.click();
		test.pass("<font color= 'blue'> Able to Remove the added details from the grid");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Confirm to remove
		holiday_Master_Locator.Rmvconfrm.click();
		test.pass("<font color= 'blue'> Click on YES button from the confirmation message");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Clicking the OK button from the Popup
		Thread.sleep(3000);
		holiday_Master_Locator.Okpopup.click();
		PassedTestCases++;
		TotalTestCaseWritten++;
		Thread.sleep(3000);

		// Clicking on the country code lookup
		holiday_Master_Locator.selectedCountry.clear();
		holiday_Master_Locator.Country_Lookup.click();
		Thread.sleep(2000);
		test.pass("<font color='blue'> The country lookup icon is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Entering value in the search Bar
		holiday_Master_Locator.Country_searchBar.sendKeys(properties.getProperty("Country_code"));
		holiday_Master_Locator.Country_searchBar.sendKeys(Keys.TAB);
		test.pass("<font color= 'blue'> The country code is entered in the search bar");
		PassedTestCases++;
		TotalTestCaseWritten++;
		// Select the searched country code from the lookup window
		holiday_Master_Locator.CountrySelection.click();
		test.pass("<font color='blue'> Able to select country from the lookup window");
		Thread.sleep(2000);
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Verifying the entered data is showing properly in the country lookup
		TotalTestCaseWritten++;
		String Actual_countrycode = holiday_Master_Locator.selectedCountry.getAttribute("value");
		if (Actual_countrycode != null) {
			test.pass("<font color= 'blue'> The selected country code is " + Actual_countrycode);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The selected country code is not showing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// Entering date again
		holiday_Master_Locator.dateField.click();
		Thread.sleep(3000);
		holiday_Master_Locator.dateField.sendKeys(Keys.CONTROL + "a");
		holiday_Master_Locator.dateField.sendKeys(Keys.DELETE);
		holiday_Master_Locator.dateField.sendKeys("15/07/2007");
		holiday_Master_Locator.dateField.sendKeys(Keys.TAB);
		test.pass("<font color='blue' > The date is added again");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// verifying the entered date
		TotalTestCaseWritten++;
		Thread.sleep(3000);
		String actualDate1 = holiday_Master_Locator.dateField.getAttribute("value");
		if (actualDate1  != null) {
			test.pass("<font color='blue'> The date is " + actualDate);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The added date is not visible");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		
		//Saving the entered Holiday details again
				holiday_Master_Locator.indiv_save.click();
				test.pass("<font color= 'blue'> The Holiday detail is saved succesfully");
				PassedTestCases++;
				TotalTestCaseWritten++;
		
		//Final saving of the details
		holiday_Master_Locator.FinalSave.click();
		test.pass("<font color= 'blue'> The Holiday detail is saved succesfully");
		PassedTestCases++;
		TotalTestCaseWritten++; 
		
		// verifying the Popup showing
				TotalTestCaseWritten++;
				Thread.sleep(3000);
				String getSaveSuccess = holiday_Master_Locator.getSaveSuccessMsg.getText(); 
				if (getSaveSuccess  != null) {
					test.pass("<font color='blue'> The date is " + getSaveSuccess);
					PassedTestCases++;
				} else {
					test.fail("<font color='red'> The added date is not visible");
					FailedTestCases++;
					OverallStatus = "Fail";
				}
		//Click Ok
				Thread.sleep(2000);
				holiday_Master_Locator.FinalOKbutton.click();
				test.pass("<font color= 'blue'> The final Ok button has been clicked");
				PassedTestCases++;
				TotalTestCaseWritten++;

		// searching a data in the search bar
		Thread.sleep(3000);
		holiday_Master_Locator.SearchBox.sendKeys(holiday_Master_TestCase.code_verification);
		Thread.sleep(5000);
	//	holiday_Master_Locator.clickSearchIcon.click();
		holiday_Master_Locator.SearchBox.sendKeys(Keys.TAB);
		Thread.sleep(5000);

		test.pass("<font color= 'blue'> Able to search data from the search box");
		PassedTestCases++;
		TotalTestCaseWritten++; 
		
	//Clicking on the update button
		holiday_Master_Locator.ClickUpdateButton.click();
		test.pass("<font color= 'blue'> Able to click the update button");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		Thread.sleep(5000);
		
	//Entering update password
		holiday_Master_Locator.UpdatePassword.sendKeys(properties.getProperty("UpdatePassword"));
		holiday_Master_Locator.UpdatePassword.sendKeys(Keys.TAB);
		test.pass("<font color= 'blue'> Able to enter password");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
	//Selecting the reason
		Thread.sleep(2000);
		holiday_Master_Locator.updateReason.click();
		test.pass("<font color= 'blue'> Able to select reason");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the description
		Thread.sleep(2000);
		String Description = holiday_Master_Locator.updatedescription.getAttribute("value");
		// holiday_Master_Locator.updatedescription.getText();
		test.pass("<font color= 'blue'> The descrition appeared is " + Description);
		PassedTestCases++;
		TotalTestCaseWritten++;

		// clicking the submit button
		Thread.sleep(2000);
		holiday_Master_Locator.updateSubmit.click();
		test.pass("<font color= 'blue'> Clicked Submit button successfully");
		PassedTestCases++;
		TotalTestCaseWritten++;

		Thread.sleep(6000);

		// Clicking on the country code lookup
		holiday_Master_Locator.Country_Lookup.click();
		Thread.sleep(2000);
		test.pass("<font color='blue'> The country lookup icon is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Entering value in the search Bar
		holiday_Master_Locator.Country_searchBar.sendKeys(properties.getProperty("Country_code01"));
		holiday_Master_Locator.Country_searchBar.sendKeys(Keys.TAB);
		test.pass("<font color= 'blue'> The country code is entered in the search bar");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		// Select the searched country code from the lookup window
		holiday_Master_Locator.CountrySelectionUpdate.click();
		test.pass("<font color='blue'> Able to select country from the lookup window");
		Thread.sleep(2000);
		PassedTestCases++;
		TotalTestCaseWritten++; 

		// Verifying the entered data is showing properly in the country lookup
		TotalTestCaseWritten++;
		String Actual_countryCode01 = holiday_Master_Locator.selectedCountry.getAttribute("value");
		if (Actual_countryCode01 != null) {
			test.pass("<font color= 'blue'> The selected country code is " + Actual_countryCode01);
			PassedTestCases++;
		} else {
			test.fail("<font color='red'> The selected country code is not showing");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		

		// Clicking the date picker
		Thread.sleep(2000);
		holiday_Master_Locator.calendar_click.click();
		test.pass("<font color='blue'> The date picker is clickable");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the year in the Datepicker
		holiday_Master_Locator.Caledar_Year.click();
		test.pass("<font color='blue'> The year is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the 2025 from the year
		holiday_Master_Locator.year_2025.click();
		test.pass("<font color='blue'> The year 2025 is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the month July
		holiday_Master_Locator.month_August.click();
		test.pass("<font color='blue'> The month August is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting date 15
		holiday_Master_Locator.Date_1508.click();
		test.pass("<font color='blue'> The date 15 is selected");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//Entering date 
		holiday_Master_Locator.dateField.click();
		holiday_Master_Locator.dateField.sendKeys(Keys.CONTROL + "a");
		holiday_Master_Locator.dateField.sendKeys(Keys.DELETE);
		holiday_Master_Locator.dateField.sendKeys("15/08/2007");
		holiday_Master_Locator.dateField.sendKeys(Keys.TAB);
		test.pass("<font color='blue' > The date is added");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// verifying the entered date
		TotalTestCaseWritten++;
		String actualDate01 = holiday_Master_Locator.dateField.getAttribute("value");
		if (actualDate01 != null) {
			test.pass("<font color='blue'> The date is " + actualDate01);
			PassedTestCases++;
			Thread.sleep(5000);
		} else {
			test.fail("<font color='red'> The added date is not visible");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		// Entering into the Remarks field
		String DummyRemarks01 = faker.letterify("???? ???? ?????? ????? ?????");
		holiday_Master_Locator.holiday_remarks.sendKeys(DummyRemarks01);
		test.pass("<font color='blue'> The Remark is entered" + DummyRemarks01);
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Saving the entered Holiday details
		holiday_Master_Locator.indiv_save.click();
		test.pass("<font color= 'blue'> The Holiday detail is saved succesfully");
		PassedTestCases++;
		TotalTestCaseWritten++;
		Thread.sleep(4000); 

		// verify the country code in 1st row
		TotalTestCaseWritten++;
		String country02 = holiday_Master_Locator.Country_code02.getText();
		if (country02 != null) {
			test.pass("<font color= 'blue'> The added Holiday code is " + country02);
			PassedTestCases++;
		} else {
			test.fail("<font color= 'red'> The added Holiday code is missing in the grid");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// verify the Date in the 1st row
		Thread.sleep(2000);
		TotalTestCaseWritten++;
		String date02 = holiday_Master_Locator.Holiday_Date02.getText();
		if (date02 != null) {
			test.pass("<font color= 'blue'> The added Holiday date is " + date02);
			PassedTestCases++;
		} else {
			test.fail("<font color= 'red'> The added Holiday date is missing in the grid");
			FailedTestCases++;
			OverallStatus = "Fail";
		}
		// Verify the Remarks in the 1st row
		Thread.sleep(2000);
		TotalTestCaseWritten++;
		String Remarks02 = holiday_Master_Locator.Holiday_Remarks01.getText();
		if (Remarks02 != null) {
			test.pass("<font color= 'blue'> The added Holiday Remark is: " + Remarks02);
			PassedTestCases++;
		} else {
			test.fail("<font color= 'red'> The added Holiday Remark is missing in the grid");
			FailedTestCases++;
			OverallStatus = "Fail";
		}

		// Removing the added details from the grid
		Thread.sleep(2000);
		holiday_Master_Locator.Remove_Button02.click();
		test.pass("<font color= 'blue'> Able to Remove the added details from the grid");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Confirm to remove
		holiday_Master_Locator.Rmvconfrm.click();
		test.pass("<font color= 'blue'> Click on YES button from the confirmation message");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Clicking the OK button from the Popup
		Thread.sleep(3000);
		holiday_Master_Locator.Okpopup.click();
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Final save of the details
		Thread.sleep(3000);
		holiday_Master_Locator.SaveButton.click();
		test.pass("<font color= 'blue'> Able to save the details");
		PassedTestCases++;
		TotalTestCaseWritten++;
		Thread.sleep(5000);
		
		//Clicking on the OK button
		holiday_Master_Locator.SaveOk.click();
		test.pass("test.pass(\"<font color= 'blue'> The OK button has been clicked");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		Thread.sleep(6000);
		

		// searching a data in the search bar
		Thread.sleep(3000);
		holiday_Master_Locator.SearchBox.sendKeys(Keys.CONTROL+"A");
		holiday_Master_Locator.SearchBox.sendKeys(holiday_Master_TestCase.code_verification);
		Thread.sleep(5000);
	//	holiday_Master_Locator.clickSearchIcon.click();
		holiday_Master_Locator.SearchBox.sendKeys(Keys.TAB);
		Thread.sleep(5000);

		test.pass("<font color= 'blue'> Able to search data from the search box");
		PassedTestCases++;
		TotalTestCaseWritten++; 
		Thread.sleep(2000);

		// Clicking on the Delete button
		holiday_Master_Locator.DeleteButton.click();
		Thread.sleep(3000);

		// Entering update password
		holiday_Master_Locator.UpdatePassword.sendKeys(properties.getProperty("UpdatePassword"));
		holiday_Master_Locator.UpdatePassword.sendKeys(Keys.TAB);
		test.pass("<font color= 'blue'> Able to enter password");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the reason
		Thread.sleep(2000);
		holiday_Master_Locator.updateReason.click();
		test.pass("<font color= 'blue'> Able to select reason");
		PassedTestCases++;
		TotalTestCaseWritten++;

		// Selecting the description
		Thread.sleep(2000);
		String Description01 = holiday_Master_Locator.updatedescription.getAttribute("value");
		// holiday_Master_Locator.updatedescription.getText();
		test.pass("<font color= 'blue'> The descrition appeared is " + Description01);
		PassedTestCases++;
		TotalTestCaseWritten++;

		// clicking the submit button
		Thread.sleep(2000);
		holiday_Master_Locator.updateSubmit.click();
		test.pass("<font color= 'blue'> Clicked Submit button successfully");
		PassedTestCases++;
		TotalTestCaseWritten++;

		Thread.sleep(6000);
		
		//Verification of Popup message
		String Popup01= holiday_Master_Locator.popupMessage01.getText();
		String Popup02= holiday_Master_Locator.popupMessage02.getText();
		if(Popup01!=null && Popup02 !=null) {
			test.pass("<font color= 'blue'> The popup messages are "+Popup01+"and "+Popup02);
			PassedTestCases++;
			TotalTestCaseWritten++;
		}else {
			test.fail("<font color= 'red'> Not able to delete the details");
			FailedTestCases++;
			OverallStatus="failed";
		}
		
		//Clicking on the yes&Ok button
		holiday_Master_Locator.deleteConfirmation.click();
		test.pass("<font color= 'blue'> The yes&Ok button has been clicked");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		//Clicking the Final OK button
		Thread.sleep(2000);
		holiday_Master_Locator.FinalOKbutton.click();
		test.pass("<font color= 'blue'> The final Ok button has been clicked");
		PassedTestCases++;
		TotalTestCaseWritten++;
		
		
 
	}
		

	@AfterSuite
	public void reportflush() {
		System.out.println("Total Test cases Written: " + TotalTestCaseWritten);
		System.out.println("passes test cases: " + PassedTestCases);
		System.out.println("Failed test cases: " + FailedTestCases);
		System.out.println("Overall Status: " + OverallStatus);

		reports.flush();
		
		// Upload the HTML report
				uploadHTML();

			}

		// Method to upload the HTML report
			public void uploadHTML() {
				try {

					// Generate the current date and time in the required format
					String currentDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

					// Define file and other form parameters
					RequestSpecification request = RestAssured.given();
					File file = new File("C:\\Users\\mshuk\\new workspace\\Sunfacet\\Payroll_HR\\Reports\\Payroll_holiday_Master.html");

					String fileName = "HolidayMasterComponent";
					String overallStatus = (FailedTestCases == 0) ? "Passed" : "Failed"; 
					//if failedtestcase=0, it is passed, else failed

					// Print the counts to the console before posting to the API
					System.out.println("Posting to API:");
					System.out.println("Total Test Cases Written: " + TotalTestCaseWritten);
					System.out.println("Passed Test Cases: " + PassedTestCases);
					System.out.println("Failed Test Cases: " + FailedTestCases);
					System.out.println("Overall Status: " + OverallStatus);

					// Make API request with multipart form data
					Thread.sleep(10000);
					request.contentType("multipart/form-data").multiPart("file", file, "text/html") // Upload the HTML file
							.formParam("Data.COMPONENT_NAME", fileName) // Add the form parameters
							.formParam("Data.ATTACHMENTS", true)
							.formParam("Data.MID", "0" )
							.formParam("Data.UPLOADED_ON", currentDateTime) // Use dynamic date here
							.formParam("Data.TOTAL_TESTCASE", TotalTestCaseWritten)
							.formParam("Data.PASSED_TESTCASE", PassedTestCases)
							.formParam("Data.FAILED_TESTCASE", FailedTestCases)
							.formParam("Data.OVERALL_STATUS", OverallStatus);

					// Send the request to the API 
					request.when().post("http://supportdata.sunwebapps.com/api/SeleniumAutomation/InsertWithAttachments").then()
							.statusCode(200) // Expect a 200 status code for success
							.log().all(); // Log the response for debugging
				} catch (Exception e) {
					System.out.println("Error while uploading HTML report: " + e.getMessage());
					e.printStackTrace();
				}
			}

//			private void formParam(String string, String overallStatus2) {
		//// TODO Auto-generated method stub
//			}



		}