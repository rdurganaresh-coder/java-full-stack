package leetcode.trees.lc_0493_reverse_pairs.java;

// Problem: Reverse Pairs
// Approach 2/3: Optimal Solution✅| Merge-Sort Logic & 2 Pointer's Approach🚀| JAVA/C++/Python/JS | O(n log n) Time  
// Source: https://leetcode.com/problems/reverse-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #493 - Reverse Pairs (Hard)
 *
 * Given an integer array nums, return the number of reverse pairs in the array.
 *
 * A reverse pair is a pair (i, j) where:
 *
 * - 0 <= i < j < nums.length and
 *
 * - nums[i] > 2 * nums[j].
 *
 * Example 1:
 *
 * Input: nums = [1,3,2,3,1]
 * Output: 2
 * Explanation: The reverse pairs are:
 * (1, 4) --> nums[1] = 3, nums[4] = 1, 3 > 2 * 1
 * (3, 4) --> nums[3] = 3, nums[4] = 1, 3 > 2 * 1
 *
 * Example 2:
 *
 * Input: nums = [2,4,3,5,1]
 * Output: 3
 * Explanation: The reverse pairs are:
 * (1, 4) --> nums[1] = 4, nums[4] = 1, 4 > 2 * 1
 * (2, 4) --> nums[2] = 3, nums[4] = 1, 3 > 2 * 1
 * (3, 4) --> nums[3] = 5, nums[4] = 1, 5 > 2 * 1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - -2^31 <= nums[i] <= 2^31 - 1
 */
public class Solution0493_ReversePairs_Approach2 {
    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
    private int countPairs(int[] nums, int left, int mid, int right){
        int count = 0;
        int temp = mid + 1;
        for(int i = left; i <= mid; i++){
            while(temp <= right && (long) nums[i] > (long) 2 * nums[temp]){
                temp++;
            }
            count += (temp - (mid + 1));
        }

        return count;
    }

    private int mergeSort(int[] nums, int left, int right){
        if(left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int count = 0;

        count += mergeSort(nums, left, mid);
        count += mergeSort(nums, mid + 1, right);
        count += countPairs(nums, left, mid, right);
        merge(nums, left, mid, right);

        return count;
    }

    private void merge(int[] nums, int left, int mid, int right){
        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while(i <= mid && j <= right){
            if(nums[i] <= nums[j]){
                temp[k] = nums[i];
                i++;
            }
            else {
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while(i <= mid){
            temp[k] = nums[i];
            i++;
            k++;
        }
        while(j <= right){
            temp[k] = nums[j];
            j++;
            k++;
        }

        for(int x = 0; x < temp.length; x++){
            nums[left + x] = temp[x];
        }
    }
}
