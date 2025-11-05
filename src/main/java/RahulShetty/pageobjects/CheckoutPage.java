package RahulShetty.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RahulShetty.AbstractComponenets.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		//intialize
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Actions a=new Actions(driver);
	//a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
	//Thread.sleep(1000);
	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	//driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	//WebElement placeOrderButton = driver.findElement(By.cssSelector(".action__submit"));
	@FindBy(css=".action__submit")
	WebElement submit;
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
	By result=By.cssSelector(".ta-results");
	public void selectCountry(String countryName) {
		Actions a=new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(result);
		selectCountry.click();
	}
	public ConformationPage submitOrder() {
		//submit.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        // Wait until clickable
	        wait.until(ExpectedConditions.elementToBeClickable(submit));
	        // Scroll into view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
	        // Try normal click
	        submit.click();
	    } catch (Exception e) {
	        // Fallback: JS click if intercepted
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
	    }
		//ConformationPage conformationpage=new ConformationPage(driver);
		return new ConformationPage(driver);
	}
}
