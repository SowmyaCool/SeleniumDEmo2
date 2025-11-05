package RahulShetty.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import RahulShetty.TestComponents.BaseTest;
import RahulShetty.pageobjects.CartPage;
import RahulShetty.pageobjects.CheckoutPage;
import RahulShetty.pageobjects.ConformationPage;
import RahulShetty.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{
	@Test(groups= {"ErrorHandling"} )
	public void LoginErrorValidation() throws IOException

	 {
		// TODO Auto-generated method stub
		String productname="ZARA COAT 3";
		landingpage.loginApplication("sowmyareddy933@gmail.com","Sowma@123");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		
		
		}
	@Test
	public void productErrorValidation() throws IOException, InterruptedException

	 {
		// TODO Auto-generated method stub
		String productname="ZARA COAT 3";
		ProductCatalogue productcatalogue=landingpage.loginApplication("sowmyareddy933@gmail.com", "Sowmya@123");
		List<WebElement> products=productcatalogue.getProductList();
		productcatalogue.addProductToCart(productname);
		CartPage cartpage=productcatalogue.goToCartPage();
		Boolean match=cartpage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		}

}
