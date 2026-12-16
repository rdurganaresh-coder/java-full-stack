package leetcode.arrays.lc_1775_equal_sum_arrays_with_minimum_number_of_operations.java;

// Problem: Equal Sum Arrays With Minimum Number of Operations
// Approach 1/1: Java Sorting and Greedy Approach, Easy Understandable
// Source: https://leetcode.com/problems/equal-sum-arrays-with-minimum-number-of-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1775 - Equal Sum Arrays With Minimum Number of Operations (Medium)
 *
 * You are given two arrays of integers nums1 and nums2, possibly of different lengths. The values in the
 * arrays are between 1 and 6, inclusive.
 *
 * In one operation, you can change any integer's value in any of the arrays to any value between 1 and 6,
 * inclusive.
 *
 * Return the minimum number of operations required to make the sum of values in nums1 equal to the sum of
 * values in nums2. Return -1 if it is not possible to make the sum of the two arrays equal.
 *
 * Example 1:
 *
 * Input: nums1 = [1,2,3,4,5,6], nums2 = [1,1,2,2,2,2]
 * Output: 3
 * Explanation: You can make the sums of nums1 and nums2 equal with 3 operations. All indices are 0-indexed.
 * - Change nums2[0] to 6. nums1 = [1,2,3,4,5,6], nums2 = [6,1,2,2,2,2].
 * - Change nums1[5] to 1. nums1 = [1,2,3,4,5,1], nums2 = [6,1,2,2,2,2].
 * - Change nums1[2] to 2. nums1 = [1,2,2,4,5,1], nums2 = [6,1,2,2,2,2].
 *
 * Example 2:
 *
 * Input: nums1 = [1,1,1,1,1,1,1], nums2 = [6]
 * Output: -1
 * Explanation: There is no way to decrease the sum of nums1 or to increase the sum of nums2 to make them equal.
 *
 * Example 3:
 *
 * Input: nums1 = [6,6], nums2 = [1]
 * Output: 3
 * Explanation: You can make the sums of nums1 and nums2 equal with 3 operations. All indices are 0-indexed.
 * - Change nums1[0] to 2. nums1 = [2,6], nums2 = [1].
 * - Change nums1[1] to 2. nums1 = [2,2], nums2 = [1].
 * - Change nums2[0] to 4. nums1 = [2,2], nums2 = [4].
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 10^5
 *
 * - 1 <= nums1[i], nums2[i] <= 6
 */
public class Solution1775_EqualSumArraysWithMinimumNumberOfOperations {
    public int minOperations(int[] nums1, int[] nums2) {
        int sum1=0,sum2=0;
        for(int i:nums1) sum1+=i;
        for(int j:nums2) sum2+=j;
        if(nums1.length>nums2.length*6 || nums2.length>nums1.length*6){
            return -1;
        }
        if(sum1==sum2) return 0;
        int ope=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        if(sum1<sum2){
            int i=0,j=nums2.length-1;
            while(sum1!=sum2){
                if(j>=0 && nums2[j]-Math.max(1,nums2[j]+sum1-sum2)>=Math.min(6,nums1[i]+sum2-sum1)-nums1[i]){
                    int p=nums2[j];
                    nums2[j]=Math.max(1,nums2[j]+(sum1-sum2));
                    sum2+=nums2[j]-p;
                    j--;
                }
                else{
                    int p=nums1[i];
                    nums1[i]=Math.min(6,nums1[i]+sum2-sum1);
                    sum1+=nums1[i]-p;
                    i++;
                }
                ope++;
            }
        }
        else{
            int i=nums1.length-1,j=0;
            while(sum1!=sum2){
                 if(i>=0 && nums1[i]-Math.max(1,nums1[i]+sum2-sum1)>=Math.min(6,nums2[j]+sum1-sum2)-nums2[j]){
                    int p=nums1[i];
                    nums1[i]=Math.max(1,nums1[i]+sum2-sum1);
                    sum1+=nums1[i]-p;
                    i--;
                }
                else{
                    int p=nums2[j];
                    nums2[j]=Math.min(6,nums2[j]+sum1-sum2);
                    sum2+=nums2[j]-p;
                    j++;
                }
                ope++;
            }
        }
        return ope;
    }
}
