package leetcode.math_bits.lc_0728_self_dividing_numbers.java;

// Problem: Self Dividing Numbers
// Approach 2/3: Simple Solutions in C++ / Java / Python / C
// Source: https://leetcode.com/problems/self-dividing-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #728 - Self Dividing Numbers (Easy)
 *
 * A self-dividing number is a number that is divisible by every digit it contains.
 *
 * - For example, 128 is a self-dividing number because 128 % 1 == 0, 128 % 2 == 0, and 128 % 8 == 0.
 *
 * A self-dividing number is not allowed to contain the digit zero.
 *
 * Given two integers left and right, return a list of all the self-dividing numbers in the range [left,
 * right] (both inclusive).
 *
 * Example 1:
 *
 * Input: left = 1, right = 22
 * Output: [1,2,3,4,5,6,7,8,9,11,12,15,22]
 *
 * Example 2:
 *
 * Input: left = 47, right = 85
 * Output: [48,55,66,77]
 *
 * Constraints:
 *
 * - 1 <= left <= right <= 10^4
 */
public class Solution0728_SelfDividingNumbers_Approach2 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<>();

        while (left <= right) 
        {
            int num = left;
            boolean isSelfDividingNumber = true;
            while (num != 0) 
            {
                int digit = num % 10;
                num /= 10;

                if (digit == 0 || left % digit != 0) 
                {
                    isSelfDividingNumber = false;
                    break;
                }
            }
            if (isSelfDividingNumber)
                result.add(left);

            left++;
        }

        return result;
    }
}
