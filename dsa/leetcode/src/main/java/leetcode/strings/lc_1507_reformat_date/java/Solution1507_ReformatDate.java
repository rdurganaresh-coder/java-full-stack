package leetcode.strings.lc_1507_reformat_date.java;

// Problem: Reformat Date
// Approach 1/1: Easy approach in java
// Source: https://leetcode.com/problems/reformat-date/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1507 - Reformat Date (Easy)
 *
 * Given a date string in the form Day Month Year, where:
 *
 * - Day is in the set {"1st", "2nd", "3rd", "4th", ..., "30th", "31st"}.
 *
 * - Month is in the set {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}.
 *
 * - Year is in the range [1900, 2100].
 *
 * Convert the date string to the format YYYY-MM-DD, where:
 *
 * - YYYY denotes the 4 digit year.
 *
 * - MM denotes the 2 digit month.
 *
 * - DD denotes the 2 digit day.
 *
 * Example 1:
 *
 * Input: date = "20th Oct 2052"
 * Output: "2052-10-20"
 *
 * Example 2:
 *
 * Input: date = "6th Jun 1933"
 * Output: "1933-06-06"
 *
 * Example 3:
 *
 * Input: date = "26th May 1960"
 * Output: "1960-05-26"
 *
 * Constraints:
 *
 * - The given dates are guaranteed to be valid, so no error handling is necessary.
 */
public class Solution1507_ReformatDate {
    public String reformatDate(String date) {
        String a[]={"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        String d="";
        for(int i=date.length()-4;i<date.length();i++){
            d=d+date.charAt(i);
        }
        d=d+"-";
        String mon=date.substring(date.length()-8,date.length()-5);
        for(int i=0;i<a.length;i++){
            if(mon.equals(a[i])){
                if(i<9){
                    d=d+"0"+(i+1)+"-";
                }
                else{
                    d=d+(i+1)+"-";
                }
            }
        }
        String t=""+date.charAt(0)+date.charAt(1);
        if((int)t.charAt(1)>=48 && (int)t.charAt(1)<=57){
            d=d+t;
        }
        else{
            d=d+"0"+date.charAt(0);
        }
        return d;
    }
}
