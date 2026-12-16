package leetcode.arrays.lc_2605_form_smallest_number_from_two_digit_arrays.java;

// Problem: Form Smallest Number From Two Digit Arrays
// Approach 2/2: 2 Solutions | Brute | Optimal [constant space] |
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
public class Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2 {
    public int minNumber(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        String sb = String.valueOf(nums1[0]) + String.valueOf(nums2[0]);

        int len1 = nums1.length;
        int len2 = nums2.length;
        if(len1 > len2) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        Set<Integer> set = new HashSet<>();
        for(int element : nums1) {
            set.add(element);
        }

        ArrayList<Integer> dups = new ArrayList<>();
        for(int element : nums2) {
            if(set.contains(element)) {
                return element;
            }
        }

        return sb.charAt(0) > sb.charAt(1) ? helperMethod_swap(sb.charAt(0), sb.charAt(1)) :
               Integer.parseInt(sb);
    }

    public int helperMethod_swap(char c1, char c2) {
        String temp = String.valueOf(c2) + String.valueOf(c1);
        return Integer.parseInt(temp);
    }

}
