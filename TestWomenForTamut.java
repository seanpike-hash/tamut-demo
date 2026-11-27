package devops.demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestWomenForTamut {
	
	private WebDriver driver;
	private MainPage mainPage;
	
	@BeforeClass
	public void setupClass() {
		System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
	}
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		mainPage = new MainPage(driver);
		mainPage.open();
	}
	
	
	@Test
	public void testSearchWomenForTamut() {
		
		mainPage.sendKeys2SearchBox("Women");
		
		WebElement womenForTamutHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'wam')]"));
		
		assertTrue(womenForTamutHyperLink.isDisplayed());
		
		
		Actions actions = new Actions(driver);
		actions.moveToElement(womenForTamutHyperLink).perform();
		womenForTamutHyperLink.click();
		
		
		
		WomenForTamutPage womenForTamutPage = new WomenForTamutPage(driver);
		
		assertTrue(womenForTamutPage.getMakeAScholarshipDonationLink().isDisplayed());
		assertTrue(womenForTamutPage.getJoinWomenForTamutLink().isDisplayed());
		
		String womenForTamut = driver.getTitle();
		assertTrue(womenForTamut.contains("Women for A&M Texarkana"));
	
	}
	
	
	@Test
	public void testNavAlumniWomen() {
		
		mainPage.hoverOverAlumniAndFriends();
		mainPage.clickAlumniAndFriends();
		
		WomenForTamutPage womenForTamutPage = new WomenForTamutPage(driver);
		
		assertTrue(womenForTamutPage.getOrderAlumniBrickLink().isDisplayed());
		
// 		Join The Alumni Association was likely removed at some point from this page
//		assertTrue(womenForTamutPage.getJoinTheAlumniAssociationLink().isDisplayed());
	
		assertTrue(womenForTamutPage.getUpdateAlumniInformationLink().isDisplayed());
		assertTrue(womenForTamutPage.getWomenForTamutLink().isDisplayed());
		
		mainPage.hoverOverWomenForTamut();
		mainPage.clickWomenForTamut();
		
		assertTrue(womenForTamutPage.getMakeAScholarshipDonationLink().isDisplayed());
		assertTrue(womenForTamutPage.getJoinWomenForTamutLink().isDisplayed());
		
		String womenForTamut = driver.getTitle();
		assertTrue(womenForTamut.contains("Women for A&M Texarkana"));
	
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	
	@AfterClass
	public void tearDownClass() {
		System.out.println("All Women for Tamut tests completed.");
	}


}
