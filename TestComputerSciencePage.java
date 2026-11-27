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

public class TestComputerSciencePage {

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
	
	public void testSearchCS() {	
		
		mainPage.sendKeys2SearchBox("Computer Science");
		
		WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]"));
		
		assertTrue(csHyperLink.isDisplayed());
		
		
		ComputerSciencePage csThroughDeptPage = new ComputerSciencePage(driver);
		
		
		Actions actions = new Actions(driver);
		actions.moveToElement(csHyperLink).perform();
		csHyperLink.click();
		
		
		assertTrue(csThroughDeptPage.getAccreditationLink().isDisplayed());
		assertTrue(csThroughDeptPage.getFacultyLink().isDisplayed());
		assertTrue(csThroughDeptPage.getApplyHereLink().isDisplayed());
		assertTrue(csThroughDeptPage.getVisitUsLink().isDisplayed());
		
		mainPage.hoverOverVisitUs();
		mainPage.clickVisitUs();

		
		assertTrue(csThroughDeptPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(csThroughDeptPage.getScheduleACampusTourLink().isDisplayed());
		assertTrue(csThroughDeptPage.getVirtualTourLink().isDisplayed());
		
		String visitUs = driver.getTitle();
		assertTrue(visitUs.contains("Visit Us"));
	}
	
	
	@Test 
	public void testCSThroughDeptSearch() {
		mainPage.hoverOverAcademics();
		mainPage.clickAcademics();
		ComputerSciencePage csThroughDeptPage = new ComputerSciencePage(driver);
		
		assertTrue(csThroughDeptPage.getUndergradProgramsLink().isDisplayed());
		assertTrue(csThroughDeptPage.getGraduateProgramsLink().isDisplayed());
		assertTrue(csThroughDeptPage.getDoctorateProgramLink().isDisplayed());
		assertTrue(csThroughDeptPage.getOnlineProgramsLink().isDisplayed());
		
		mainPage.hoverOverCSBS();
		mainPage.clickCSLearnMore();
		
		assertTrue(csThroughDeptPage.getAccreditationLink().isDisplayed());
		assertTrue(csThroughDeptPage.getFacultyLink().isDisplayed());
		assertTrue(csThroughDeptPage.getApplyHereLink().isDisplayed());
		assertTrue(csThroughDeptPage.getVisitUsLink().isDisplayed());
		
		mainPage.hoverOverVisitUs();
		mainPage.clickVisitUs();
		
		assertTrue(csThroughDeptPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(csThroughDeptPage.getScheduleACampusTourLink().isDisplayed());
		assertTrue(csThroughDeptPage.getVirtualTourLink().isDisplayed());
		
		String visitUs = driver.getTitle();
		assertTrue(visitUs.contains("Visit Us"));
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	
	@AfterClass
	public void tearDownClass() {
		System.out.println("All Computer Science tests completed.");
	}
	
	
}
