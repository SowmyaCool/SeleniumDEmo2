package RahulShetty.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import RahulShetty.AbstractComponenets.AbstractComponent;

public class CartPage extends  AbstractComponent {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		//intialize
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//List<WebElement> cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
	//Boolean match=cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productname));
	//Assert.assertTrue(match);
	//driver.findElement(By.cssSelector(".totalRow button")).click();
	//PageFactory
	@FindBy(css=".cartSection h3")
	private List<WebElement> cartProducts;
	@FindBy(css=".totalRow button")
	WebElement checkOutEle;
	
	
	
	
	public Boolean verifyProductDisplay(String productName) {
		Boolean match=cartProducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	public CheckoutPage goToCheckOut() {
		checkOutEle.click();
		//CheckoutPage checkoutpage=new CheckoutPage(driver);
		return new CheckoutPage(driver);
		
	}
	
}
