package devops.demo.tamut_demo;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {
	
	private WebDriver driver; 
	private final String URL = "https://tamut.edu";
	
	@FindBy(id = "searchBox")
	private WebElement searchBox;
	
	@FindBy(xpath = "//a[@title = 'About TAMUT']")
	private WebElement aboutMenu;
	
	@FindBy(linkText = "Visit Us")
	private WebElement visitUsItem;
	
	@FindBy(xpath = "//a[@title = 'Academics Programs']")
	private WebElement academicsMenu;
	
	@FindBy(linkText = "Academics")
	private WebElement academicsItem;
	
	@FindBy(xpath = "//a[@href = 'computer-science/index.html']")
	private WebElement csBSItem;
	
	@FindBy(xpath = "//a[@title = 'Alumni & Friends Information']")
	private WebElement alumniAndFriendsMenu;
	
	@FindBy(linkText = "Alumni & Friends")
	private WebElement alumniAndFriendsItem;
	
	@FindBy(xpath = "//a[@href = 'wam/index.html']")
	private WebElement womenForTamutItem;
	
	public MainPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void open() {
		driver.get(URL);
	}
	
	public void sendKeys2SearchBox(String searchInput) {
		searchBox.sendKeys(searchInput + Keys.ENTER);
	}
	
	public void hoverOverAbout() {
		Actions actions = new Actions(driver);
		actions.moveToElement(aboutMenu).perform();
	}
	
	public void clickVisitUs() {
		visitUsItem.click();
	}
	
	public void hoverOverAcademics() {
		Actions actions = new Actions(driver);
		actions.moveToElement(academicsMenu).perform();
	}
	
	public void clickAcademics() {
		academicsItem.click();
	}
	
	public void hoverOverCSBS() {
		Actions actions = new Actions(driver);
		actions.moveToElement(csBSItem).perform();
	}
	
	public void clickCSLearnMore() {
		csBSItem.click();
	}
	
	public void hoverOverVisitUs() {
		Actions actions = new Actions(driver);
		actions.moveToElement(visitUsItem).perform();
	}
	
	public void hoverOverAlumniAndFriends() {
		Actions actions = new Actions(driver);
		actions.moveToElement(alumniAndFriendsMenu).perform();
	}
	
	public void clickAlumniAndFriends() {
		alumniAndFriendsItem.click();
	}
	
	public void hoverOverWomenForTamut() {
		Actions actions = new Actions(driver);
		actions.moveToElement(womenForTamutItem).perform();
	}
	
	public void clickWomenForTamut() {
		womenForTamutItem.click();
	}
	
	public void quit() {
		driver.quit();
	}

}
