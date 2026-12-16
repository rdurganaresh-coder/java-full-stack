package leetcode.arrays.lc_2293_min_max_game.java;

// Problem: Min Max Game
// Approach 1/1: Min-Max Game Simplified! 🚀 Beats 100% | Two-Pointer + Clean Recursive Code 
// Source: https://leetcode.com/problems/min-max-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2293 - Min Max Game (Easy)
 *
 * You are given a 0-indexed integer array nums whose length is a power of 2.
 *
 * Apply the following algorithm on nums:
 *
 * - Let n be the length of nums. If n == 1, end the process. Otherwise, create a new 0-indexed integer
 * array newNums of length n / 2.
 *
 * - For every even index i where 0 <= i < n / 2, assign the value of newNums[i] as min(nums[2 * i], nums[2
 * * i + 1]).
 *
 * - For every odd index i where 0 <= i < n / 2, assign the value of newNums[i] as max(nums[2 * i], nums[2 *
 * i + 1]).
 *
 * - Replace the array nums with newNums.
 *
 * - Repeat the entire process starting from step 1.
 *
 * Return the last number that remains in nums after applying the algorithm.
 *
 * Example 1:
 *
 * Input: nums = [1,3,5,2,4,8,2,2]
 * Output: 1
 * Explanation: The following arrays are the results of applying the algorithm repeatedly.
 * First: nums = [1,5,4,2]
 * Second: nums = [1,4]
 * Third: nums = [1]
 * 1 is the last remaining number, so we return 1.
 *
 * Example 2:
 *
 * Input: nums = [3]
 * Output: 3
 * Explanation: 3 is already the last remaining number, so we return 3.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1024
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - nums.length is a power of 2.
 */
public class Solution2293_MinMaxGame {
    public int minMaxGame(int[] nums) {
        int n=nums.length;
        //Keeping Two-Pointers "i" and "j" for having consecutive pairs
        int i=0;
        int j=1;
        //NewNums array of half the original length
        int[] newNums = new int[n/2];
        int index=0;
        while(j<n){
            //Check which operation to be performed
            if(index%2==0){
                newNums[index] = Math.min(nums[i],nums[j]);
            }else{
                newNums[index] = Math.max(nums[i],nums[j]);
            }
            index++;
            i=i+2;
            j=j+2;
        }
        //Recusive call on the new reduced array.
        //Base case check : If only one element is left, return it.
        return n==1 ? nums[0] : minMaxGame(newNums);
    }
}
