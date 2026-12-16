package leetcode.math_bits.lc_3470_permutations_iv.java;

// Problem: Permutations IV
// Approach 2/3: 100% beats! 12 ms runtime, done using maths.
// Source: https://leetcode.com/problems/permutations-iv/

import java.util.*;

import java.math.BigInteger;
/**
 * [PROBLEM STATEMENT]
 * #3470 - Permutations IV (Hard)
 *
 * Given two integers, n and k, an alternating permutation is a permutation of the first n positive integers
 * such that no two adjacent elements are both odd or both even.
 *
 * Return the k-th alternating permutation sorted in lexicographical order. If there are fewer than k valid
 * alternating permutations, return an empty list.
 *
 * Example 1:
 *
 * Input: n = 4, k = 6
 *
 * Output: [3,4,1,2]
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2, 3, 4] are:
 *
 * - [1, 2, 3, 4]
 *
 * - [1, 4, 3, 2]
 *
 * - [2, 1, 4, 3]
 *
 * - [2, 3, 4, 1]
 *
 * - [3, 2, 1, 4]
 *
 * - [3, 4, 1, 2]  6th permutation
 *
 * - [4, 1, 2, 3]
 *
 * - [4, 3, 2, 1]
 *
 * Since k = 6, we return [3, 4, 1, 2].
 *
 * Example 2:
 *
 * Input: n = 3, k = 2
 *
 * Output: [3,2,1]
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2, 3] are:
 *
 * - [1, 2, 3]
 *
 * - [3, 2, 1]  2nd permutation
 *
 * Since k = 2, we return [3, 2, 1].
 *
 * Example 3:
 *
 * Input: n = 2, k = 3
 *
 * Output: []
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2] are:
 *
 * - [1, 2]
 *
 * - [2, 1]
 *
 * There are only 2 alternating permutations, but k = 3, which is out of range. Thus, we return an empty list [].
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - 1 <= k <= 10^15
 */
public class Solution3470_PermutationsIv_Approach2 {
    // int count = 0;
    // public void helper(int[] nums,int idx, boolean[] freq, long k){
    //     if(idx == nums.length){
    //         count++;
    //         return ;
    //     }

    //     for(int i=1; i<freq.length; i++){
    //         if (!freq[i] && (idx == 0 || (i + nums[idx - 1]) % 2 == 1)){
    //             freq[i] = true;
    //             nums[idx] = i;
    //             helper(nums, idx+1, freq, k);
    //             if(count == k)
    //                 return;
    //             freq[i] = false;
    //             nums[idx] = 0;
    //         }
    //     }
    // }






    private HashMap<Integer, BigInteger> factMemo = new HashMap<>();

    public BigInteger fact(int n) {
        if (n <= 1) return BigInteger.ONE;
        if (factMemo.containsKey(n)) return factMemo.get(n);
        BigInteger res = BigInteger.valueOf(n).multiply(fact(n - 1));
        factMemo.put(n, res);
        return res;
    }

    public int[] permute(int n, long k) {
        int[] res = new int[n];
        int idx = 0;
        boolean[] available = new boolean[n + 1];
        int even = n / 2, odd = (n + 1) / 2;
        int prev = 0, count = n;
        
        while (count > 0) {
            int num = 1;
            boolean selected = false;
            
            while (!selected && num <= n) {
                if (!available[num] && (prev == 0 || (prev + num) % 2 == 1) && (num % 2 == 0 ? even >= odd : even <= odd)) {
                    BigInteger total = fact(count / 2).multiply(fact((count - 1) / 2));
                    
                    if (BigInteger.valueOf(k).compareTo(total) > 0) {
                        k -= total.longValue();
                    } else {
                        prev = num;
                        available[num] = true;
                        selected = true;
                        if (num % 2 == 0) even--;
                        else odd--;
                        res[idx++] = num;
                    }
                }
                num++;
            }
            
            if (!selected) return new int[]{};
            count--;
        }
    
        return res;
    }



}
