package com.crm.Unilever.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandom(int num) {
		Random r = new Random();
		int random = r.nextInt();
		return random;
	}
	
	public String getDate() {
		Calendar cal=Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-YYYY hh:mm:ss");
		String format = sdf.format(d);
		return format;
	}
}
