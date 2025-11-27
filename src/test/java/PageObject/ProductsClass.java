package PageObject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsClass {

	private static WebDriver driver;
	private WebDriverWait wait;
	private Actions s;

	public ProductsClass(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
		s = new Actions(driver);
	}
	
	@FindBy(xpath = "//span[text()='Lubricants']")
	WebElement Lubricant_LeftMenu;
	
	@FindBy(xpath = "//span[text()='Products']")
	WebElement Product_LeftMenu;

	@FindBy(xpath = "//button[text()='Add Product']")
	WebElement AddProduct_Button;
	
	@FindBy(xpath = "//input[@placeholder='Enter Product Name']")
	WebElement ProductName_InputField;	
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[2]")
	WebElement Maker_Dropdown;
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[3]")
	WebElement Category_Dropdown;
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[4]")
	WebElement Type_Dropdown;
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[5]")
	WebElement Group_Dropdown;
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[6]")
	WebElement Unit_Dropdown;
	
	@FindBy(xpath = "(//div[@class='MuiSelect-select MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input css-238pom'])[7]")
	WebElement Status_Dropdown;
	
	@FindBy(xpath = "//button[text()='Add']")
	WebElement Add_Button;
	
	@FindBy(xpath = "//div[@role='status']")
    WebElement messageBox;
	
	@FindBy(xpath = "(//div[@class='MuiFormControl-root MuiFormControl-fullWidth MuiTextField-root css-1vbfw84'])[1]")
	WebElement MakerDropdownSearch;
	
	public String getDisplayedMessage() {
		wait.until(ExpectedConditions.visibilityOf(messageBox));
		return messageBox.getText().trim();
	}
	
	public void ClickOnTheLubricantsMenu() {
		wait.until(ExpectedConditions.elementToBeClickable(Lubricant_LeftMenu)).click();;
		//Lubricant_LeftMenu.click();
	}

	public void ClickOnProductMenu() {
		wait.until(ExpectedConditions.visibilityOf(Product_LeftMenu));
		Product_LeftMenu.click();
	}
	  
	public void CreateProduct() {
		AddProduct_Button.click();
	}
	
	public void EnterProductName(String productName) {
		ProductName_InputField.sendKeys(productName);
	}
	
	public void SelectMaker(String Maker) throws InterruptedException {
		Maker_Dropdown.click();
		System.out.println(Maker);
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(MakerDropdownSearch));
		wait.until(ExpectedConditions.elementToBeClickable(MakerDropdownSearch));
		MakerDropdownSearch.sendKeys(Maker);
		s.sendKeys(Keys.TAB).perform();;
		
	}
	
	public void SelectCategory(String category) {
		Category_Dropdown.click();
		s.sendKeys(Category_Dropdown, category).sendKeys(Keys.TAB).perform();;
	}
	
	public void SelectType() {
		Type_Dropdown.click();
	}
	
	public void SelectGroup() {
		Group_Dropdown.click();
	}
	
	public void SelectUnit() {
		Unit_Dropdown.click();
	}
	
	public void SelectStatus() {
		Status_Dropdown.click();
	}
	
	public void ClickOnAddProductButton() {
		Add_Button.click();
	}
}
