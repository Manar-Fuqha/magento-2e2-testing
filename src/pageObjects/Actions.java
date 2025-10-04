package pageObjects;

import support.parameters;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Random;



public class Actions extends parameters{

	public void openMagento() {
		driver.get("https://magento.softwaretestingboard.com/#google_vignette");
	}
	
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}
	
	public void searchForProduct(String productName) {
		driver.findElement(By.id("search")).sendKeys(productName + Keys.ENTER);
	}
	
	public void clickOnRandomProduct() {
		List<WebElement> products = driver.findElements(By.className("product-item"));
		
		if(!products.isEmpty()) {
			
		
		Random random = new Random();
		int randomIndex = random.nextInt(products.size());
		products.get(randomIndex).click();
		}
		else {
			System.out.println("There is no products");
		}
	
	}
	 
	public void selectSizeOptionForShirt(String size) {
		driver.findElement(By.cssSelector("[option-label='"+size +"']")).click();
	}
	
	public void selectColorOption(int index) {
		 List<WebElement> colors = driver.findElements(By.cssSelector(".swatch-option.color"));
		 colors.get(index).click();  
	}
	
	public void clickOnAddToCartButton() {
		driver.findElement(By.id("product-addtocart-button")).click();
	}
	
	public void clickOnShoppingCartIcon() {
		driver.findElement(By.className("showcart")).click();
	}
	
	public void clickOnProceedToCheckoutButton() {
		driver.findElement(By.id("top-cart-btn-checkout")).click();
	}
	
	public void typeEmialInCheckoutPage(String firstPart) {
		Random random = new Random();
		int actualNum = random.nextInt(1000);
		String email = firstPart + actualNum +"@gmail.com";
		driver.findElement(By.id("customer-email")).sendKeys(email);
	}
	
	public void typeInPasswordFeildInCheckoutPage(String pass) {
		driver.findElement(By.id("customer-password")).sendKeys(pass);
	}
	
	public void typeFirstNameField(String fname) {
		driver.findElement(By.cssSelector("[name='firstname']")).sendKeys(fname);
	}
	
	public void typeLastNameField(String lname) {
		driver.findElement(By.cssSelector("[name='lastname']")).sendKeys(lname);
	}
	
	public void typeInStreetAddressField(String address) {
		driver.findElement(By.cssSelector("[name='street[0]']")).sendKeys(address);
	}
	
	public void typeInCityField(String city) {
		driver.findElement(By.cssSelector("[name='city']")).sendKeys(city);
	}
	
	public void typeInPostalCodeField(String code) {
		driver.findElement(By.cssSelector("[name='postcode']")).sendKeys(code);
	}
	
	public void selectCountry(String country) {
	  WebElement countries = driver.findElement(By.cssSelector("[name='country_id']"));
		Select countriesDropDown = new Select(countries);
		countriesDropDown.selectByVisibleText(country);
	}
	
	public void typeInPhoneNumberField(String phone) {
		driver.findElement(By.cssSelector("[name='telephone']")).sendKeys(phone);
	}
	
	public void clickOnNextButton() {
		driver.findElement(By.className("continue")).click();
	}
	
	public void selectShippingMethod() {
		driver.findElement(By.xpath("//*[@id=\"checkout-shipping-method-load\"]/table/tbody/tr/td[1]/input")).click();
	}
	
	public void clickOnPlaceOrderButton() {
		driver.findElement(By.cssSelector("[title='Place Order']")).click();
	}
	
	public void printOrderNumber() {
		String orderNumber = driver.findElement(By.cssSelector(".checkout-success span")).getText();
		System.out.println(orderNumber);
	}
	
	public void closeBrowser() {
		driver.close();
	} 
	
}
