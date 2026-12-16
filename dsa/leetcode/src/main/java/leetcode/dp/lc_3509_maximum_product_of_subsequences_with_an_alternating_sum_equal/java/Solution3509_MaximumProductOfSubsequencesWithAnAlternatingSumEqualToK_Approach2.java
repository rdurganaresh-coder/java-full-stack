package leetcode.dp.lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal.java;

// Problem: Maximum Product of Subsequences With an Alternating Sum Equal to K
// Approach 2/3: 100 percent Affective Java Code
// Source: https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3509 - Maximum Product of Subsequences With an Alternating Sum Equal to K (Hard)
 *
 * You are given an integer array nums and two integers, k and limit. Your task is to find a non-empty
 * subsequence of nums that:
 *
 * - Has an alternating sum equal to k.
 *
 * - Maximizes the product of all its numbers without the product exceeding limit.
 *
 * Return the product of the numbers in such a subsequence. If no subsequence satisfies the requirements,
 * return -1.
 *
 * The alternating sum of a 0-indexed array is defined as the sum of the elements at even indices minus the
 * sum of the elements at odd indices.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], k = 2, limit = 10
 *
 * Output: 6
 *
 * Explanation:
 *
 * The subsequences with an alternating sum of 2 are:
 *
 * - [1, 2, 3]
 *
 * - Alternating Sum: 1 - 2 + 3 = 2
 *
 * - Product: 1 * 2 * 3 = 6
 *
 * - [2]
 *
 * - Alternating Sum: 2
 *
 * - Product: 2
 *
 * The maximum product within the limit is 6.
 *
 * Example 2:
 *
 * Input: nums = [0,2,3], k = -5, limit = 12
 *
 * Output: -1
 *
 * Explanation:
 *
 * A subsequence with an alternating sum of exactly -5 does not exist.
 *
 * Example 3:
 *
 * Input: nums = [2,2,3,3], k = 0, limit = 9
 *
 * Output: 9
 *
 * Explanation:
 *
 * The subsequences with an alternating sum of 0 are:
 *
 * - [2, 2]
 *
 * - Alternating Sum: 2 - 2 = 0
 *
 * - Product: 2 * 2 = 4
 *
 * - [3, 3]
 *
 * - Alternating Sum: 3 - 3 = 0
 *
 * - Product: 3 * 3 = 9
 *
 * - [2, 2, 3, 3]
 *
 * - Alternating Sum: 2 - 2 + 3 - 3 = 0
 *
 * - Product: 2 * 2 * 3 * 3 = 36
 *
 * The subsequence [2, 2, 3, 3] has the greatest product with an alternating sum equal to k, but 36 > 9. The
 * next greatest product is 9, which is within the limit.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 150
 *
 * - 0 <= nums[i] <= 12
 *
 * - -10^5 <= k <= 10^5
 *
 * - 1 <= limit <= 5000
 */
public class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2 {
    public int maxProduct(int[] a, int k, int l) {
        int I = Integer.MAX_VALUE;
        Map<String, Set<Integer>> d = new HashMap<>();

        for (int xd : a) {
            Map<String, Set<Integer>> nd = new HashMap<>();

            for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
                nd.put(e.getKey(), new HashSet<>(e.getValue()));
            }

            if (xd == 0) {
                String key = "1#0";
                nd.computeIfAbsent(key, z -> new HashSet<>()).add(0);
            } else {
                if (xd <= l) {
                    String key = "1#" + xd;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(xd);
                } else {
                    String key = "1#" + I;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(xd);
                }
            }

            for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
                String[] p = e.getKey().split("#");
                int pr = Integer.parseInt(p[0]);
                int pd = Integer.parseInt(p[1]);
                for (int s : e.getValue()) {
                    int np = 1 - pr;
                    int na = pr == 0 ? s + xd : s - xd;
                    int npd;

                    if (xd == 0) {
                        npd = 0;
                    } else {
                        if (pd == I || (long) pd * xd > l) {
                            npd = I;
                        } else {
                            npd = pd * xd;
                        }
                    }

                    String key = np + "#" + npd;
                    nd.computeIfAbsent(key, z -> new HashSet<>()).add(na);
                }
            }

            d = nd;
        }

        int rs = -1;
        for (Map.Entry<String, Set<Integer>> e : d.entrySet()) {
            String[] p = e.getKey().split("#");
            int pd = Integer.parseInt(p[1]);
            if (pd != I && e.getValue().contains(k)) {
                rs = Math.max(rs, pd);
            }
        }

        return rs;
    }
}
