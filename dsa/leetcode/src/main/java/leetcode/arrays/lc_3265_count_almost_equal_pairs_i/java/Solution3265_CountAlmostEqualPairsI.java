package leetcode.arrays.lc_3265_count_almost_equal_pairs_i.java;

// Problem: Count Almost Equal Pairs I
// Approach 1/1: Beat 100% || Simple Java Solution
// Source: https://leetcode.com/problems/count-almost-equal-pairs-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3265 - Count Almost Equal Pairs I (Medium)
 *
 * You are given an array nums consisting of positive integers.
 *
 * We call two integers x and y in this problem almost equal if both integers can become equal after
 * performing the following operation at most once:
 *
 * - Choose either x or y and swap any two digits within the chosen number.
 *
 * Return the number of indices i and j in nums where i < j such that nums[i] and nums[j] are almost equal.
 *
 * Note that it is allowed for an integer to have leading zeros after performing an operation.
 *
 * Example 1:
 *
 * Input: nums = [3,12,30,17,21]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The almost equal pairs of elements are:
 *
 * - 3 and 30. By swapping 3 and 0 in 30, you get 3.
 *
 * - 12 and 21. By swapping 1 and 2 in 12, you get 21.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1,1]
 *
 * Output: 10
 *
 * Explanation:
 *
 * Every two elements in the array are almost equal.
 *
 * Example 3:
 *
 * Input: nums = [123,231]
 *
 * Output: 0
 *
 * Explanation:
 *
 * We cannot swap any two digits of 123 or 231 to reach the other.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 10^6
 */
public class Solution3265_CountAlmostEqualPairsI {
    public int countPairs(int[] nums) {
        int res=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]) res++;
                else if(func(nums[i],nums[j])) res++;
            }
        }
        return res;
    }

    boolean func(int x,int y){
        int count=0;
        int x1=0,x2=0,y1=0,y2=0;
        while((x>0 || y>0) && count<=2){
            if(x%10 != y%10){
                count++;
                if(count==1){
                    x1=x%10;
                    y1=y%10;
                }else{
                    x2=x%10;
                    y2=y%10;
                }
            }
            x/=10;
            y/=10;
        }

        return ((count==2) && (x2==y1) && (x1==y2));
    }
}
