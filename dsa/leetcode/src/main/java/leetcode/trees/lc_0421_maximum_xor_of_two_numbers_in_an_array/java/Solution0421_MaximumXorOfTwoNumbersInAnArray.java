package leetcode.trees.lc_0421_maximum_xor_of_two_numbers_in_an_array.java;

// Problem: Maximum XOR of Two Numbers in an Array
// Approach 1/1: 94% Beats | Easy & Simple JAVA Solution
// Source: https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #421 - Maximum XOR of Two Numbers in an Array (Medium)
 *
 * Given an integer array nums, return the maximum result of nums[i] XOR nums[j], where 0 <= i <= j < n.
 *
 * Example 1:
 *
 * Input: nums = [3,10,5,25,2,8]
 * Output: 28
 * Explanation: The maximum result is 5 XOR 25 = 28.
 *
 * Example 2:
 *
 * Input: nums = [14,70,53,83,49,91,36,80,92,51,66,70]
 * Output: 127
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^5
 *
 * - 0 <= nums[i] <= 2^31 - 1
 */
public class Solution0421_MaximumXorOfTwoNumbersInAnArray {
    public int findMaximumXOR(int[] nums) {
        Trie t = new Trie();
		for(int i : nums) {
			t.add(i);
		}
		
		int ans = 0;
		
		for(int i : nums) {
			ans =Math.max(ans, t.getMaxXor(i));
		}

        return ans;
    }

    static class Trie{
		class Node{
			Node one;
			Node zero;
		}
		
		private Node root = new Node();
		
		public void add(int val) {
			Node curr=root;
			for(int i=31;i>=0;i--) {
				int mask = (1<<i);
				int bit = val & mask;
				if(bit!=0) {
					if(curr.one!=null) {
						curr=curr.one;
					}
					else {
						Node nn = new Node();
						curr.one=nn;
						curr=nn;
					}
				}
				else{
					if(curr.zero!=null) {
						curr=curr.zero;
					}
					else {
						Node nn = new Node();
						curr.zero=nn;
						curr=nn;
					}
				}
			}
		}
		
		public int getMaxXor(int x) {
			Node curr = root;
			int ans=0;
			for(int i=31;i>=0;i--) {
				int mask = (1<<i);
				int bit = x & mask;
				if(bit==0) {
					if(curr.one!=null) {
						ans = ans|(1<<i);
						curr = curr.one;
					}
					else {
						curr=curr.zero;
					}
				}
				else {
					if(curr.zero!=null) {
						ans = ans|(1<<i);
						curr = curr.zero;
					}
					else {
						curr = curr.one;
					}	
				}	
			}
			return ans;
		}
	}
}
