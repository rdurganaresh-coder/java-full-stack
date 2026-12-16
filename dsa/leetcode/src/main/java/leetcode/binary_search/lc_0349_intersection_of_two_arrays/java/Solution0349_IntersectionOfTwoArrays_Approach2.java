package leetcode.binary_search.lc_0349_intersection_of_two_arrays.java;

// Problem: Intersection of Two Arrays
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/intersection-of-two-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #349 - Intersection of Two Arrays (Easy)
 *
 * Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the
 * result must be unique and you may return the result in any order.
 *
 * Example 1:
 *
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2]
 *
 * Example 2:
 *
 * Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * Output: [9,4]
 * Explanation: [4,9] is also accepted.
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 1000
 *
 * - 0 <= nums1[i], nums2[i] <= 1000
 */
public class Solution0349_IntersectionOfTwoArrays_Approach2 {
  public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> set1 = new HashSet<>();
    for (Integer n : nums1) {
        set1.add(n);
    } 
    Set<Integer> set2 = new HashSet<>();
    for (Integer n : nums2) {
        set2.add(n);
    }
    set1.retainAll(set2);
    int[] output = new int[set1.size()];
    int idx = 0;
    for (int s : set1) {
        output[idx++] = s;
    }
    return output;
  }
}
