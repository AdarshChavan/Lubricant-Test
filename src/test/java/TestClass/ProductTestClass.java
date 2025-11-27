package TestClass;

import org.testng.annotations.Test;

import Library.Utility;

public class ProductTestClass extends BaseTest{

	@Test(priority = 1)
	public void ExpandLeftMenu() throws InterruptedException {
		productClass.ClickOnTheLubricantsMenu();
	}
	
	@Test(priority = 2)
	public void OpenProductModule() {
		productClass.ClickOnProductMenu();
	}
	
	@Test(priority = 3)
	public void CreateProduct() {
		productClass.CreateProduct();
	}
	
	@Test(priority = 4)
	public void EnterProductName() throws InterruptedException {
		Thread.sleep(2000);
		productClass.EnterProductName(Utility.getValue("ProductName"));
		//softAssert.assertEquals("", "" , "");
	}
	
	@Test(priority = 5)
	public void SelectMaker() throws InterruptedException {
		Thread.sleep(1000);
		productClass.SelectMaker(Utility.getValue("Maker"));
	}
	
	@Test(priority = 6)
	public void SelectCategory() throws InterruptedException {
		Thread.sleep(1000);
		productClass.SelectCategory(Utility.getValue("Category"));
	}
	
	@Test(priority = 7)
	public void SelectType() {
		productClass.SelectType();
	}
	
	@Test(priority = 8)
	public void SelectGroup() {
		productClass.SelectGroup();
	}
	
	@Test
	public void SelectUnit() {
		productClass.SelectUnit();
	}
	
	@Test
	public void SelectStatus() {
		productClass.SelectStatus();
	}
	
	@Test
	public void ClickOnAddButton() {
		productClass.ClickOnAddProductButton();
	}
}
