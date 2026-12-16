package leetcode.math_bits.lc_3158_find_the_xor_of_numbers_which_appear_twice.java;

// Problem: Find the XOR of Numbers Which Appear Twice
// Approach 2/2: 3 Approches:  2 Pass | 1 Pass | 1 Pass + constant space
// Source: https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3158 - Find the XOR of Numbers Which Appear Twice (Easy)
 *
 * You are given an array nums, where each number in the array appears either once or twice.
 *
 * Return the bitwise XOR of all the numbers that appear twice in the array, or 0 if no number appears twice.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,3]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only number that appears twice in nums is 1.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No number appears twice in nums.
 *
 * Example 3:
 *
 * Input: nums = [1,2,2,1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Numbers 1 and 2 appeared twice. 1 XOR 2 == 3.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - 1 <= nums[i] <= 50
 *
 * - Each number in nums appears either once or twice.
 */
public class Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2 {
    public int duplicateNumbersXOR(int[] nums) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for(int element : nums) {
            hashMap.put(element, hashMap.getOrDefault(element,0) + 1);
        }
        int result = 0;
        for(Map.Entry<Integer, Integer> map : hashMap.entrySet()) {
            int key = map.getKey();
            int val = map.getValue();

            if(val == 2) {
                result ^= key;
            }
        }

        return result;
    }
}
