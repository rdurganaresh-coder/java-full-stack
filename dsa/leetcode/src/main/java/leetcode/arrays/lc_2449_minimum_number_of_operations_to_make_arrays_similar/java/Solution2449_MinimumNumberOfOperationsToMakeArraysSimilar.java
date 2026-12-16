package leetcode.arrays.lc_2449_minimum_number_of_operations_to_make_arrays_similar.java;

// Problem: Minimum Number of Operations to Make Arrays Similar
// Approach 1/1: SLOVE THIS USING ARRAYLIST - EASY SIMPLE JAVA!
// Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2449 - Minimum Number of Operations to Make Arrays Similar (Hard)
 *
 * You are given two positive integer arrays nums and target, of the same length.
 *
 * In one operation, you can choose any two distinct indices i and j where 0 <= i, j < nums.length and:
 *
 * - set nums[i] = nums[i] + 2 and
 *
 * - set nums[j] = nums[j] - 2.
 *
 * Two arrays are considered to be similar if the frequency of each element is the same.
 *
 * Return the minimum number of operations required to make nums similar to target. The test cases are
 * generated such that nums can always be similar to target.
 *
 * Example 1:
 *
 * Input: nums = [8,12,6], target = [2,14,10]
 * Output: 2
 * Explanation: It is possible to make nums similar to target in two operations:
 * - Choose i = 0 and j = 2, nums = [10,12,4].
 * - Choose i = 1 and j = 2, nums = [10,14,2].
 * It can be shown that 2 is the minimum number of operations needed.
 *
 * Example 2:
 *
 * Input: nums = [1,2,5], target = [4,1,3]
 * Output: 1
 * Explanation: We can make nums similar to target in one operation:
 * - Choose i = 1 and j = 2, nums = [1,4,3].
 *
 * Example 3:
 *
 * Input: nums = [1,1,1,1,1], target = [1,1,1,1,1]
 * Output: 0
 * Explanation: The array nums is already similiar to target.
 *
 * Constraints:
 *
 * - n == nums.length == target.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i], target[i] <= 10^6
 *
 * - It is possible to make nums similar to target.
 */
public class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar {
    public static long makeSimilar(int[] nums, int[] target) {
        
    	Arrays.sort(nums);
    	Arrays.sort(target);
    	
    	ArrayList<Integer> evenNums =  new ArrayList<Integer>();
    	ArrayList<Integer> oddNums =  new ArrayList<Integer>();
    	ArrayList<Integer> evenTarget =  new ArrayList<Integer>();
    	ArrayList<Integer> oddTarget =  new ArrayList<Integer>();

    	
    	for (int i = 0; i < nums.length; i++) {
			
    		if(nums[i] % 2 == 0) {
    			evenNums.add(nums[i]);
    		}else {
    			oddNums.add(nums[i]);
    		}
    		
		}
    	
    	
    	for (int i = 0; i < target.length; i++) {
			
    		if(target[i] % 2 == 0) {
    			evenTarget.add(target[i]);
    		}else {
    			oddTarget.add(target[i]);
    		}
    		
		}
    	
        long count = 0;
    	
    	for (int i = 0; i < evenNums.size(); i++) {
			count += Math.abs(evenNums.get(i) - evenTarget.get(i)) / 2;
		}
    	
    	for (int i = 0; i < oddNums.size(); i++) {
			count += Math.abs(oddNums.get(i) - oddTarget.get(i)) / 2;
		}
    	
    	
    	return count / 2;
    }
}
