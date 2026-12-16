package leetcode.heaps.lc_2231_largest_number_after_digit_swaps_by_parity.java;

// Problem: Largest Number After Digit Swaps by Parity
// Approach 1/1: Largest Number After Digit Swaps By Parity || Efficient Approach
// Source: https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2231 - Largest Number After Digit Swaps by Parity (Easy)
 *
 * You are given a positive integer num. You may swap any two digits of num that have the same parity (i.e.
 * both odd digits or both even digits).
 *
 * Return the largest possible value of num after any number of swaps.
 *
 * Example 1:
 *
 * Input: num = 1234
 * Output: 3412
 * Explanation: Swap the digit 3 with the digit 1, this results in the number 3214.
 * Swap the digit 2 with the digit 4, this results in the number 3412.
 * Note that there may be other sequences of swaps but it can be shown that 3412 is the largest possible number.
 * Also note that we may not swap the digit 4 with the digit 1 since they are of different parities.
 *
 * Example 2:
 *
 * Input: num = 65875
 * Output: 87655
 * Explanation: Swap the digit 8 with the digit 6, this results in the number 85675.
 * Swap the first digit 5 with the digit 7, this results in the number 87655.
 * Note that there may be other sequences of swaps but it can be shown that 87655 is the largest possible number.
 *
 * Constraints:
 *
 * - 1 <= num <= 10^9
 */
public class Solution2231_LargestNumberAfterDigitSwapsByParity {
    public int largestInteger(int num) {
        PriorityQueue<Integer> evenMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> oddMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // Store the digits of the number and segregate even and odd digits
        String numStr = String.valueOf(num);
        for (char ch : numStr.toCharArray()) {
            int digit = ch - '0';
            if (digit % 2 == 0) {
                evenMaxHeap.add(digit);
            } else {
                oddMaxHeap.add(digit);
            }
        }
        
        StringBuilder result = new StringBuilder();
        
        // Construct the largest integer by replacing digits with those from the heaps
        for (char ch : numStr.toCharArray()) {
            int digit = ch - '0';
            if (digit % 2 == 0) {
                result.append(evenMaxHeap.poll());
            } else {
                result.append(oddMaxHeap.poll());
            }
        }
        
        return Integer.parseInt(result.toString());
    }
}
