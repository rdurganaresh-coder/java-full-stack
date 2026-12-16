package leetcode.strings.lc_2264_largest_3_same_digit_number_in_string.java;

// Problem: Largest 3-Same-Digit Number in String
// Approach 3/3: ✅ Simple Trick💡|100% Runtime Beat⚡🧩🚀 Sliding Window 💡🚀|🔍Largest Good Integer via Direct Scan🎯
// Source: https://leetcode.com/problems/largest-3-same-digit-number-in-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2264 - Largest 3-Same-Digit Number in String (Easy)
 *
 * You are given a string num representing a large integer. An integer is good if it meets the following
 * conditions:
 *
 * - It is a substring of num with length 3.
 *
 * - It consists of only one unique digit.
 *
 * Return the maximum good integer as a string or an empty string "" if no such integer exists.
 *
 * Note:
 *
 * - A substring is a contiguous sequence of characters within a string.
 *
 * - There may be leading zeroes in num or a good integer.
 *
 * Example 1:
 *
 * Input: num = "6777133339"
 * Output: "777"
 * Explanation: There are two distinct good integers: "777" and "333".
 * "777" is the largest, so we return "777".
 *
 * Example 2:
 *
 * Input: num = "2300019"
 * Output: "000"
 * Explanation: "000" is the only good integer.
 *
 * Example 3:
 *
 * Input: num = "42352338"
 * Output: ""
 * Explanation: No substring of length 3 consists of only one unique digit. Therefore, there are no good
 * integers.
 *
 * Constraints:
 *
 * - 3 <= num.length <= 1000
 *
 * - num only consists of digits.
 */
public class Solution2264_Largest3SameDigitNumberInString_Approach3 {
    public String largestGoodInteger(String num) {
        String best = "";
        for (int i = 0; i + 2 < num.length(); i++) {
            if (num.charAt(i) == num.charAt(i+1) && num.charAt(i) == num.charAt(i+2)) {
                best = best.compareTo(num.substring(i, i+3)) > 0 ? best : num.substring(i, i+3);
            }
        }
        return best;
    }
}
