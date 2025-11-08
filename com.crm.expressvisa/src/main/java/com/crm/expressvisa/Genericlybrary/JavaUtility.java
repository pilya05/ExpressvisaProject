package com.crm.expressvisa.Genericlybrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class JavaUtility {
public static String DateandTime(String pattern) {
	Calendar c=Calendar.getInstance();
    java.util.Date d = c.getTime();
SimpleDateFormat sdf=new SimpleDateFormat(pattern);
String value = sdf.format(d);
return value;
}
}
