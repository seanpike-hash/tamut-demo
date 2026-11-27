package devops.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputerSciencePage {

	WebDriver driver;
	
	@FindBy(linkText = "Undergraduate Programs")
	private WebElement undergradProgramsLink;
	
	@FindBy(linkText = "Graduate Programs")
	private WebElement graduateProgramsLink;
	
	@FindBy(linkText = "Doctorate Program")
	private WebElement doctorateProgramLink;
	
	@FindBy(linkText = "Online Programs")
	private WebElement onlineProgramsLink;
	
	@FindBy(linkText = "Accreditation")
	private WebElement accreditationLink;
	
	@FindBy(linkText = "Faculty")
	private WebElement facultyLink;
	
	@FindBy(linkText = "Apply to A&M Texarkana Today")
	private WebElement applyHereLink;
	
	@FindBy(linkText = "Visit Us")
	private WebElement visitUsLink;
	
	@FindBy(linkText = "Upcoming Events")
	private WebElement upcomingEventsLink;
	
	@FindBy(linkText = "Schedule a Campus Tour")
	private WebElement scheduleACampusTourLink;
	
	@FindBy(linkText = "Virtual Tour")
	private WebElement virtualTourLink;
	
	public ComputerSciencePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getUndergradProgramsLink() {
		return undergradProgramsLink;
	}
	
	public WebElement getGraduateProgramsLink() {
		return graduateProgramsLink;
	}
	
	public WebElement getDoctorateProgramLink() {
		return doctorateProgramLink;
	}
	
	public WebElement getOnlineProgramsLink() {
		return onlineProgramsLink;
	}
	
	public WebElement getAccreditationLink() {
		return accreditationLink;
	}
	
	public WebElement getFacultyLink() {
		return facultyLink;
	}
	
	public WebElement getApplyHereLink() {
		return applyHereLink;
	}
	
	public WebElement getVisitUsLink() {
		return visitUsLink;
	}
	
	public WebElement getUpcomingEventsLink() {
		return upcomingEventsLink;
	}
	
	public WebElement getScheduleACampusTourLink() {
		return scheduleACampusTourLink;
	}
	
	public WebElement getVirtualTourLink() {
		return virtualTourLink;
	}
}
