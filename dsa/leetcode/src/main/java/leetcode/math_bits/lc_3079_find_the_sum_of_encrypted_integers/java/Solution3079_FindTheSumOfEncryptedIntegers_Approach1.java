package leetcode.math_bits.lc_3079_find_the_sum_of_encrypted_integers.java;

// Problem: Find the Sum of Encrypted Integers
// Approach 1/2: B K's Solution (East to Understand)
// Source: https://leetcode.com/problems/find-the-sum-of-encrypted-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3079 - Find the Sum of Encrypted Integers (Easy)
 *
 * You are given an integer array nums containing positive integers. We define a function encrypt such that
 * encrypt(x) replaces every digit in x with the largest digit in x. For example, encrypt(523) = 555 and
 * encrypt(213) = 333.
 *
 * Return the sum of encrypted elements.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 *
 * Output: 6
 *
 * Explanation: The encrypted elements are [1,2,3]. The sum of encrypted elements is 1 + 2 + 3 == 6.
 *
 * Example 2:
 *
 * Input: nums = [10,21,31]
 *
 * Output: 66
 *
 * Explanation: The encrypted elements are [11,22,33]. The sum of encrypted elements is 11 + 22 + 33 == 66.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution3079_FindTheSumOfEncryptedIntegers_Approach1 {
    private int Encrypt(int num) {
        int temp = num, m = 0;
        while(temp > 0) {
            int d = temp % 10;
            if(d > m) m = d;
            temp /= 10;
        }
        int res = 0, p = 1;
        while(num > 0) {
            res += m * p;
            p *= 10;
            num /= 10;
        }
        return res;
    }
    public int sumOfEncryptedInt(int[] nums) {
        int ans = 0;
        for(int i = 0; i < nums.length; i++) {
            ans += Encrypt(nums[i]);
        }
        return ans;
    }
}
