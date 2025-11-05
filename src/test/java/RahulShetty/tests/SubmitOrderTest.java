package RahulShetty.tests;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulShetty.TestComponents.BaseTest;
import RahulShetty.pageobjects.CartPage;
import RahulShetty.pageobjects.CheckoutPage;
import RahulShetty.pageobjects.ConformationPage;
import RahulShetty.pageobjects.LandingPage;
import RahulShetty.pageobjects.OrderPage;
import RahulShetty.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.sdk.metrics.internal.state.ObjectPool;

public class SubmitOrderTest extends BaseTest{
	String productname="ZARA COAT 3";
	@Test(dataProvider="getData",groups={"Purchase"})
	public void submitorder(HashMap<String,String> input) throws IOException, InterruptedException

	 {
		// TODO Auto-generated method stub
		ProductCatalogue productcatalogue=landingpage.loginApplication(input.get("email"),input.get("password"));
		List<WebElement> products=productcatalogue.getProductList();
		productcatalogue.addProductToCart(input.get("productname"));
		CartPage cartpage=productcatalogue.goToCartPage();
		Boolean match=cartpage.verifyProductDisplay(input.get("productname"));
		Assert.assertTrue(match);
		CheckoutPage checkoutpage=cartpage.goToCheckOut();
		checkoutpage.selectCountry("india");
		ConformationPage conformationpage=checkoutpage.submitOrder();
		String confirMessage=conformationpage.getConformationMsg();
		Assert.assertTrue(confirMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		}
	@Test(dependsOnMethods= {"submitorder"})
	public void orderHistoryTest() {
		ProductCatalogue productcatalogue=landingpage.loginApplication("sowmyareddy933@gmail.com", "Sowmya@123");
		OrderPage orderspage=productcatalogue.goToOrderPage();
		Assert.assertTrue(orderspage.verifyOrderDisplay(productname));
	}
	
	//Extent Reports
	@DataProvider
		public Object[][] getData() throws IOException {
		List<HashMap<String,String>> data=getJsondataToMap(System.getProperty("user.dir")+"//src//test//java//RahulShetty//data//PurchaseOrder.json");
	    return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	//@DataProvider
	//public Object[][] getData() {
		//return new Object[][] {{"sowmyareddy933@gmail.com", "Sowmya@123","ZARA COAT 3"},{"sowmyareddy933@gmail.com", "Sowmya@123","ADIDAS ORIGINAL"}};
	//}
	//HashMap<String,String> map=new HashMap<String,String>();
    //map.put("email","sowmyareddy933@gmail.com");
    //map.put("password","Sowmya@123");
    //map.put("productname","ZARA COAT 3");
    //HashMap<String,String> map1=new HashMap<String,String>();
    //map1.put("email","sowmyareddy933@gmail.com");
    //map1.put("password","Sowmya@123");
    //map1.put("productname","ADIDAS ORIGINAL");

}
