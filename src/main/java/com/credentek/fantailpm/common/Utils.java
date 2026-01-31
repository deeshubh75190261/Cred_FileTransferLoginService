package com.credentek.fantailpm.common;

import java.io.File;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class Utils {
	

	public static final Logger log = LoggerFactory.getLogger(Utils.class);

	public static String safeString(Object obj) {

		if (obj != null) {
			return String.valueOf(obj);
		} else {
			return "";
		}

	}

	public static long safeLong(Object obj) {

		if (obj != null) {
			return Long.parseLong(String.valueOf(obj));
		} else {
			return 0;
		}

	}

	public static double safeDouble(Object obj) {

		if (obj != null) {
			return Double.parseDouble(String.valueOf(obj));
		} else {
			return 0;
		}

	}

	public static Date stringToDate(String inpDate, String pattern) {

		Date date1 = null;
		try {
			date1 = new SimpleDateFormat(pattern).parse(inpDate);
		} catch (ParseException e) {
			log.error("ParseException", e);
		} catch (Exception e) {
			log.error("Exception", e);
		} catch (Throwable e) {
			log.error("Throwable", e);
		}
		return date1;
	}

	/*
	 * Function Author : Date : 02-01-2023 Function Name : getJsonData Input :
	 * String Output : JSON object Definition : convert I/P String to JSon Object.
	 */
	public static JSONObject getJsonData(String Rawdata) {
		JSONObject jsonObject = null;
		try {
			jsonObject = new JSONObject(Rawdata);
		} catch (JSONException err) {
			log.error("Error", err);
		}
		return jsonObject;

	}

	/*
	 * Function Author : Date : 02-01-2023 Function Name : getJsonData Input :
	 * String Output : JSON object Definition : convert I/P String to JSon Object.
	 */
	public static long genreteUniqueNo() {
		/* Generate random number */
		Random randomobj = new Random();
		long seed = System.nanoTime();
		randomobj.setSeed(seed);
		long uniqueRef = Math.abs(randomobj.nextLong());
		log.info("Unique No Generated : " + uniqueRef);
		return uniqueRef;
	}

	/*
	 * Function Author : Date : 02-01-2023 Function Name : calculateAge Input :
	 * LocalDat,LocalDate Output : int age Definition : calculate age based on DOB.
	 */
	public static int calculateAge(LocalDate birthDate, LocalDate currentDate) {
		log.info("In calculateAge For DOB : " + birthDate);
		try {
			if ((birthDate != null) && (currentDate != null)) {
				return Period.between(birthDate, currentDate).getYears();
			} else {
				return 0;
			}
		} catch (Exception e) {
			log.error("Error", e);
		}
		return 0;
	}

	/*
	 * Function Author : Date : 02-01-2023 Function Name : calculateDistance Input :
	 * lat,log,lat1,log1 Output : km Definition : calculate Distance In KM.
	 */
	public static double distance(double lat1, double lat2, double lon1, double lon2) {
		log.info("In calculate distance");
		double distance = 0;

		try {
			distance = 0;
			final int R = 6371; // Radius of the earth

			double latDistance = Math.toRadians(lat2 - lat1);
			double lonDistance = Math.toRadians(lon2 - lon1);

			double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2) + Math.cos(Math.toRadians(lat1))
					* Math.cos(Math.toRadians(lat2)) * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
			double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
			distance = R * c;

		} catch (Exception e) {
			log.error("Error", e);
		}
		log.info("Exit From calculate distance Distance : " + distance);
		return distance;
	}

	public static Date toDate(String strDate, String format) {

		Date date = null;
		if (strDate.equals(""))
			return date;

		try {
			DateFormat formatter = new SimpleDateFormat(format);
			date = (Date) formatter.parse(strDate);
		} catch (ParseException pe) {
			log.error("Error", pe);
		}
		return date;
	}

	public static long getDiffDays(String date1Str, String date2Str, String p_format) {
		int difference = 0;
		String inputFormat = p_format;

		SimpleDateFormat sdf;
		Date date1 = null;
		Date date2 = null;

		if (!inputFormat.trim().equals("")) {
			sdf = new SimpleDateFormat(inputFormat);
		} else {
			return -999;
		}
		if (date1Str != null && !date1Str.trim().equals("")) {
			try {
				date1 = sdf.parse(date1Str);
			} catch (Exception e) {
				log.error("Error", e);
			}
		} else {
			return -999;
		}
		if (date2Str != null && !date2Str.trim().equals("")) {

			try {
				date2 = sdf.parse(date2Str);
			} catch (Exception e) {
				log.error("Error", e);
			}
		} else {
			return -999;
		}
		difference = (int) ((date1.getTime() - date2.getTime()) / (1000 * 60 * 60 * 24));

		return difference;
	}

	public static String convertDateFormat(Date origDate, String targetFormat) {
		String targetDate = null;
		try {
			DateFormat formatter = new SimpleDateFormat(targetFormat);
			targetDate = formatter.format(origDate);
		} catch (Exception pe) {
			log.error("Error", pe);
		}
		return targetDate;
	}

	private static final String[] ones = { "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
			"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
			"Nineteen" };
	private static final String[] tens = { "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty",
			"Ninety" };
	private static final String[] thousands = { "", "Thousand", "Lakh" };

	public static String convertNumberToWord(long loanAmt) {
		if (loanAmt == 0) {
			return "zero";
		}

		String word = "";
		int i = 0;

		if (loanAmt == 10000) {
			return word = "Ten Thousand";
		}
		if (loanAmt == 20000) {
			return word = "Twenty Thousand";
		}
		if (loanAmt == 30000) {
			return word = "Thirty Thousand";
		}
		if (loanAmt == 40000) {
			return word = "Forty Thousand";
		}
		if (loanAmt == 50000) {
			return word = "Fifty Thousand";
		}
		if (loanAmt == 60000) {
			return word = "Sixty Thousand";
		}
		if (loanAmt == 70000) {
			return word = "Seventy Thousand";
		}
		if (loanAmt == 80000) {
			return word = "Eighty Thousand";
		}
		if (loanAmt == 90000) {
			return word = "Ninty Thousand";
		}
		if (loanAmt == 100000) {
			return word = "One Lakh";
		}
		while (loanAmt > 0)
		{
			if (loanAmt % 1000 != 0) 
			{
				word = convertHundreds(loanAmt % 1000) + " " + thousands[i] + " " + word;
			}
				loanAmt /= 1000;
				i++;
		}

		return word.trim();
	}

	private static String convertHundreds(long l) {
		String word = "";
		if (l % 100 < 20) {
			word = ones[(int) (l % 100)];
			l /= 100;
		} else {
			word = ones[(int) (l % 10)];
			l /= 10;

			word = tens[(int) (l % 10)] + " " + word;
			l /= 10;
		}

		if (l != 0) {
			return ones[(int) l] + " hundred " + word;
		}

		return word;
	}

	public static float getTotalRoi(long loanAmt, String roi, String tenure) {
        double totalInterestCharge = 0;

		try {
			double loanAmount = loanAmt; // Principal loan amount
	        double annualInterestRate = Utils.safeDouble(roi); // Annual interest rate (in percentage)
	        int loanTermInMonths = (int) Utils.safeLong(tenure); // Loan term in months

	        double monthlyInterestRate = annualInterestRate / 12 / 100;
	        double monthlyInstallment = (loanAmount * monthlyInterestRate * Math.pow(1 + monthlyInterestRate, loanTermInMonths))
	                / (Math.pow(1 + monthlyInterestRate, loanTermInMonths) - 1);
	        
	        double remainingBalance = loanAmount;


	        for (int month = 1; month <= loanTermInMonths; month++) {
	            double interestPayment = remainingBalance * monthlyInterestRate;
	            double principalPayment = monthlyInstallment - interestPayment;
	            remainingBalance -= principalPayment;
	            totalInterestCharge += interestPayment;
	        }


		} catch (Exception e) {
			e.printStackTrace();
		}
		return (float) Math.round(totalInterestCharge);
	}

	public static float getPrinciplePerMonth(long loanAmt, String tenure) {

		float principlePerMonth = 0;
		try {
			double principal = loanAmt;
			double time = Utils.safeDouble(tenure);

			principlePerMonth = (float) (principal / time);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return principlePerMonth;
	}

	public static String hourToDate(String hours) {
		int hour = (int) Utils.safeLong(hours); // Example hour value

		LocalDateTime dateTime = LocalDateTime.now().withHour(hour);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		return dateTime.format(formatter);

	}

	public static float getInsurancePremium(double intrestRate, String tenure, long loanAmt, String pc_insurance_opted) {
		float insurancePremium;
		
		insurancePremium = (float) (loanAmt * intrestRate / 1000);
		
		if("Cover for both".equalsIgnoreCase(pc_insurance_opted)) {
			insurancePremium = insurancePremium*2;
		}
		return insurancePremium;
	}

	public static float getProcessingFee(long loanAmt) {

        double processingCharge = loanAmt * 0.02 * 1.18;
		
		return (float) processingCharge;
	}
	// change unreadable format to readable format
	public static String decryptText(String str)
	{
	     String decodedString = "";
	     try {
	     byte[] decodedBytes = Base64.getDecoder().decode(str);
	      decodedString = new String(decodedBytes);
	     }catch (Exception e) {
	        log.error("Error",e);
	    }
	     return decodedString;
	    }
	// change readable format to unreadable format
		public static String encryptText(String text) {
			String encoded = "";
			try {
				byte[] bytes = text.getBytes();
				encoded = Base64.getEncoder().encodeToString(bytes);

			} catch (Exception e) {
				log.error("Error", e);
			}
			return encoded;
		}

	public static double getEMI(double loanAmount, double monthlyInterestRate, double tenure) {
		monthlyInterestRate /= 100;

		double emi = loanAmount * monthlyInterestRate / (1 - 1 / Math.pow(1 + monthlyInterestRate, tenure));

		return Math.round(emi / 10) * 10;
	}
	
	 // function to delete subdirectories and files
    public static void deleteDirectory(File file)
    {
        // store all the paths of files and folders present
        // inside directory
        for (File subfile : file.listFiles()) {
 
            // if it is a subfolder,e.g Rohan and Ritik,
            //  recursively call function to empty subfolder
            if (subfile.isDirectory()) {
                deleteDirectory(subfile);
            }
 
            // delete files and empty subfolders
            subfile.delete();
        }
    }

	public static JSONObject formatedResponse(String xml) {

		JSONObject jsonObject = new JSONObject();

		try {

			XmlMapper xmlMapper = new XmlMapper();

			xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);

			JsonNode jsonNode = xmlMapper.readTree(xml.getBytes());

			ObjectMapper objectMapper = new ObjectMapper();

			String json = objectMapper.writeValueAsString(jsonNode);

			jsonObject = getJsonData(json);

		} catch (Exception e) {
		}
		return jsonObject;
	}
    
    public static String getNameOfMonth(String value) 
    {
    	String month="";
    	switch (value) 
    	{    	
    	case"1": month="Jan";		break;
    	case"2": month="Feb";		break;
    	case"3": month="Mar";		break;
    	case"4": month="Apr";		break;
    	case"5": month="May";		break;
    	case"6": month="Jun";		break;
    	case"7": month="Jul";		break;
    	case"8": month="Aug";		break;
    	case"9": month="Sep";		break;
    	case"10": month="Oct";		break;
    	case"11": month="Nov";		break;
    	case"12": month="Dec";		break;
    	
    	}
    	return month;
    }
    
    
    public static Date AddDay(Date date, int p_numberOfDays) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.HOUR_OF_DAY, 24 * p_numberOfDays);
			date = calendar.getTime();
		} catch (Exception e) {
			log.error("",e);
		}
		return date;
	}

	public static Date AddMonths(Date date, int numberOfMonths) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MONTH, numberOfMonths);
			date = calendar.getTime();
		} catch (Exception e) {
			log.error("Exception :" + e);
		}
		return date;
	}

	public static Date AddMinutes(Date date, int numberOfMinute) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MINUTE, numberOfMinute);
			date = calendar.getTime();

		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		return date;
	}
	
	public static Date AddHours(Date date, int numberOfHour) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.HOUR, numberOfHour);
			date = calendar.getTime();

		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		return date;
	}

	public static Date AddYears(Date date, int numberOfYears) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.YEAR, numberOfYears);
			date = calendar.getTime();

		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		return date;
	}
	
//	public static String toDatedd_MM_YYYY( String dateString) {
//	    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
//	    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
//	
//	    try {
//	        Date date = inputFormat.parse(dateString);
//	        String formattedDate = outputFormat.format(date);
//	        return formattedDate;
//	    } catch (ParseException e) {
//	       log.error("Exception :" + e);
//	        return null;
//	    }
//	}
	
	public static String toDateMMM_YYYY( String dateString) {
	    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	    SimpleDateFormat outputFormat = new SimpleDateFormat("MMM yyyy");
	
	    try {
	        Date date = inputFormat.parse(dateString);
	        String formattedDate = outputFormat.format(date);
	        return formattedDate;
	    } catch (ParseException e) {
	    	log.error("Exception :" + e);
	        return null;
	    }
	}
	
	
	public static String toDatedd__MMM_YYYY( String dateString) {
	    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	    SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy");
	
	    try {
	        Date date = inputFormat.parse(dateString);
	        String formattedDate = outputFormat.format(date);
	        return formattedDate;
	    } catch (ParseException e) {
	    	log.error("Exception :" + e);
	        return null;
	    }
	}
	
	public static String toDatedd_MMM_YYYY( String dateString) {
	    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MMM-dd HH:mm:ss.S");
	
	    try {
	        Date date = inputFormat.parse(dateString);
	        String formattedDate = outputFormat.format(date);
	        return formattedDate;
	    } catch (ParseException e) {
	    	log.error("Exception :" + e);
	        return null;
	    }
	}

	
	public static String toMMM_YYYY( String dateString) {
	    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MMM-dd HH:mm:ss.S");
	
	    try {
	        Date date = inputFormat.parse(dateString);
	        String formattedDate = outputFormat.format(date);
	        return formattedDate;
	    } catch (ParseException e) {
	    	log.error("Exception :" + e);
	        return null;
	    }
	}
	
	public static Map<String, Integer> sortMapByMonthDescending(Map<String, Integer> map) {
		
		
        Map<String, Integer> sortedMap = new TreeMap<>(new Comparator<String>() {
            @Override
            public int compare(String month1, String month2) {
                String[] parts1 = month1.split(" ");
                String[] parts2 = month2.split(" ");

                int yearComparison = parts2[1].compareTo(parts1[1]); 
                if (yearComparison == 0) {
                    int month1Index = Arrays.asList(new DateFormatSymbols().getShortMonths()).indexOf(parts1[0]);
                    int month2Index = Arrays.asList(new DateFormatSymbols().getShortMonths()).indexOf(parts2[0]);
                    return Integer.compare(month2Index, month1Index); 
                }
                return yearComparison;
            }
        });

        sortedMap.putAll(map);
        return sortedMap;
    }
}
