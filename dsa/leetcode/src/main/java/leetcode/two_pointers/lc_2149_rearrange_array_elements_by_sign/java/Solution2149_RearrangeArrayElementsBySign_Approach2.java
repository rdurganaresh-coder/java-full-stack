package leetcode.two_pointers.lc_2149_rearrange_array_elements_by_sign.java;

// Problem: Rearrange Array Elements by Sign
// Approach 2/2: Interview Approach - Follow Up Question
// Source: https://leetcode.com/problems/rearrange-array-elements-by-sign/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2149 - Rearrange Array Elements by Sign (Medium)
 *
 * You are given a 0-indexed integer array nums of even length consisting of an equal number of positive and
 * negative integers.
 *
 * You should return the array of nums such that the array follows the given conditions:
 *
 * - Every consecutive pair of integers have opposite signs.
 *
 * - For all integers with the same sign, the order in which they were present in nums is preserved.
 *
 * - The rearranged array begins with a positive integer.
 *
 * Return the modified array after rearranging the elements to satisfy the aforementioned conditions.
 *
 * Example 1:
 *
 * Input: nums = [3,1,-2,-5,2,-4]
 * Output: [3,-2,1,-5,2,-4]
 * Explanation:
 * The positive integers in nums are [3,1,2]. The negative integers are [-2,-5,-4].
 * The only possible way to rearrange them such that they satisfy all conditions is [3,-2,1,-5,2,-4].
 * Other ways such as [1,-2,2,-5,3,-4], [3,1,2,-2,-5,-4], [-2,3,-5,1,-4,2] are incorrect because they do not
 * satisfy one or more conditions.
 *
 * Example 2:
 *
 * Input: nums = [-1,1]
 * Output: [1,-1]
 * Explanation:
 * 1 is the only positive integer and -1 the only negative integer in nums.
 * So nums is rearranged to [1,-1].
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 2 * 10^5
 *
 * - nums.length is even
 *
 * - 1 <= |nums[i]| <= 10^5
 *
 * - nums consists of equal number of positive and negative integers.
 *
 * It is not required to do the modifications in-place.
 */
public class Solution2149_RearrangeArrayElementsBySign_Approach2 {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> pos = new ArrayList();
        List<Integer> neg = new ArrayList();
        
        for(int x: nums) {
            if(x >= 0) pos.add(x);
            else neg.add(x);
        }

        for(int i=0;i<nums.length;i++) {
            if(i%2 == 0) {
                nums[i] = pos.get(i/2);
            } else {
                nums[i] = neg.get(i/2);
            }
        }

        return nums;
    }
}
