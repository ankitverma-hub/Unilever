package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Unilever.GenericLibrary.SeleniumUtility;

public class Homepage {
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement logoutimg;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Organizations")
	private WebElement organizationEle;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactsEle;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opportunitiesEle;
	
	@FindBy(linkText = "Products")
	private WebElement productEle;
	
	@FindBy(linkText = "Documents")
	private WebElement documentEle;
	
	@FindBy(linkText = "Email")
	private WebElement emailEle;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement troubleTicketEle;
	
	public  Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getProductEle() {
		return productEle;
	}


	public WebElement getDocumentEle() {
		return documentEle;
	}


	public WebElement getEmailEle() {
		return emailEle;
	}


	public WebElement getTroubleTicketEle() {
		return troubleTicketEle;
	}

	
	public WebElement getOrganizationEle() {
		return organizationEle;
	}


	public WebElement getContactsEle() {
		return contactsEle;
	}


	public WebElement getOpportunitiesEle() {
		return opportunitiesEle;
	}


	public WebElement getLogoutimg() {
		return logoutimg;
	}
	public WebElement getSignout() {
		return signout;
	}
	//BusinessLogic
	public void logout(WebDriver driver) {
		SeleniumUtility sutil = new SeleniumUtility();
		Homepage hp = new Homepage(driver);
		WebElement element=hp.getLogoutimg();
		sutil.mouseHover(driver,element);
		hp.getSignout();
	}
}
