package leetcode.binary_search.lc_3134_find_the_median_of_the_uniqueness_array.java;

// Problem: Find the Median of the Uniqueness Array
// Approach 3/3: java easy binary search+2 pointer
// Source: https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/

import java.util.*;

import java.util.HashMap;

/**
 * [PROBLEM STATEMENT]
 * #3134 - Find the Median of the Uniqueness Array (Hard)
 *
 * You are given an integer array nums. The uniqueness array of nums is the sorted array that contains the
 * number of distinct elements of all the subarrays of nums. In other words, it is a sorted array consisting
 * of distinct(nums[i..j]), for all 0 <= i <= j < nums.length.
 *
 * Here, distinct(nums[i..j]) denotes the number of distinct elements in the subarray that starts at index i
 * and ends at index j.
 *
 * Return the median of the uniqueness array of nums.
 *
 * Note that the median of an array is defined as the middle element of the array when it is sorted in non-
 * decreasing order. If there are two choices for a median, the smaller of the two values is taken.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The uniqueness array of nums is [distinct(nums[0..0]), distinct(nums[1..1]), distinct(nums[2..2]),
 * distinct(nums[0..1]), distinct(nums[1..2]), distinct(nums[0..2])] which is equal to [1, 1, 1, 2, 2, 3].
 * The uniqueness array has a median of 1. Therefore, the answer is 1.
 *
 * Example 2:
 *
 * Input: nums = [3,4,3,4,5]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The uniqueness array of nums is [1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3]. The uniqueness array has a
 * median of 2. Therefore, the answer is 2.
 *
 * Example 3:
 *
 * Input: nums = [4,3,5,4]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The uniqueness array of nums is [1, 1, 1, 1, 2, 2, 2, 3, 3, 3]. The uniqueness array has a median of 2.
 * Therefore, the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach3 {
    public long countSubbarrays(int nums[], int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long cnt = 0; // Use long to prevent overflow
        int i = 0;

        for (int j = 0; j < nums.length; j++) {
            int curr = nums[j];
            map.put(curr, map.getOrDefault(curr, 0) + 1);

            while (map.size() > k) {
                int c = nums[i++];
                map.put(c, map.get(c) - 1);
                if (map.get(c) == 0) {
                    map.remove(c);
                }
            }
            cnt += (j - i + 1); 
        }
        return cnt;
    }

    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long s = (long) n * (n + 1) / 2;  
        int low = 1, high = nums.length, ans = 0;  

        while (low <= high) {
            int mid = (low + high) / 2;
            long cnt = countSubbarrays(nums, mid);

            if (cnt * 2 >= s) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution3134_FindTheMedianOfTheUniquenessArray_Approach3();
        int[] nums = {1, 2, 3, 1, 2, 3};
        System.out.println(sol.medianOfUniquenessArray(nums)); // Example test
    }
}
