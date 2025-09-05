package com.crm.UnileverOrganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Unilever.GenericLibrary.BaseClass;
import com.crm.Unilever.GenericLibrary.FileUtils;
import com.crm.Unilever.GenericLibrary.ListenersImplimentations;

import objectRepository.Homepage;
import objectRepository.OrganizationPage;
@Listeners(ListenersImplimentations.class)
public class CreateOrganization extends BaseClass {
	
	FileUtils f = new FileUtils();
	@Test
	public void createOrg() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getOrganizationEle().click();
		OrganizationPage op = new OrganizationPage(driver);
		String orgname = f.readDataFromExcel("OrgData", 1, 0);
		String website = f.readDataFromExcel("OrgData", 1, 1);
		String biladress = f.readDataFromExcel("OrgData", 1, 11);
		op.createOrg(driver, orgname, website, biladress);
	}
}
