 package Payroll_CommonFuntion;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.github.dockerjava.api.model.Config;

import Payroll_Master_Locators.holiday_Master_Locator;

public class commonFuntion {
	public static WebDriver driver; 
	public static Properties properties;
	public static FileInputStream stream;
	public static WebDriverWait wait;
	
	@BeforeTest
	
	public void main() throws IOException, Exception {
		stream= new FileInputStream("config.properties");
		properties= new Properties();
		properties.load(stream);
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		String URL= properties.getProperty("url");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to(URL);
		PageFactory.initElements(driver,holiday_Master_Locator.class);//to call the Class of the locator
		wait= new WebDriverWait(driver,Duration.ofSeconds(15));

		
		holiday_Master_Locator.username.click();
		holiday_Master_Locator.username.sendKeys(properties.getProperty("Login_UserName"));
		Thread.sleep(2000);
		
		holiday_Master_Locator.password.click();
		holiday_Master_Locator.password.sendKeys(properties.getProperty("Login_Password"));
		Thread.sleep(2000);
		
		holiday_Master_Locator.branch.click();
		Thread.sleep(3000);
		holiday_Master_Locator.branch.clear();
		Thread.sleep(4000);
		
		holiday_Master_Locator.branch.sendKeys(properties.getProperty("Login_Branch"));
		Thread.sleep(2000);
		holiday_Master_Locator.branch.sendKeys(Keys.ENTER);
		
		holiday_Master_Locator.year.click();
		holiday_Master_Locator.year.sendKeys(properties.getProperty("Login_Year"));
		holiday_Master_Locator.year.sendKeys(Keys.TAB);
		Thread.sleep(2000);
		
		holiday_Master_Locator.SignIn.click(); 		
		Thread.sleep(10000);
	}
	@AfterTest 
	public void close() {
		driver.close();
	}
	
	public static WebElement waitForVisiblity(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));	
	}
	
	public static WebElement waitForClick(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	

}
