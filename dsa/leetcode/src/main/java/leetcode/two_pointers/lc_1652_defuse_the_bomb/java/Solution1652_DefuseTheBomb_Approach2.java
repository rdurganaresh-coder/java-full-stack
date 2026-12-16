package leetcode.two_pointers.lc_1652_defuse_the_bomb.java;

// Problem: Defuse the Bomb
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/defuse-the-bomb/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1652 - Defuse the Bomb (Easy)
 *
 * You have a bomb to defuse, and your time is running out! Your informer will provide you with a circular
 * array code of length of n and a key k.
 *
 * To decrypt the code, you must replace every number. All the numbers are replaced simultaneously.
 *
 * - If k > 0, replace the i^th number with the sum of the next k numbers.
 *
 * - If k < 0, replace the i^th number with the sum of the previous -k numbers.
 *
 * - If k == 0, replace the i^th number with 0.
 *
 * As code is circular, the next element of code[n-1] is code[0], and the previous element of code[0] is
 * code[n-1].
 *
 * Given the circular array code and an integer key k, return the decrypted code to defuse the bomb!
 *
 * Example 1:
 *
 * Input: code = [5,7,1,4], k = 3
 * Output: [12,10,16,13]
 * Explanation: Each number is replaced by the sum of the next 3 numbers. The decrypted code is [7+1+4,
 * 1+4+5, 4+5+7, 5+7+1]. Notice that the numbers wrap around.
 *
 * Example 2:
 *
 * Input: code = [1,2,3,4], k = 0
 * Output: [0,0,0,0]
 * Explanation: When k is zero, the numbers are replaced by 0.
 *
 * Example 3:
 *
 * Input: code = [2,4,9,3], k = -2
 * Output: [12,5,6,13]
 * Explanation: The decrypted code is [3+9, 2+3, 4+2, 9+4]. Notice that the numbers wrap around again. If k
 * is negative, the sum is of the previous numbers.
 *
 * Constraints:
 *
 * - n == code.length
 *
 * - 1 <= n <= 100
 *
 * - 1 <= code[i] <= 100
 *
 * - -(n - 1) <= k <= n - 1
 */
public class Solution1652_DefuseTheBomb_Approach2 {

    public int[] decrypt(int[] code, int k) {
        int[] result = new int[code.length];
        if (k == 0) return result;
        // Define the initial window and initial sum
        int start = 1, end = k, sum = 0;
        // If k < 0, the starting point will be end of the array.
        if (k < 0) {
            start = code.length - Math.abs(k);
            end = code.length - 1;
        }
        for (int i = start; i <= end; i++) sum += code[i];
        // Scan through the code array as i moving to the right, update the window sum.
        for (int i = 0; i < code.length; i++) {
            result[i] = sum;
            sum -= code[(start) % code.length];
            sum += code[(end + 1) % code.length];
            start++;
            end++;
        }
        return result;
    }
}
