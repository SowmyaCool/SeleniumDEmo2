package RahulShetty.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import RahulShetty.AbstractComponenets.AbstractComponent;

public class ConformationPage extends  AbstractComponent{
	WebDriver driver;

	public ConformationPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		//intialize
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//String conformationmsg=driver.findElement(By.cssSelector(".hero-primary")).getText();
	//Assert.assertTrue(conformationmsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	@FindBy(css=".hero-primary")
	WebElement conformationMessage;
	public String getConformationMsg() {
		return conformationMessage.getText();
	}
}
