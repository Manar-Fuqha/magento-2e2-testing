package pageObjects;


import org.openqa.selenium.By;
import org.testng.Assert;
import support.parameters;



public class Assertions extends parameters{
	
	public void ckeckIfCounterCartIsHidden() {
		Assert.assertFalse(driver.findElement(By.className("counter-number")).isDisplayed());
	}
	
	
	public void checkIfCounterNumberContains(String num) {
		Assert.assertEquals(driver.findElement(By.className("counter-number")).getText(), num);
	}

	public void checkPaymentDetails(String name, String address, String city, String code, String country,
			String phone) {
		
		String details = driver.findElement(By.className("billing-address-details")).getText();

		Assert.assertTrue(details.contains(name));
		Assert.assertTrue(details.contains(address));
		Assert.assertTrue(details.contains(city));
		Assert.assertTrue(details.contains(code));
		Assert.assertTrue(details.contains(country));
		Assert.assertEquals( driver.findElement(By.cssSelector(".billing-address-details a")).getText(), phone);
		
	}

	
}
