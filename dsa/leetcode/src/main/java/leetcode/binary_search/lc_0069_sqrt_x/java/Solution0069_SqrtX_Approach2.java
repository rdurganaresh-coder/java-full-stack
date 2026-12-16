package leetcode.binary_search.lc_0069_sqrt_x.java;

// Problem: Sqrt(x)
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/sqrtx/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #69 - Sqrt(x) (Easy)
 *
 * Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The
 * returned integer should be non-negative as well.
 *
 * You must not use any built-in exponent function or operator.
 *
 * - For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.
 *
 * Example 1:
 *
 * Input: x = 4
 * Output: 2
 * Explanation: The square root of 4 is 2, so we return 2.
 *
 * Example 2:
 *
 * Input: x = 8
 * Output: 2
 * Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is
 * returned.
 *
 * Constraints:
 *
 * - 0 <= x <= 2^31 - 1
 */
public class Solution0069_SqrtX_Approach2 {
    public int mySqrt(int x) {
        
        // Linear search way -> loop through for all nums till x
        // then see if their square <= x

        // Binary Search way -> we can optimise our approach by observing
        // that nums till x are sorted

        int left = 0;
        int right = x;
        int mid = 0;
        int probableAns = 0;

        while(left <= right){
            mid = left + (right-left)/2;
            if((long)mid*mid <= (long)x){
                probableAns = mid;
                // let's see if we can find a bigger num
                left = mid+1;
            }
            else if((long)mid*mid > (long)x){
                right = mid-1;
            }
        }

        return probableAns;
    }
}
