package leetcode.math_bits.lc_0060_permutation_sequence.java;

// Problem: Permutation Sequence
// Approach 1/2: Mathematical Approach |⚡CLEAN CODE⚡| ✅✅BEATS 94.83%🍨| 🗝️ EASY EXPLANATION🧊 |
// Source: https://leetcode.com/problems/permutation-sequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #60 - Permutation Sequence (Hard)
 *
 * The set [1, 2, 3, ..., n] contains a total of n! unique permutations.
 *
 * By listing and labeling all of the permutations in order, we get the following sequence for n = 3:
 *
 * - "123"
 *
 * - "132"
 *
 * - "213"
 *
 * - "231"
 *
 * - "312"
 *
 * - "321"
 *
 * Given n and k, return the k^th permutation sequence.
 *
 * Example 1:
 *
 * Input: n = 3, k = 3
 * Output: "213"
 *
 * Example 2:
 *
 * Input: n = 4, k = 9
 * Output: "2314"
 *
 * Example 3:
 *
 * Input: n = 3, k = 1
 * Output: "123"
 *
 * Constraints:
 *
 * - 1 <= n <= 9
 *
 * - 1 <= k <= n!
 */
public class Solution0060_PermutationSequence_Approach1 {
    public String getPermutation(int n, int k) {
      List<Integer> list=new ArrayList<>();
      int fact=1;
      for(int i=1;i<=n;i++){
            fact*=i;
            list.add(i);
      }  
      fact/=n;
      k-=1;
      StringBuilder sb=new StringBuilder();
      while(true){
        sb.append(list.get(k / fact));
        list.remove(k / fact);
        if(list.size() == 0)break;
        k%=fact;
        fact/=list.size();
      }
      return String.valueOf(sb);
    }
}
