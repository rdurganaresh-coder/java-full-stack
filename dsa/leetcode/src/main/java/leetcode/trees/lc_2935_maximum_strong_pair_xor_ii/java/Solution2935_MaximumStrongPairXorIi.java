package leetcode.trees.lc_2935_maximum_strong_pair_xor_ii.java;

// Problem: Maximum Strong Pair XOR II
// Approach 1/1: Easy Java Trie and sliding window solution
// Source: https://leetcode.com/problems/maximum-strong-pair-xor-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2935 - Maximum Strong Pair XOR II (Hard)
 *
 * You are given a 0-indexed integer array nums. A pair of integers x and y is called a strong pair if it
 * satisfies the condition:
 *
 * - |x - y| <= min(x, y)
 *
 * You need to select two integers from nums such that they form a strong pair and their bitwise XOR is the
 * maximum among all strong pairs in the array.
 *
 * Return the maximum XOR value out of all possible strong pairs in the array nums.
 *
 * Note that you can pick the same integer twice to form a pair.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 7
 * Explanation: There are 11 strong pairs in the array nums: (1, 1), (1, 2), (2, 2), (2, 3), (2, 4), (3, 3),
 * (3, 4), (3, 5), (4, 4), (4, 5) and (5, 5).
 * The maximum XOR possible from these pairs is 3 XOR 4 = 7.
 *
 * Example 2:
 *
 * Input: nums = [10,100]
 * Output: 0
 * Explanation: There are 2 strong pairs in the array nums: (10, 10) and (100, 100).
 * The maximum XOR possible from these pairs is 10 XOR 10 = 0 since the pair (100, 100) also gives 100 XOR
 * 100 = 0.
 *
 * Example 3:
 *
 * Input: nums = [500,520,2500,3000]
 * Output: 1020
 * Explanation: There are 6 strong pairs in the array nums: (500, 500), (500, 520), (520, 520), (2500,
 * 2500), (2500, 3000) and (3000, 3000).
 * The maximum XOR possible from these pairs is 500 XOR 520 = 1020 since the only other non-zero XOR value
 * is 2500 XOR 3000 = 636.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - 1 <= nums[i] <= 2^20 - 1
 */
public class Solution2935_MaximumStrongPairXorIi {
    class Trie{
        int val;
        Trie[] child;
        int ct;

        public Trie(){
            this.val = -1;
            this.child = new Trie[2];
            this.ct = 0;
        }
    }

    Trie root;

    private void add(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;

            if(node.child[bit] == null){
                node.child[bit] = new Trie();
            }
 
            node = node.child[bit];
            node.ct++;
        }

        node.val = val;
    }

    private void remove(int val){
        Trie node = root;
    
        for(int i = 31; i >= 0; i--){
            int bit = (val >> i) & 1;

            node.child[bit].ct--;

            if(node.child[bit].ct == 0){
                node.child[bit] = null;
                break;
            }
            
            node = node.child[bit];
        }
    }

    private int getMax(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;
            int invBit = (bit == 0) ? 1 : 0;

            if(node.child[invBit] != null){
                node = node.child[invBit];
            }
            else{
                node = node.child[bit];
            }
        }

        return node.val;
    }

    public int maximumStrongPairXor(int[] nums) {
        root = new Trie();
        Arrays.sort(nums);

        int ans = 0;

        int lo = 0, i = 0, hi = 0;

        while(i < nums.length){
            while(hi < nums.length && nums[hi] <= 2*nums[i]){
                add(nums[hi++]);
            }

            while(lo < nums.length && nums[i] > 2*nums[lo]){
                remove(nums[lo++]);
            }

            ans = Math.max(ans, nums[i] ^ getMax(nums[i]));
            i++;
        }

        return ans;
    }
}
