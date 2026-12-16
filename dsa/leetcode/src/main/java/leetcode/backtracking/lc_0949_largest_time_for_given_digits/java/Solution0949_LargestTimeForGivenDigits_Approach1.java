package leetcode.backtracking.lc_0949_largest_time_for_given_digits.java;

// Problem: Largest Time for Given Digits
// Approach 1/2: Simple Solution - No Permutations - No Recursion - Simple Conditional Logic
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
public class Solution0949_LargestTimeForGivenDigits_Approach1 {
    public String largestTimeFromDigits(int[] arr) {

        HashMap<Integer, Integer> hmap = new HashMap<>();
        for(int i=0; i<arr.length; i++) {
            hmap.put(arr[i], hmap.getOrDefault(arr[i], 0)+1);
        }

        String ans = "";
        
        // solve last most digit -- only valid are 2, 1, 0
        for(int i=2; i>=0 ;i--) {
            if(hmap.containsKey(i)) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        if(ans.length() == 0) {
            return "";
        }

        // solve second last most digit -- if 1st digit is 2, then 3,2,1,0 are valid
        //                              -- if 1st digit is 1/0, then all 9 to 0 are valid
        for(int i=9; i>=0 ;i--) {
            if(Integer.parseInt(ans) == 2 && i>3) {
                continue;
            }
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        if(ans.length() < 2) {
            return "";
        }
        ans = ans + ":";

        // solve third last most digit -- only valid are 5,4,3,2,1,0
        for(int i=5; i>=0 ;i-- ) {
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        
        if(ans.length() < 4) {
            // both remaining numbers are > 5, so we can see if we can move this number to hours 2nd digit as this have larger range (only if the first digit is 2)
            // we should also check the 2nd digit of hours is not 2 or 3, because (26-29) and (36-39) are invalid
            if(ans.charAt(0) == '2' && (ans.charAt(1) == '1' || ans.charAt(1) == '0')) {
                for(int i=9; i>=6; i--) {
                    if(hmap.containsKey(i) && hmap.get(i) > 0) {
                        ans = ans.charAt(1) + Integer.toString(i) + ":" + ans.charAt(0);
                        hmap.put(i, hmap.get(i)-1);
                        break;
                    }
                }
            } else
                return "";
        }

        // solve fourth last most digit -- all digits are valid
        for(int i=9; i>=0 ;i-- ) {
           
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        
        if(ans.length() < 5) {
            return "";
        }

        return ans;


        
    }
}
