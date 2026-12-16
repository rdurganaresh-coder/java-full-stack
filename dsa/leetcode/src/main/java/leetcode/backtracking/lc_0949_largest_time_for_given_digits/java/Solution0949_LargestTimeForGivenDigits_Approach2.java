package leetcode.backtracking.lc_0949_largest_time_for_given_digits.java;

// Problem: Largest Time for Given Digits
// Approach 2/2: 100% efficient solution
// Source: https://leetcode.com/problems/largest-time-for-given-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #949 - Largest Time for Given Digits (Medium)
 *
 * Given an array arr of 4 digits, find the latest 24-hour time that can be made using each digit exactly once.
 *
 * 24-hour times are formatted as "HH:MM", where HH is between 00 and 23, and MM is between 00 and 59. The
 * earliest 24-hour time is 00:00, and the latest is 23:59.
 *
 * Return the latest 24-hour time in "HH:MM" format. If no valid time can be made, return an empty string.
 *
 * Example 1:
 *
 * Input: arr = [1,2,3,4]
 * Output: "23:41"
 * Explanation: The valid 24-hour times are "12:34", "12:43", "13:24", "13:42", "14:23", "14:32", "21:34",
 * "21:43", "23:14", and "23:41". Of these times, "23:41" is the latest.
 *
 * Example 2:
 *
 * Input: arr = [5,5,5,5]
 * Output: ""
 * Explanation: There are no valid 24-hour times as "55:55" is not valid.
 *
 * Constraints:
 *
 * - arr.length == 4
 *
 * - 0 <= arr[i] <= 9
 */
public class Solution0949_LargestTimeForGivenDigits_Approach2 {
    private boolean rearrange(int maxValue,int index,int[] a){
        int max = -1;
		
        for(int i = index; i<a.length;i++) if(a[i]<=maxValue && (max==-1 || a[max]<a[i])) max = i;
        if(max==-1) return false;

        int temp = a[max];
        a[max] = a[index];
        a[index] = temp;
        return true;
    }
    public String largestTimeFromDigits(int[] a) {
        boolean res = (rearrange(2,0,a) && (a[0]==2 ? rearrange(3,1,a) : rearrange(9,1,a)) && rearrange(5,2,a) && rearrange(9,3,a)) || (rearrange(1,0,a) && rearrange(9,1,a) && rearrange(5,2,a) && rearrange(9,3,a));
        
        StringBuilder sb = new StringBuilder();
        
        if(!res) return sb.toString();
        
        return sb.append(String.valueOf(a[0]))
          .append(String.valueOf(a[1]))
          .append(':')
          .append(String.valueOf(a[2]))
          .append(String.valueOf(a[3])).toString();
    }
}
