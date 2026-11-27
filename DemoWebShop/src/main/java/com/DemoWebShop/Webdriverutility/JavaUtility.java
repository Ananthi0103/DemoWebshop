package com.DemoWebShop.Webdriverutility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
 public int getRandomNum() {
	 Random r=new Random();
	 int randValue = r.nextInt(5000);
	 return randValue;
 }
	public String getSysDate() {
		LocalDate date = LocalDate.now();
		String sysdate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		return sysdate;	
	}
	public String getReqDate(int days) {
		LocalDate after30 = LocalDate.now().plusDays(days);
		String reqdate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		return reqdate;	
	}
	
	
}
