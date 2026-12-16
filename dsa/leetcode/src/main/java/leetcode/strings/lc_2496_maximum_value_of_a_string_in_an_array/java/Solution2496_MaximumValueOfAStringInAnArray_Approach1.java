package leetcode.strings.lc_2496_maximum_value_of_a_string_in_an_array.java;

// Problem: Maximum Value of a String in an Array
// Approach 1/2: Beats 92.34%✅| JAVA/C++/Python/JS | Optimized and Easy Solution 🚀
// Source: https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2496 - Maximum Value of a String in an Array (Easy)
 *
 * The value of an alphanumeric string can be defined as:
 *
 * - The numeric representation of the string in base 10, if it comprises of digits only.
 *
 * - The length of the string, otherwise.
 *
 * Given an array strs of alphanumeric strings, return the maximum value of any string in strs.
 *
 * Example 1:
 *
 * Input: strs = ["alic3","bob","3","4","00000"]
 * Output: 5
 * Explanation:
 * - "alic3" consists of both letters and digits, so its value is its length, i.e. 5.
 * - "bob" consists only of letters, so its value is also its length, i.e. 3.
 * - "3" consists only of digits, so its value is its numeric equivalent, i.e. 3.
 * - "4" also consists only of digits, so its value is 4.
 * - "00000" consists only of digits, so its value is 0.
 * Hence, the maximum value is 5, of "alic3".
 *
 * Example 2:
 *
 * Input: strs = ["1","01","001","0001"]
 * Output: 1
 * Explanation:
 * Each string in the array has value 1. Hence, we return 1.
 *
 * Constraints:
 *
 * - 1 <= strs.length <= 100
 *
 * - 1 <= strs[i].length <= 9
 *
 * - strs[i] consists of only lowercase English letters and digits.
 */
public class Solution2496_MaximumValueOfAStringInAnArray_Approach1 {
    public int maximumValue(String[] strs) {
        int n = strs.length, maxValue = 0;

        for(String s : strs){
            if(isInteger(s)){
                maxValue = Math.max(maxValue, Integer.parseInt(s));
            }
            else{
                maxValue = Math.max(maxValue, s.length());
            }
        }
        return maxValue;
    }
    private boolean isInteger(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
