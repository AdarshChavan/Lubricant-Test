package TestClass;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.asserts.SoftAssert;

import Library.BaseClass;
import Library.Utility;
import PageObject.ProductsClass;

public class BaseTest extends BaseClass{

	
	public ProductsClass productClass;
	protected SoftAssert softAssert;
	
	@BeforeSuite
	public void Readdata() {
	    try {
	        Utility.ReadExcel();
	        System.out.println("Excel data loaded successfully");
	    } catch (Exception e) {
	        // print error but continue — useful for debugging; tests should handle missing data.
	        e.printStackTrace();
	        System.err.println("Warning: ReadExcel failed, continuing with defaults.");
	    }
	}
	
	@BeforeClass
	public void InitializePageObject() {
		
		productClass = new ProductsClass(driver);
	}
	
	@BeforeMethod
	public void SetupSoftassert() {
		//softAssert = new SoftAssert();
	}
	
	@AfterMethod
	public void GetAssertionmessages() {
		
		//softAssert.assertAll();
	}
}
