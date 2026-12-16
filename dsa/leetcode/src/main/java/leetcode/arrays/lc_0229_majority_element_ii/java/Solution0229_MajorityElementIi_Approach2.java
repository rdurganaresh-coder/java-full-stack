package leetcode.arrays.lc_0229_majority_element_ii.java;

// Problem: Majority Element II
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/majority-element-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #229 - Majority Element II (Medium)
 *
 * Given an integer array of size n, find all elements that appear more than n / 3 times.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3]
 * Output: [3]
 *
 * Example 2:
 *
 * Input: nums = [1]
 * Output: [1]
 *
 * Example 3:
 *
 * Input: nums = [1,2]
 * Output: [1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * Follow up: Could you solve the problem in linear time and in O(1) space?
 */
public class Solution0229_MajorityElementIi_Approach2 {
    /**
     * First solution utilizes a hashmap and then does the due diligience of adding the 
     * appropriate values that appear more than n/3 times
     * Runtime O(n) : Space O(n)
     */
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) 
                map.put(nums[i], map.get(nums[i]) + 1);
            else 
                map.put(nums[i], 1);
        }

        for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
            int potentialCandidate = entry.getValue();
            if (potentialCandidate > nums.length / 3)
                res.add(entry.getKey());
        }

        return res;
    }


    /**
     * This is called Boyer-Moore Vote algorithm and the idea here is having candidates 
     * with diff values and two counters. 
     * For each number in the array we see if it equals the candidate and increment the count. 
     * The two numbers left after this process are the majority candidates. 
     * Loop through the array again then make sure that each candidate does indeed have more than n/3 occurrences
     * 
     * Runtime O(n) : Space O(1)
     */
    public List<Integer> majorityElement_2(int[] nums) {
        int candidate1 = 0, candidate2 = 0, count1 = 0, count2 = 0;

        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) {
                candidate1 = num;
                count1++;
            } else if (count2 == 0) {
                candidate2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> res = new ArrayList<>();
        if (count1 > nums.length / 3) res.add(candidate1);
        if (count2 > nums.length / 3) res.add(candidate2);
        return res;
    }
}
