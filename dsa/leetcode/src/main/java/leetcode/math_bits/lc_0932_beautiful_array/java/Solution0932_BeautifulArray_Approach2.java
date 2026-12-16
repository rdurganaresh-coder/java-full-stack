package leetcode.math_bits.lc_0932_beautiful_array.java;

// Problem: Beautiful Array
// Approach 2/2: Beats 100% 🔥 Divide & Conquer Approach! [Java, C++, JavaScript, Python]
// Source: https://leetcode.com/problems/beautiful-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #932 - Beautiful Array (Medium)
 *
 * An array nums of length n is beautiful if:
 *
 * - nums is a permutation of the integers in the range [1, n].
 *
 * - For every 0 <= i < j < n, there is no index k with i < k < j where 2 * nums[k] == nums[i] + nums[j].
 *
 * Given the integer n, return any beautiful array nums of length n. There will be at least one valid answer
 * for the given n.
 *
 * Example 1:
 *
 * Input: n = 4
 * Output: [2,1,4,3]
 *
 * Example 2:
 *
 * Input: n = 5
 * Output: [3,1,2,5,4]
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution0932_BeautifulArray_Approach2 {
    public int[] beautifulArray(int n) {
        if(n == 1){
            return new int[]{1};
        }

        int[] left = beautifulArray((n+1)/2);  // odd part
        int[] right = beautifulArray(n/2);     // even part

        for(int i = 0; i < left.length; i++){
            left[i] = 2 * left[i] - 1;
        }

        for(int i = 0; i < right.length; i++){
            right[i] = 2 * right[i];
        }

        int[] res = new int[n];

        for(int i = 0; i < left.length; i++){
            res[i] = left[i];
        }

        for(int i = 0; i < right.length; i++){
            res[i + left.length] = right[i];
        }

        return res;
    }
}
