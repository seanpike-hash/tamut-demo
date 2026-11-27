package devops.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenForTamutPage {
	
	WebDriver driver;
	
	@FindBy(linkText = "Make a Scholarship Donation")
	private WebElement makeAScholarshipDonationLink;
	
	@FindBy(linkText = "Join Women for A&M")
	private WebElement joinWomenForTamutLink;
	
	@FindBy(linkText = "Order Alumni Brick")
	private WebElement orderAlumniBrickLink;
	
	@FindBy(linkText = "Join the Alumni Association")
	private WebElement joinTheAlumniAssociationLink;
	
	@FindBy(linkText = "Update Alumni Information")
	private WebElement updateAlumniInformationLink;
	
	@FindBy(linkText = "Women for A&M-Texarkana")
	private WebElement womenForTamutLink;
	
	public WomenForTamutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getMakeAScholarshipDonationLink() {
		return makeAScholarshipDonationLink;
	}
	
	public WebElement getJoinWomenForTamutLink() {
		return joinWomenForTamutLink;
	}
	
	public WebElement getOrderAlumniBrickLink() {
		return orderAlumniBrickLink;
	}
	
	public WebElement getJoinTheAlumniAssociationLink() {
		return joinTheAlumniAssociationLink;
	}
	
	public WebElement getUpdateAlumniInformationLink() {
		return updateAlumniInformationLink;
	}
	
	public WebElement getWomenForTamutLink() {
		return womenForTamutLink;
	}


}
