package leetcode.binary_search.lc_3134_find_the_median_of_the_uniqueness_array.java;

// Problem: Find the Median of the Uniqueness Array
// Approach 1/3: Binary Search + Sliding Window - O(Nlog(N))
// Source: https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/

import java.util.*;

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
public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach1 {
    long atMost(int k, int[] nums){
        int i = 0, unqNums = 0;
        long res = 0;
        Map<Integer, Integer> count = new HashMap();
        for(int j = 0; j < nums.length; j++){
            int cNum = nums[j];
            //updates count
            count.put(cNum, count.getOrDefault(cNum, 0) + 1);
            if(count.get(cNum) == 1){
                unqNums++;
            }
            //move i to reach valid space
            while(unqNums > k){
                int startNum = nums[i];
                count.put(startNum, count.get(startNum) - 1);
                if(count.get(startNum) == 0){
                    unqNums--;
                }
                i++;
            }
            //count of subArrays ending at j = (j - i + 1)
            res += j - i + 1;
        }
        return res;

    }
    boolean check(int mid, int[] nums, int length, long totalElements){
        //total Number of sub arrays, so total number of entries in the 
        //uniquness array
        long nOfSubAsWthAtmKUnqNums = atMost(mid, nums);
        if(nOfSubAsWthAtmKUnqNums * 2 >= totalElements) return true;
        return false;
    }
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long totalElements = (long)(n) * (n + 1) / 2;
        //search space, number of unique elements will be in the range 1 to n.
        int low = 1, hi = n;
        while(low < hi){
            //k of our calculation
            int mid = low + (hi - low) / 2;
            if(check(mid, nums, n, totalElements)){
                hi = mid;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }
}
