package Payroll_Master_Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class holiday_Master_Locator {
	
	@FindBy(id= "username")
	public static WebElement username;
	
	@FindBy(id="password")
	public static WebElement password;
	
	@FindBy(id="branch")
	public static WebElement branch;
	
	@FindBy(id="year")
	public static WebElement year;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	public static WebElement SignIn;
	
	@FindBy(xpath="//h6[text()='Payroll and HR']")
	public static WebElement payroll;
	
	
	@FindBy (xpath = "//button[text()=' Master ']")
	public static WebElement Master;
	
	@FindBy (xpath = "//button[text()=' Holiday Master ']")
	public static WebElement Holiday_Master_text;
	
	@FindBy (xpath = "//h5[text()='Holiday Master']")
	public static WebElement Holiday_Master_title;
	
	//Add page functionality
	
	@FindBy(xpath = "//button[text()=' Add ']")
	public static WebElement Add_button;
	
	@FindBy (xpath = "(//label[text()='Code *']//parent::div//following::i)[1]")
	public static WebElement Holiday_lookupIcon;
	
	@FindBy (xpath = "//h6[text()='Code']//parent::div//following::input")
	public static WebElement Code_SearchBar;

	@FindBy (xpath = "//td[text()=' 2007 ']")
	public static WebElement Select_Code;
	
	@FindBy (id="HOLIDAY_MASTER")
	public static WebElement Verify_selectedCode;
	
	@FindBy (id="HOLIDAY_DESCRIPTION")
	public static WebElement holidayDescription;
	
	@FindBy (xpath = "//label[text()='Country Code *']//parent::div//following::i")
	public static WebElement Country_Lookup;
	
	@FindBy (xpath = "//h6[text()='Country Code']//parent::div//following::input")
	public static WebElement Country_searchBar;
	
	@FindBy (xpath = "//td[text()=' IN ']")
	public static WebElement CountrySelection;
	
	@FindBy (id="COUNTRY_CODE")
	public static WebElement selectedCountry;
	
	@FindBy (xpath="(//label[text()='Holiday']//parent::div//following::span)[2]")
	public static WebElement calendar_click;
	
	@FindBy (xpath = "(//button[@aria-label='Choose month and year']//child::span)[1]")
	public static WebElement Caledar_Year;
	
	@FindBy (xpath = "//div[text()=' 2025 ']")
	public static WebElement year_2025;
	
	@FindBy (xpath = "//div[text()=' JUL ']")
	public static WebElement month_july;
	
	@FindBy (xpath = "//div[text()=' 15 ']")
	public static WebElement Date_15;
	
	@FindBy (xpath = "//label[@id='ID029']//following::div//child::input[@id='HOLIDAY_MASTER_REMARKS']")
	public static WebElement holiday_remarks;
	
	@FindBy (xpath = "(//button[text()=' Save '])[2]")
	public static WebElement indiv_save;
	
	@FindBy (xpath = "(//div[text()='Country Code']//following::tr//child::td)[2]")
	public static WebElement Country_code01;
	
	@FindBy (xpath = "(//td[@aria-label='Column Date']//following::div//child::td)[3]")
	public static WebElement Holiday_Date01;
	
	@FindBy (xpath = "(//div[text()='Remarks']//following::tr//child::td)[4]")
	public static WebElement Holiday_Remarks01;
	
	@FindBy (xpath = "//button[text()='Remove']")
	public static WebElement Remove_Button01;
	
	@FindBy (xpath = "(//button[text()=' Save '])[1]")
	public static WebElement FinalSave;
	
	@FindBy(xpath="//h2[text()='Saved Successfully']")
	public static WebElement getSaveSuccessMsg;
	
	@FindBy (id="DateValidation")
	public static WebElement dateField;
	
	@FindBy (xpath = "//button[text()='Yes, delete!']")
	public static WebElement Rmvconfrm;
	
	@FindBy (xpath = "//button[text()='OK']")
	public static WebElement Okpopup;
	
	//Update page
	@FindBy (xpath = "//input[@placeholder='Search...']")
	public static WebElement SearchBox;
	
	
	@FindBy(xpath="//*[@id=\"layout-wrapper\"]/div/div/app-retail-master/div/div[2]/div[1]/div/div/div/div/div/master-grid/div[1]/div[2]/div/div/i")
	public static WebElement clickSearchIcon;
	
	@FindBy (xpath = "//*[@id=\"gridContainer\"]/div/div[6]/div[2]/table/tbody/tr[1]/td[1]/a[1]")
	public static WebElement ClickUpdateButton;
	
	@FindBy (xpath = "//input[@formcontrolname='password']")
	public static WebElement UpdatePassword;
	
	@FindBy (xpath = "//span[text()=' GEN ']")
	public static WebElement updateReason;
	
	@FindBy (xpath = "//textarea[@formcontrolname='description']")
	public static WebElement updatedescription;
	
	@FindBy (xpath = "//span[text()=' Submit ']")
	public static WebElement updateSubmit;
	@FindBy (xpath = "//td[text()=' AE ']")
	public static WebElement CountrySelectionUpdate;
	
	@FindBy (xpath = "//div[text()=' AUG ']")
	public static WebElement month_August;
	
	@FindBy (xpath = "//div[text()=' 15 ']")
	public static WebElement Date_1508;
	
	@FindBy (xpath = "(//div[text()='Country Code']//following::tr//child::td)[7]")
	public static WebElement Country_code02;
	
	@FindBy (xpath = "(//td[@aria-label='Column Date']//following::div//child::td)[8]")
	public static WebElement Holiday_Date02;
	
	@FindBy (xpath = "(//div[text()='Remarks']//following::tr//child::td)[9]")
	public static WebElement Holiday_Remarks02;
	
	@FindBy (xpath = "(//button[text()='Remove'])[2]")
	public static WebElement Remove_Button02;
	
	@FindBy (xpath = "(//button[text()=' Save '])[1]")
	public static WebElement SaveButton;
	
	@FindBy (xpath ="//button[text()='Ok']")
	public static WebElement SaveOk;
	
	@FindBy (xpath = "//*[@id=\"gridContainer\"]/div/div[6]/div[2]/table/tbody/tr[1]/td[1]/a[3]")
	public static WebElement DeleteButton;
	
	@FindBy (xpath ="//h2[text()='Are you sure?']")
	public static WebElement popupMessage01;
	
	@FindBy (xpath ="//div[text()=\"You won't be able to revert this!\"]")
	public static WebElement popupMessage02;
	
	@FindBy (xpath = "//button[text()='Yes, delete!']")
	public static WebElement deleteConfirmation;
	
	@FindBy(xpath = "//button[text()='Ok']")
	public static WebElement  FinalOKbutton;
	
	//Update page
	
	@FindBy (xpath = "//input[@placeholder='Search...']")
	public static WebElement SearchDetail;
	
}
