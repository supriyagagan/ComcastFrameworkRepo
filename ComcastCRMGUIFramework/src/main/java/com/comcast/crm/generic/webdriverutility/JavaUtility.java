package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		Random random= new Random();
		int randomNumber= random.nextInt(5000);
		return randomNumber;
		
	}
	
	public String getSystemDateYYYYDDMM() {  // anybody want to capture the current date no need to pass any argument
		
		Date dateObj= new Date();
		SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
		String date= sdf.format(dateObj);
		return date;
		
	}
	
	public String getRequiredDateYYYYDDMM(int days) {   //anybody want to capture the reuired date we need to pass argument postive for future and negative for previousS
	 SimpleDateFormat sim= new SimpleDateFormat("yyyy-MM-dd"); 
		 
		Calendar cal= sim.getCalendar(); 
		  cal.add(Calendar.DAY_OF_MONTH,days);
		  String requiredDate= sim.format(cal.getTime());
		  return requiredDate;
	}
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	LocalDate start = LocalDate.now();

	String startDate = start.format(formatter);
	String endDate = start.plusDays(30).format(formatter);
}
