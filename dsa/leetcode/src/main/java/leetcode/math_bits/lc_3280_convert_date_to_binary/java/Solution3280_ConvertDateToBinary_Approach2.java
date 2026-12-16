package leetcode.math_bits.lc_3280_convert_date_to_binary.java;

// Problem: Convert Date to Binary
// Approach 2/2:  ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠
// Source: https://leetcode.com/problems/convert-date-to-binary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3280 - Convert Date to Binary (Easy)
 *
 * You are given a string date representing a Gregorian calendar date in the yyyy-mm-dd format.
 *
 * date can be written in its binary representation obtained by converting year, month, and day to their
 * binary representations without any leading zeroes and writing them down in year-month-day format.
 *
 * Return the binary representation of date.
 *
 * Example 1:
 *
 * Input: date = "2080-02-29"
 *
 * Output: "100000100000-10-11101"
 *
 * Explanation:
 *
 * 100000100000, 10, and 11101 are the binary representations of 2080, 02, and 29 respectively.
 *
 * Example 2:
 *
 * Input: date = "1900-01-01"
 *
 * Output: "11101101100-1-1"
 *
 * Explanation:
 *
 * 11101101100, 1, and 1 are the binary representations of 1900, 1, and 1 respectively.
 *
 * Constraints:
 *
 * - date.length == 10
 *
 * - date[4] == date[7] == '-', and all other date[i]'s are digits.
 *
 * - The input is generated such that date represents a valid Gregorian calendar date between Jan 1^st, 1900
 * and Dec 31^st, 2100 (both inclusive).
 */
public class Solution3280_ConvertDateToBinary_Approach2 {
    public String convertDateToBinary(String date) {
        String [] parts = date.split("-");
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<parts.length;i++)
        {
            int num = Integer.parseInt(parts[i]);
            sb.append(Integer.toBinaryString(num));
            if(i != parts.length-1)
            {
                sb.append("-");
            }
        }
        return sb.toString();
    }
}
