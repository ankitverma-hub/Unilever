package objectRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Unilever.GenericLibrary.FileUtils;
import com.crm.Unilever.GenericLibrary.SeleniumUtility;

public class OrganizationPage {
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name="accountname")
	private WebElement orgnametf;
	
	@FindBy(name = "website")
	private WebElement wesidetf;
	
	@FindBy(name = "tickersymbol")
	private WebElement ticketsytf;
	
	@FindBy(xpath = "//img[@alt='Select']")
	private WebElement memberoftf;
	
	@FindBy(id = "employees")
	private WebElement emptf;
	
	@FindBy(id = "email2")
	private WebElement otheremailtf;
	
	@FindBy(name = "industry")
	private WebElement industrydd;
	
	@FindBy(name = "accounttype")
	private WebElement typedd;
	
	@FindBy(name = "emailoptout")
	private WebElement emailcheckbox;
	
	@FindBy(xpath = "//input[@value='U']")
	private WebElement userbtn;
	
	@FindBy(xpath = "//input[@value='T']")
	private WebElement groupbtn;
	
	@FindBy(name = "assigned_user_id")
	private WebElement assigneddd;
	
	@FindBy(id = "phone")
	private WebElement phonetf;
	
	@FindBy(id = "email1")
	private WebElement emailtf;
	
	@FindBy(id = "ownership")
	private WebElement owenershiptf;
	
	@FindBy(name = "rating")
	private WebElement ratingdd;
	
	@FindBy(name = "notify_owner")
	private WebElement ownercheckbox;
	
	@FindBy(name = "bill_street")
	private WebElement addresstf;
	
	@FindBy(name = "ship_street")
	private WebElement shippadress;
	
	public WebElement getShippadress() {
		return shippadress;
	}

	@FindBy(xpath = "//input[@class='crmbutton small save']")
	private WebElement savebtn;
	
	@FindBy(xpath = "//input[@class='crmbutton small cancel']")
	private WebElement cancelbtn;
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	
	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgnametf() {
		return orgnametf;
	}

	public WebElement getWesidetf() {
		return wesidetf;
	}

	public WebElement getTicketsytf() {
		return ticketsytf;
	}

	public WebElement getMemberoftf() {
		return memberoftf;
	}

	public WebElement getEmptf() {
		return emptf;
	}

	public WebElement getOtheremailtf() {
		return otheremailtf;
	}

	public WebElement getIndustrydd() {
		return industrydd;
	}

	public WebElement getTypedd() {
		return typedd;
	}

	public WebElement getEmailcheckbox() {
		return emailcheckbox;
	}

	public WebElement getUserbtn() {
		return userbtn;
	}

	public WebElement getGroupbtn() {
		return groupbtn;
	}

	public WebElement getAssigneddd() {
		return assigneddd;
	}

	public WebElement getPhonetf() {
		return phonetf;
	}

	public WebElement getEmailtf() {
		return emailtf;
	}

	public WebElement getOwenershiptf() {
		return owenershiptf;
	}

	public WebElement getRatingdd() {
		return ratingdd;
	}

	public WebElement getOwnercheckbox() {
		return ownercheckbox;
	}

	public WebElement getAddresstf() {
		return addresstf;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
	public void createOrg(WebDriver driver ,String orgname,String web,String biladdress) throws EncryptedDocumentException, IOException {
		OrganizationPage op = new OrganizationPage(driver);
		op.getPlusicon().click();
		op.getOrgnametf().sendKeys(orgname);
		op.getWesidetf().sendKeys(web);
		WebElement industry = op.getIndustrydd();
		SeleniumUtility s = new SeleniumUtility();
		FileUtils f = new FileUtils();
		String  industryname= f.readDataFromExcel("Orgdata", 1, 5);
		s.selectByVisibleText(industry, industryname);
		op.getAddresstf().sendKeys(biladdress);
		op.getSavebtn().click();
	}
	
}
