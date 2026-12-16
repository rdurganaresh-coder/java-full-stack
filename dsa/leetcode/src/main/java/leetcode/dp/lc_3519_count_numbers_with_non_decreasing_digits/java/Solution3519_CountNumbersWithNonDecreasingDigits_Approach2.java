package leetcode.dp.lc_3519_count_numbers_with_non_decreasing_digits.java;

// Problem: Count Numbers with Non-Decreasing Digits
// Approach 2/3: ✅ 🔢 Most Descriptive Solution So Far - A Digit DP Approach
// Source: https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3519 - Count Numbers with Non-Decreasing Digits (Hard)
 *
 * You are given two integers, l and r, represented as strings, and an integer b. Return the count of
 * integers in the inclusive range [l, r] whose digits are in non-decreasing order when represented in base
 * b.
 *
 * An integer is considered to have non-decreasing digits if, when read from left to right (from the most
 * significant digit to the least significant digit), each digit is greater than or equal to the previous
 * one.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: l = "23", r = "28", b = 8
 *
 * Output: 3
 *
 * Explanation:
 *
 * - The numbers from 23 to 28 in base 8 are: 27, 30, 31, 32, 33, and 34.
 *
 * - Out of these, 27, 33, and 34 have non-decreasing digits. Hence, the output is 3.
 *
 * Example 2:
 *
 * Input: l = "2", r = "7", b = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The numbers from 2 to 7 in base 2 are: 10, 11, 100, 101, 110, and 111.
 *
 * - Out of these, 11 and 111 have non-decreasing digits. Hence, the output is 2.
 *
 * Constraints:
 *
 * - 1 <= l.length <= r.length <= 100
 *
 * - 2 <= b <= 10
 *
 * - l and r consist only of digits.
 *
 * - The value represented by l is less than or equal to the value represented by r.
 *
 * - l and r do not contain leading zeros.
 */
public class Solution3519_CountNumbersWithNonDecreasingDigits_Approach2 {
    private static final long MOD = 1000000007;
    
    private List<Integer> convertToBaseRepresentation(String number, int base) {
        List<Integer> result = new ArrayList<>();
        while (!number.equals("0")) {
            int remainder = 0;
            StringBuilder newNumber = new StringBuilder();
            for (char digit : number.toCharArray()) {
                int current = remainder * 10 + (digit - '0');
                int quotient = current / base;
                remainder = current % base;
                if (newNumber.length() > 0 || quotient > 0) newNumber.append((char)(quotient + '0'));
            }
            result.add(remainder);
            number = newNumber.length() == 0 ? "0" : newNumber.toString();
        }
        Collections.reverse(result);
        if (result.isEmpty()) result.add(0);
        return result;
    }
    
    private String decrementString(String number) {
        char[] digits = number.toCharArray();
        int index = digits.length - 1;
        while (index >= 0 && digits[index] == '0') {
            digits[index] = '9';
            index--;
        }
        if (index >= 0) digits[index] = (char)(digits[index] - 1);
        number = new String(digits);
        while (number.length() > 1 && number.charAt(0) == '0') number = number.substring(1);
        return number;
    }
    
    private long calculateDPCount(int position, int tight, int started, int prev, List<Integer> digits, int base, long[][][][] memo) {
        if (position == digits.size()) return 1;
        if (memo[position][tight][started][prev] != -1) return memo[position][tight][started][prev];
        
        int upperLimit = tight == 1 ? digits.get(position) : base - 1;
        long count = 0;
        
        for (int digit = 0; digit <= upperLimit; digit++) {
            if (started == 1 && digit < prev) continue;
            int newTight = (tight == 1 && digit == upperLimit) ? 1 : 0;
            int newStarted = started, newPrev = prev;
            
            if (started == 0) {
                if (digit > 0) {
                    newStarted = 1;
                    newPrev = digit;
                }
            } else {
                newPrev = digit;
            }
            
            count = (count + calculateDPCount(position + 1, newTight, newStarted, newPrev, digits, base, memo)) % MOD;
        }
        
        return memo[position][tight][started][prev] = count;
    }
    
    private long countValidNumbersUpTo(String number, int base) {
        List<Integer> digits = convertToBaseRepresentation(number, base);
        int length = digits.size();
        
        long[][][][] memo = new long[length][2][2][base];
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(memo[i][j][k], -1);
                }
            }
        }
        
        return calculateDPCount(0, 1, 0, 0, digits, base, memo);
    }
    
    public int countNumbers(String left, String right, int base) {
        long rightCount = countValidNumbersUpTo(right, base);
        long leftCount = left.equals("0") ? 0 : countValidNumbersUpTo(decrementString(left), base);
        return (int)((rightCount - leftCount + MOD) % MOD);
    }
}
