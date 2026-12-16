package leetcode.stacks_queues.lc_0321_create_maximum_number.java;

// Problem: Create Maximum Number
// Approach 1/2: Easiest solution - Monotonic Stack Implementation
// Source: https://leetcode.com/problems/create-maximum-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #321 - Create Maximum Number (Hard)
 *
 * You are given two integer arrays nums1 and nums2 of lengths m and n respectively. nums1 and nums2
 * represent the digits of two numbers. You are also given an integer k.
 *
 * Create the maximum number of length k <= m + n from digits of the two numbers. The relative order of the
 * digits from the same array must be preserved.
 *
 * Return an array of the k digits representing the answer.
 *
 * Example 1:
 *
 * Input: nums1 = [3,4,6,5], nums2 = [9,1,2,5,8,3], k = 5
 * Output: [9,8,6,5,3]
 *
 * Example 2:
 *
 * Input: nums1 = [6,7], nums2 = [6,0,4], k = 5
 * Output: [6,7,6,0,4]
 *
 * Example 3:
 *
 * Input: nums1 = [3,9], nums2 = [8,9], k = 3
 * Output: [9,8,9]
 *
 * Constraints:
 *
 * - m == nums1.length
 *
 * - n == nums2.length
 *
 * - 1 <= m, n <= 500
 *
 * - 0 <= nums1[i], nums2[i] <= 9
 *
 * - 1 <= k <= m + n
 *
 * - nums1 and nums2 do not have leading zeros.
 */
public class Solution0321_CreateMaximumNumber_Approach1 {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int[] best = new int[k];

        for (int i = Math.max(0, k - n2); i <= Math.min(k, n1); i++) {
            int[] ss1 = pmc(nums1, i); 
            int[] ss2 = pmc(nums2, k - i);
            int[] c = merge(ss1, ss2, k);
            if (greater(c, 0, best, 0)) {
                best = c;
            }
        }
        return best;
    }

    private int[] pmc(int[] nums, int t) {
        if (t == 0) return new int[0];
        Deque<Integer> st1 = new LinkedList<>(); 
        int toRemove = nums.length - t; // how many elements we can drop

        for (int x : nums) {
            while (!st1.isEmpty() && st1.peekLast() < x && toRemove > 0) {
                st1.removeLast();
                toRemove--;
            }
            st1.addLast(x);
        }
        int[] res = new int[t];
        for (int i = 0; i < t; i++) {
            res[i] = st1.removeFirst();
        }
        return res;
    }

    private int[] merge(int[] a, int[] b, int k) {
        int[] res = new int[k];
        int i = 0, j = 0, r = 0;
        while (r < k) {
            if (greater(a, i, b, j)) {
                res[r++] = a[i++];
            } else {
                res[r++] = b[j++];
            }
        }
        return res;
    }

    private boolean greater(int[] a, int i, int[] b, int j) {
        int n = a.length, m = b.length;
        while (i < n && j < m) {
            if (a[i] != b[j]) return a[i] > b[j];
            i++; j++;
        }
        return (n - i) > (m - j);//else the one with the more length will be considered as greater 
    }
}
