package leetcode.heaps.lc_0347_top_k_frequent_elements.java;

// Problem: Top K Frequent Elements
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/top-k-frequent-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #347 - Top K Frequent Elements (Medium)
 *
 * Given an integer array nums and an integer k, return the k most frequent elements. You may return the
 * answer in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,2,2,3], k = 2
 *
 * Output: [1,2]
 *
 * Example 2:
 *
 * Input: nums = [1], k = 1
 *
 * Output: [1]
 *
 * Example 3:
 *
 * Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
 *
 * Output: [1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - k is in the range [1, the number of unique elements in the array].
 *
 * - It is guaranteed that the answer is unique.
 *
 * Follow up: Your algorithm's time complexity must be better than O(n log n), where n is the array's size.
 */
public class Solution0347_TopKFrequentElements_Approach2 {
    public int partition(int left, int right, int pivot_index) {
        int pivot_frequency = count.get(unique[pivot_index]);
        // 1. Move the pivot to the end
        swap(pivot_index, right);
        int store_index = left;
    
        // 2. Move all less frequent elements to the left
        for (int i = left; i <= right; i++) {
            if (count.get(unique[i]) < pivot_frequency) {
                swap(store_index, i);
                store_index++;
            }
        }
    
        // 3. Move the pivot to its final place
        swap(store_index, right);
    
        return store_index;
    }
}
