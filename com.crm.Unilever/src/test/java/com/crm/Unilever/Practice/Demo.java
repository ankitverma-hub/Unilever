package com.crm.Unilever.Practice;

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
public class Demo  {
	@Test
	public void create() throws EncryptedDocumentException, IOException {
	FileUtils f=new FileUtils();
	String data = f.readDataFromExcel("orgdata", 1, 1);
		System.out.println(data);
	}
}
