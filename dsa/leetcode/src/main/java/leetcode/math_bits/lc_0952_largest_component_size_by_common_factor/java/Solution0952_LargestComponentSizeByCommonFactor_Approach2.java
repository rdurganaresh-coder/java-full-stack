package leetcode.math_bits.lc_0952_largest_component_size_by_common_factor.java;

// Problem: Largest Component Size by Common Factor
// Approach 2/2: Prime Factorization + Union Find (Union by Rank + Record Size[] + Path Compression) 
// Source: https://leetcode.com/problems/largest-component-size-by-common-factor/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #952 - Largest Component Size by Common Factor (Hard)
 *
 * You are given an integer array of unique positive integers nums. Consider the following graph:
 *
 * - There are nums.length nodes, labeled nums[0] to nums[nums.length - 1],
 *
 * - There is an undirected edge between nums[i] and nums[j] if nums[i] and nums[j] share a common factor
 * greater than 1.
 *
 * Return the size of the largest connected component in the graph.
 *
 * Example 1:
 *
 * Input: nums = [4,6,15,35]
 * Output: 4
 *
 * Example 2:
 *
 * Input: nums = [20,50,9,63]
 * Output: 2
 *
 * Example 3:
 *
 * Input: nums = [2,3,6,7,4,12,21,39]
 * Output: 8
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^4
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - All the values of nums are unique.
 */
public class Solution0952_LargestComponentSizeByCommonFactor_Approach2 {
    public int largestComponentSize(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>(); // Map<factor, Index>: nums[Index] has this factor

        UF uf = new UF(nums.length);
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            for (int fac = 2; fac * fac <= num; fac++) {
                if (num % fac != 0) continue;

                // fac is a factor of num
                // case 1: Union
                if (map.containsKey(fac)) {
                    uf.union(i, map.get(fac));
                }
                // case 2: found new prime factor
                else map.put(fac, i);

                // remove remaing fac of num
                while (num % fac == 0 && num > 0)
                    num /= fac;
            }

            // IMPORTANT! 
            // => can have remaining factor || nums[i] itself is a prime.
            // => prime factor can NOT be 1! Otherwise all nodes are connected.
            if (num > 1) {
                // case 1: Union
                if (map.containsKey(num)) {
                    uf.union(i, map.get(num));
                }
                // case 2: found new prime factor
                else map.put(num, i);
            }
        }

        return uf.maxSize;
    }
}

class UF {
    private int[] lead;
    private int[] size;
    private int[] rank;
    public int maxSize;
    
    public UF(int n) {
        lead = new int[n];
        size = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            lead[i] = i;
            size[i] = 1;
            maxSize = 1;
        }
    }

    private int find(int a) {
        return lead[a] = (lead[a] == a) ? a : find(lead[a]);
    }

    public void union(int a, int b) {
        int atopLead = find(a);
        int btopLead = find(b);
        if (atopLead == btopLead) return;

        // case 1: a's Union joins b's Union
        if (rank[atopLead] < rank[btopLead]) {
            lead[atopLead] = btopLead;
            size[btopLead] += size[atopLead];
            this.maxSize = Math.max(this.maxSize, size[btopLead]);
        }

        // case 2: b's Union joins a's Union
        else {
            lead[btopLead] = atopLead;
            size[atopLead] += size[btopLead];
            this.maxSize = Math.max(this.maxSize, size[atopLead]);
        }

        if (rank[atopLead] == rank[btopLead]) 
            rank[atopLead]++; // b's Union joins a's Union
    }
}
