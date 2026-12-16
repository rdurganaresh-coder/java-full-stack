package leetcode.heaps.lc_1985_find_the_kth_largest_integer_in_the_array.java;

// Problem: Find the Kth Largest Integer in the Array
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/

import java.util.*;

// Min Heap comparator for reverse priority queue
class StringNumberComparartor implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return (s1.length() - s2.length());
        }
        int len = s1.length();
        for(int i=0; i<len; i++) {
            char c1 = s1.charAt(i), c2 = s2.charAt(i);
            if(c1 == c2) { continue; }
            return (c1 - c2);
        }
        return 0;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #1985 - Find the Kth Largest Integer in the Array (Medium)
 *
 * You are given an array of strings nums and an integer k. Each string in nums represents an integer
 * without leading zeros.
 *
 * Return the string that represents the k^th largest integer in nums.
 *
 * Note: Duplicate numbers should be counted distinctly. For example, if nums is ["1","2","2"], "2" is the
 * first largest integer, "2" is the second-largest integer, and "1" is the third-largest integer.
 *
 * Example 1:
 *
 * Input: nums = ["3","6","7","10"], k = 4
 * Output: "3"
 * Explanation:
 * The numbers in nums sorted in non-decreasing order are ["3","6","7","10"].
 * The 4^th largest integer in nums is "3".
 *
 * Example 2:
 *
 * Input: nums = ["2","21","12","1"], k = 3
 * Output: "2"
 * Explanation:
 * The numbers in nums sorted in non-decreasing order are ["1","2","12","21"].
 * The 3^rd largest integer in nums is "2".
 *
 * Example 3:
 *
 * Input: nums = ["0","0"], k = 2
 * Output: "0"
 * Explanation:
 * The numbers in nums sorted in non-decreasing order are ["0","0"].
 * The 2^nd largest integer in nums is "0".
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 10^4
 *
 * - 1 <= nums[i].length <= 100
 *
 * - nums[i] consists of only digits.
 *
 * - nums[i] will not have any leading zeros.
 */
public class Solution1985_FindTheKthLargestIntegerInTheArray_Approach2 {
    public String kthLargestNumber(String[] nums, int k) {
        // Reverse pq to store only k elements [i.e. Min Heap]
        PriorityQueue<String> pq = new PriorityQueue<>(new StringNumberComparartor());

        for(String numStr: nums) {
            pq.add(numStr);
            if(pq.size() > k) {
                pq.remove();
            }
        }

        return pq.peek();
    }
}
