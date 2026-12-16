package leetcode.arrays.lc_2605_form_smallest_number_from_two_digit_arrays.java;

// Problem: Form Smallest Number From Two Digit Arrays
// Approach 1/2: Java✅ || HashSet || 1ms🫡
// Source: https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2605 - Form Smallest Number From Two Digit Arrays (Easy)
 *
 * Given two arrays of unique digits nums1 and nums2, return the smallest number that contains at least one
 * digit from each array.
 *
 * Example 1:
 *
 * Input: nums1 = [4,1,3], nums2 = [5,7]
 * Output: 15
 * Explanation: The number 15 contains the digit 1 from nums1 and the digit 5 from nums2. It can be proven
 * that 15 is the smallest number we can have.
 *
 * Example 2:
 *
 * Input: nums1 = [3,5,2,6], nums2 = [3,1,7]
 * Output: 3
 * Explanation: The number 3 contains the digit 3 which exists in both arrays.
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 9
 *
 * - 1 <= nums1[i], nums2[i] <= 9
 *
 * - All digits in each array are unique.
 */
public class Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1 {
    public int minNumber(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        boolean inter = false;
        int min1 = 10;
        int min2 = 10;
        for(int x : nums1){
            set.add(x);
            min1 = Math.min(min1,x);
        }
        int min = 10;
        for(int y : nums2){
            if(set.contains(y)){
                inter = true;
                min = Math.min(min,y);
            }
            min2 = Math.min(min2,y);
        }
        if(inter){
            return min;
        }
        return min1<min2?(min1*10)+min2:(min2*10)+min1;
    }
}
