/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package convertors;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mdi-3
 */
public class DateConvertor {

	/*
	 * Returns sql date format having current date and time
	 */
	public static String currentDateToSql() {
		Calendar cc = Calendar.getInstance();
		Date dt = cc.getTime();
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		return simpleDateFormat.format(dt);
	}

	/*
	 * Returns sql date format having date and time
	 */
	public static String dateToSql(Date dt) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		return simpleDateFormat.format(dt);
	}

	/*
	 * Convert date to Indian date format
	 */
	public static String sqlToIndianDate(Date timestamp) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy H:mm:ss");
		return simpleDateFormat.format(timestamp);
	}

	/*
	 * Convert date to Indian date format for Display as clock
	 */
	public static String javaDateToIndianDate(Date timestamp) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yy hh:mm:ss a");
		return simpleDateFormat.format(timestamp);
	}

	/*
	 * Convert String date to Indian date format(string)
	 */
	public static String stringToIndianDate(String date) {
		Date pDate = new Date();
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			pDate = simpleDateFormat.parse(date);
		} catch (ParseException ex) {
			Logger.getLogger(DateConvertor.class.getName()).log(Level.SEVERE, null, ex);
		}
		return sqlToIndianDate(pDate);
	}

	/*
	 * Convert String date Indian to date format
	 */
	public static Date stringIndianDateToDate(String date) {
		Date pDate = new Date();
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
			pDate = simpleDateFormat.parse(date);

		} catch (ParseException ex) {
			Logger.getLogger(DateConvertor.class.getName()).log(Level.SEVERE, null, ex);
		}
		return pDate;
	}

	/*
	 * calculate working hours two parametrs are passed, first is toTime and second
	 * is fromTime returns array of int first for hour, second for minutes
	 */
	public static int[] calulateWorkingHours_BetweenDates(Date fromTime, Date toTime) {
		int[] diff = new int[2];
		Calendar cFrom = Calendar.getInstance(), cTo = Calendar.getInstance();
		cFrom.setTime(fromTime);
		cTo.setTime(toTime);

		long difff = cTo.getTimeInMillis() - cFrom.getTimeInMillis();
		long seco = difff / 1000 % 60;
		long diffMinutes = difff / (60 * 1000) % 60;
		long diffHours = difff / (60 * 60 * 1000) % 24;
		long diffDays = difff / (24 * 60 * 60 * 1000);

		diff[0] = (int) diffHours;
		diff[1] = (int) diffMinutes;
		return diff;
	}

	/*
	 * calculate working hours two parametrs are passed, first is toTime and second
	 * is fromTime returns array of int first for day, second for hour, third for
	 * minutes
	 */
	public static int[] calulateHoursAndDays_BetweenDates(Date fromTime, Date toTime) {
		int[] diff = new int[3];
		Calendar cFrom = Calendar.getInstance(), cTo = Calendar.getInstance();
		cFrom.setTime(fromTime);
		cTo.setTime(toTime);
		long difff = cTo.getTimeInMillis() - cFrom.getTimeInMillis();
		long seco = difff / 1000 % 60;
		long diffMinutes = difff / (60 * 1000) % 60;
		long diffHours = difff / (60 * 60 * 1000) % 24;
		long diffDays = difff / (24 * 60 * 60 * 1000);
		diff[0] = (int) diffDays;
		diff[1] = (int) diffHours;
		diff[2] = (int) diffMinutes;
		return diff;
	}

	/*
	 * Returns sql date format having current date and selected time
	 */
	public static Date spinnerTimetoSqlDate(String timeSelected) {
		SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy");
		Date dt = new Date();
		try {
			dt = sdf.parse(timeSelected);
		} catch (ParseException ex) {
			Logger.getLogger(DateConvertor.class.getName()).log(Level.SEVERE, null, ex);
		}
		sdf = new SimpleDateFormat("H:mm:ss");
		String selectedTime = sdf.format(dt);

		Calendar cd = Calendar.getInstance();
		Date curDate = new Date();
		curDate = cd.getTime();

		sdf = new SimpleDateFormat("yyyy-MM-dd");
		String currentDate = sdf.format(curDate);

		sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date result = new Date();
		try {
			result = sdf.parse(currentDate + " " + selectedTime);
		} catch (ParseException ex) {
			Logger.getLogger(DateConvertor.class.getName()).log(Level.SEVERE, null, ex);
		}
		return result;
	}

	/*
	 * Returns sql date format having date and selected time
	 */
	public static Date spinnerTimetoDate(String timeSelected) {
		SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy");
		Date dt = new Date();
		try {
			dt = sdf.parse(timeSelected);
		} catch (ParseException ex) {
			Logger.getLogger(DateConvertor.class.getName()).log(Level.SEVERE, null, ex);
		}
		return dt;
	}

	/*
	 * Returns sql date format having date and current time
	 */
	public static String dateChooserDatetoSqlDate(Date dateSelected) {
		SimpleDateFormat sdf;
		sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return sdf.format(dateSelected);
	}

	public static String dateChooserForFile(Date dateSelected) {
		SimpleDateFormat sdf;
		sdf = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
		return sdf.format(dateSelected);
	}
}
