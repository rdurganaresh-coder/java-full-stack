package leetcode.math_bits.lc_1512_number_of_good_pairs.java;

// Problem: Number of Good Pairs
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/number-of-good-pairs/

import java.util.*;

/*    Brute Force (Method 1)
-----------------------------
  Time Complexity: O(n^2)
  Space Complexity: O(1)
----------------------------*/
/**
 * [PROBLEM STATEMENT]
 * #1512 - Number of Good Pairs (Easy)
 *
 * Given an array of integers nums, return the number of good pairs.
 *
 * A pair (i, j) is called good if nums[i] == nums[j] and i < j.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1,1,3]
 * Output: 4
 * Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1]
 * Output: 6
 * Explanation: Each pair in the array are good.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution1512_NumberOfGoodPairs_Approach2 {
   public int numIdenticalPairs(int[] nums) {
        int i=0,j=0,c=0;     
        for(i=0;i<nums.length;i++){
            for(j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j])
                    c++;;
            }
        }
        return c;
    }
}

/*   Combinations (Method 2)
---------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------------*/
class Solution {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n: nums)
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        int res = 0;
        for(int c : freq.values()){
            res += c*(c-1)/2;    // Combination formula nC2 = n*n(n-1)/2
        }
        return res;    
    }
}

/*         Method 3
----------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------*/
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int res = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n : nums){
            if(freq.containsKey(n)){
                res += freq.get(n);
                freq.put(n, freq.get(n)+1);
            }
            else
                freq.put(n, 1);
        }
        return res;   
    }
}
