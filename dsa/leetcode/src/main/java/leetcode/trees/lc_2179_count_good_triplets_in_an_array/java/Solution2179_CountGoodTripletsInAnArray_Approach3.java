package leetcode.trees.lc_2179_count_good_triplets_in_an_array.java;

// Problem: Count Good Triplets in an Array
// Approach 3/3: 🔥BEATS 💯%🎯 | 3 Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
// Source: https://leetcode.com/problems/count-good-triplets-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2179 - Count Good Triplets in an Array (Hard)
 *
 * You are given two 0-indexed arrays nums1 and nums2 of length n, both of which are permutations of [0, 1,
 * ..., n - 1].
 *
 * A good triplet is a set of 3 distinct values which are present in increasing order by position both in
 * nums1 and nums2. In other words, if we consider pos1_v as the index of the value v in nums1 and pos2_v as
 * the index of the value v in nums2, then a good triplet will be a set (x, y, z) where 0 <= x, y, z <= n -
 * 1, such that pos1_x < pos1_y < pos1_z and pos2_x < pos2_y < pos2_z.
 *
 * Return the total number of good triplets.
 *
 * Example 1:
 *
 * Input: nums1 = [2,0,1,3], nums2 = [0,1,2,3]
 * Output: 1
 * Explanation:
 * There are 4 triplets (x,y,z) such that pos1_x < pos1_y < pos1_z. They are (2,0,1), (2,0,3), (2,1,3), and
 * (0,1,3).
 * Out of those triplets, only the triplet (0,1,3) satisfies pos2_x < pos2_y < pos2_z. Hence, there is only
 * 1 good triplet.
 *
 * Example 2:
 *
 * Input: nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3]
 * Output: 4
 * Explanation: The 4 good triplets are (4,0,3), (4,0,2), (4,1,3), and (4,1,2).
 *
 * Constraints:
 *
 * - n == nums1.length == nums2.length
 *
 * - 3 <= n <= 10^5
 *
 * - 0 <= nums1[i], nums2[i] <= n - 1
 *
 * - nums1 and nums2 are permutations of [0, 1, ..., n - 1].
 */
public class Solution2179_CountGoodTripletsInAnArray_Approach3 {
    public int goodTriplets(int[] nums1, int[] nums2) {
        List<List<Integer>> result = allCommonSubsequences(nums1, nums2);
        return extractTriplets(result).size();
    }

    private Map<String, Set<List<Integer>>> memo = new HashMap<>();

    private List<List<Integer>> allCommonSubsequences(int[] nums1, int[] nums2) {
        Set<List<Integer>> allSubsequences = dp(nums1, nums2, 0, 0);
        allSubsequences.removeIf(seq -> seq.size() <= 2);
        return new ArrayList<>(allSubsequences);
    }

    private Set<List<Integer>> dp(int[] nums1, int[] nums2, int i, int j) {
        String key = i + "|" + j;
        if (memo.containsKey(key)) return memo.get(key);

        Set<List<Integer>> result = new HashSet<>();

        if (i >= nums1.length || j >= nums2.length) {
            result.add(new ArrayList<>());
        } else {
            if (nums1[i] == nums2[j]) {
                for (List<Integer> subseq : dp(nums1, nums2, i + 1, j + 1)) {
                    List<Integer> newSeq = new ArrayList<>();
                    newSeq.add(nums1[i]);
                    newSeq.addAll(subseq);
                    result.add(newSeq);
                }
            }

            result.addAll(dp(nums1, nums2, i + 1, j));
            result.addAll(dp(nums1, nums2, i, j + 1));
        }

        memo.put(key, result);
        return result;
    }

    private Set<List<Integer>> extractTriplets(List<List<Integer>> subsequences) {
        Set<String> tripletsStr = new HashSet<>();

        for (List<Integer> subseq : subsequences) {
            int n = subseq.size();
            for (int i = 0; i < n - 2; i++) {
                for (int j = i + 1; j < n - 1; j++) {
                    for (int k = j + 1; k < n; k++) {
                        tripletsStr.add(subseq.get(i) + "," + subseq.get(j) + "," + subseq.get(k));
                    }
                }
            }
        }

        Set<List<Integer>> triplets = new HashSet<>();
        for (String s : tripletsStr) {
            List<Integer> triplet = new ArrayList<>();
            for (String val : s.split(",")) {
                triplet.add(Integer.parseInt(val));
            }
            triplets.add(triplet);
        }

        return triplets;
    }
}
