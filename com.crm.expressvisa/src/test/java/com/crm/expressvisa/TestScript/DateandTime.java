package com.crm.expressvisa.TestScript;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DateandTime {
public static String main(String[] args) {
	Calendar c=Calendar.getInstance();
	      java.util.Date d = c.getTime();
	System.out.println(d);
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy  hh-mm-ss");
	String value = sdf.format(d);
	return value;
}
}
