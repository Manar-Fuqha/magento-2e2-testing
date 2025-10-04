package main;

import pageObjects.Actions;
import pageObjects.Assertions;

import org.testng.annotations.*;
public class buyAProduct {

	Actions action = new Actions();
	Assertions assertions = new Assertions();
	String fname="Manar", lname="Fuqha" , address="Tulkarem" , city="Tulkarem" , code="12345" ;
	String phone="0123456789" , country ="Palestinian Territories";
	@BeforeSuite
	public void setup() {
		action.openMagento();
		action.maximizeWindow();
	}
	
	@Test
	public void buyProduct() throws InterruptedException {
		action.searchForProduct("Shirt");
		action.clickOnRandomProduct();
		Thread.sleep(2000);
		assertions.ckeckIfCounterCartIsHidden();
		action.selectSizeOptionForShirt("M");
		action.selectColorOption(1);
		action.clickOnAddToCartButton();
		Thread.sleep(3000);
		assertions.checkIfCounterNumberContains("1");
		action.clickOnShoppingCartIcon();
		Thread.sleep(2000);
		action.clickOnProceedToCheckoutButton();
		Thread.sleep(2000);
		action.typeEmialInCheckoutPage("manarFuqha");
		Thread.sleep(1500);
		action.typeFirstNameField(fname);
		action.typeLastNameField(lname);
		action.typeInStreetAddressField(address);
		action.typeInCityField(city);
		action.typeInPostalCodeField(code);
		action.selectCountry(country);
		action.typeInPhoneNumberField(phone);
		action.selectShippingMethod();
		Thread.sleep(1000);
		action.clickOnNextButton();
		Thread.sleep(4000);
		assertions.checkPaymentDetails(fname+" "+lname, address, city, code, country , phone);
		action.clickOnPlaceOrderButton();
		Thread.sleep(3000);
		action.printOrderNumber();
		
		
	}
	
	
	@AfterSuite
	public void myAfterTest() throws InterruptedException {
		Thread.sleep(3000);
		action.closeBrowser();
	}
	
	
}
