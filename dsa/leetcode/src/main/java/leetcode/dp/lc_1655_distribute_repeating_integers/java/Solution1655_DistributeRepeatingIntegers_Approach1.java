package leetcode.dp.lc_1655_distribute_repeating_integers.java;

// Problem: Distribute Repeating Integers
// Approach 1/3: 99% Beats || Easy & Simple JAVA Solution
// Source: https://leetcode.com/problems/distribute-repeating-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1655 - Distribute Repeating Integers (Hard)
 *
 * You are given an array of n integers, nums, where there are at most 50 unique values in the array. You
 * are also given an array of m customer order quantities, quantity, where quantity[i] is the amount of
 * integers the i^th customer ordered. Determine if it is possible to distribute nums such that:
 *
 * - The i^th customer gets exactly quantity[i] integers,
 *
 * - The integers the i^th customer gets are all equal, and
 *
 * - Every customer is satisfied.
 *
 * Return true if it is possible to distribute nums according to the above conditions.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4], quantity = [2]
 * Output: false
 * Explanation: The 0^th customer cannot be given two different integers.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,3], quantity = [2]
 * Output: true
 * Explanation: The 0^th customer is given [3,3]. The integers [1,2] are not used.
 *
 * Example 3:
 *
 * Input: nums = [1,1,2,2], quantity = [2,2]
 * Output: true
 * Explanation: The 0^th customer is given [1,1], and the 1st customer is given [2,2].
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i] <= 1000
 *
 * - m == quantity.length
 *
 * - 1 <= m <= 10
 *
 * - 1 <= quantity[i] <= 10^5
 *
 * - There are at most 50 unique values in nums.
 */
public class Solution1655_DistributeRepeatingIntegers_Approach1 {
    public boolean canDistribute(int[] nums, int[] quantity) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        int arr[] = new int[map.size()];
        int j=0;
        for(int i : map.values()){
            arr[j++] = i;
        }

        Arrays.sort(quantity);
        reverse(quantity);

        return helper(0,arr,quantity);

    }

    public boolean helper(int j,int arr[], int quantity[]){
        if(j>=quantity.length){
            return true;
        }

        HashSet<Integer>set = new HashSet<>();
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=quantity[j] && set.add(arr[i])){
                arr[i]-=quantity[j];
                if(helper(j+1,arr,quantity)){
                    return true;
                }
                arr[i]+=quantity[j];
            }
        }
        return false;
    }
    private void reverse(int[] a) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            int t = a[l];
            a[l++] = a[r];
            a[r--] = t;
        }
    }
}
