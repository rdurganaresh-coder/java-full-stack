package leetcode.strings.lc_1702_maximum_binary_string_after_change.java;

// Problem: Maximum Binary String After Change
// Approach 2/3: Maximum Binary String After Change
// Source: https://leetcode.com/problems/maximum-binary-string-after-change/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1702 - Maximum Binary String After Change (Medium)
 *
 * You are given a binary string binary consisting of only 0's or 1's. You can apply each of the following
 * operations any number of times:
 *
 * - Operation 1: If the number contains the substring "00", you can replace it with "10".
 *
 * - For example, "00010" -> "10010"
 *
 * - Operation 2: If the number contains the substring "10", you can replace it with "01".
 *
 * - For example, "00010" -> "00001"
 *
 * Return the maximum binary string you can obtain after any number of operations. Binary string x is
 * greater than binary string y if x's decimal representation is greater than y's decimal representation.
 *
 * Example 1:
 *
 * Input: binary = "000110"
 * Output: "111011"
 * Explanation: A valid transformation sequence can be:
 * "000110" -> "000101"
 * "000101" -> "100101"
 * "100101" -> "110101"
 * "110101" -> "110011"
 * "110011" -> "111011"
 *
 * Example 2:
 *
 * Input: binary = "01"
 * Output: "01"
 * Explanation: "01" cannot be transformed any further.
 *
 * Constraints:
 *
 * - 1 <= binary.length <= 10^5
 *
 * - binary consist of '0' and '1'.
 */
public class Solution1702_MaximumBinaryStringAfterChange_Approach2 {
  public String maximumBinaryString(String binary) {
    int m = binary.length();
    String ans = new String("1".repeat(m));
    char[] arr = ans.toCharArray();
    int noOfZero = 0, FirstOccurOfZero = -1, flag = 0;
    for (int i = 0; i < m; i++) {
      if (flag == 0 && binary.charAt(i) == '0') {
        flag = 1;
        FirstOccurOfZero = i;
      }
      if (binary.charAt(i) == '0')
        noOfZero++;
    }
    if (flag == 0)
      return binary;
    arr[FirstOccurOfZero + noOfZero - 1] = '0';
    return new String(arr);
  }
}
