package leetcode.math_bits.lc_1399_count_largest_group.java;

// Problem: Count Largest Group
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-largest-group/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1399 - Count Largest Group (Easy)
 *
 * You are given an integer n.
 *
 * We need to group the numbers from 1 to n according to the sum of its digits. For example, the numbers 14
 * and 5 belong to the same group, whereas 13 and 3 belong to different groups.
 *
 * Return the number of groups that have the largest size, i.e. the maximum number of elements.
 *
 * Example 1:
 *
 * Input: n = 13
 * Output: 4
 * Explanation: There are 9 groups in total, they are grouped according sum of its digits of numbers from 1
 * to 13:
 * [1,10], [2,11], [3,12], [4,13], [5], [6], [7], [8], [9].
 * There are 4 groups with largest size.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: 2
 * Explanation: There are 2 groups [1], [2] of size 1.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 */
public class Solution1399_CountLargestGroup_Approach1 {

    public int countLargestGroup(int n) {
        Map<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        int maxValue = 0;
        for (int i = 1; i <= n; ++i) {
            int key = 0, i0 = i;
            while (i0 != 0) {
                key += i0 % 10;
                i0 /= 10;
            }
            hashMap.put(key, hashMap.getOrDefault(key, 0) + 1);
            maxValue = Math.max(maxValue, hashMap.get(key));
        }
        int count = 0;
        for (Map.Entry<Integer, Integer> kvpair : hashMap.entrySet()) {
            if (kvpair.getValue() == maxValue) {
                ++count;
            }
        }
        return count;
    }
}
