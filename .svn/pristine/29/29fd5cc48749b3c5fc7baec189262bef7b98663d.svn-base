package com.credentek.fantailpm.prac;

import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MainClassForPract {
	
	public static void main(String[] args) 
	{ 
		Map<String, Integer> successMonthWiseCount = new TreeMap<>(new Comparator<String>() {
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

        // Add entries to successMonthWiseCount
        successMonthWiseCount.put("Dec 2023", 10);
        successMonthWiseCount.put("Feb 2024", 5);
        successMonthWiseCount.put("Jan 2024", 7);
        successMonthWiseCount.put("Nov 2023", 3);
        successMonthWiseCount.put("Sep 2023", 8);

        // Print sorted entries
        for (Map.Entry<String, Integer> entry : successMonthWiseCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

}
