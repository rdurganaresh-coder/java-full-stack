package leetcode.math_bits.lc_3404_count_special_subsequences.java;

// Problem: Count Special Subsequences
// Approach 3/3: O(n^2.logn) || Map + Binary Search || Wasted lot of time looking for dp|| use GCD for unique ratios
// Source: https://leetcode.com/problems/count-special-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3404 - Count Special Subsequences (Medium)
 *
 * You are given an array nums consisting of positive integers.
 *
 * A special subsequence is defined as a subsequence of length 4, represented by indices (p, q, r, s), where
 * p < q < r < s. This subsequence must satisfy the following conditions:
 *
 * - nums[p] * nums[r] == nums[q] * nums[s]
 *
 * - There must be at least one element between each pair of indices. In other words, q - p > 1, r - q > 1
 * and s - r > 1.
 *
 * Return the number of different special subsequences in nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,3,6,1]
 *
 * Output: 1
 *
 * Explanation:
 *
 * There is one special subsequence in nums.
 *
 * - (p, q, r, s) = (0, 2, 4, 6):
 *
 * - This corresponds to elements (1, 3, 3, 1).
 *
 * - nums[p] * nums[r] = nums[0] * nums[4] = 1 * 3 = 3
 *
 * - nums[q] * nums[s] = nums[2] * nums[6] = 3 * 1 = 3
 *
 * Example 2:
 *
 * Input: nums = [3,4,3,4,3,4,3,4]
 *
 * Output: 3
 *
 * Explanation:
 *
 * There are three special subsequences in nums.
 *
 * - (p, q, r, s) = (0, 2, 4, 6):
 *
 * - This corresponds to elements (3, 3, 3, 3).
 *
 * - nums[p] * nums[r] = nums[0] * nums[4] = 3 * 3 = 9
 *
 * - nums[q] * nums[s] = nums[2] * nums[6] = 3 * 3 = 9
 *
 * - (p, q, r, s) = (1, 3, 5, 7):
 *
 * - This corresponds to elements (4, 4, 4, 4).
 *
 * - nums[p] * nums[r] = nums[1] * nums[5] = 4 * 4 = 16
 *
 * - nums[q] * nums[s] = nums[3] * nums[7] = 4 * 4 = 16
 *
 * - (p, q, r, s) = (0, 2, 5, 7):
 *
 * - This corresponds to elements (3, 3, 4, 4).
 *
 * - nums[p] * nums[r] = nums[0] * nums[5] = 3 * 4 = 12
 *
 * - nums[q] * nums[s] = nums[2] * nums[7] = 3 * 4 = 12
 *
 * Constraints:
 *
 * - 7 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution3404_CountSpecialSubsequences_Approach3 {
       static public long numberOfSubsequences(int[] nums) {
        HashMap<Long, ArrayList<Integer[]>> mh = new HashMap<>();
        HashMap<Long, Long> match = new HashMap<>();
        int n = nums.length;

        long factor = 100000;
        for (int i = 0; i < n; i++) {
            for (int j = i + 2; j < n; j++) {
                long x = gcd(nums[i], nums[j]);
                long a = nums[i] / x;
                long b = nums[j] / x;
                long pairKey = encodePair(a, b, factor);
                long revPairKey = encodePair(b, a, factor);

                match.put(pairKey, revPairKey);
                mh.computeIfAbsent(pairKey, k -> new ArrayList<>()).add(new Integer[] { i, j });
            }
        }

        long ans = 0;
        for (Long key : mh.keySet()) {
            long temp = 0;
            Long revKey = match.get(key);

            if (mh.containsKey(revKey)) {
                for (Integer[] pair : mh.get(key)) {
                    int xx = upperBound(mh.get(revKey), pair[1] + 1);
                    if (xx >= 0) {
                        ans += mh.get(revKey).size() - xx;
                        temp += mh.get(revKey).size() - xx;
                    }
                }
            }
        }

        return ans;
    }

    static long encodePair(long a, long b, long factor) {
        return a * factor + b;
    }

    static int upperBound(ArrayList<Integer[]> list, int key) {
        int start = 0, end = list.size() - 1, ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (list.get(mid)[0] > key) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
