package leetcode.math_bits.lc_0952_largest_component_size_by_common_factor.java;

// Problem: Largest Component Size by Common Factor
// Approach 1/2: Largest Component Size by Common Factor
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
public class Solution0952_LargestComponentSizeByCommonFactor_Approach1 {
    public int largestComponentSize(int[] nums) {
        int max = 100001;
        DSU dsu = new DSU(max);

        for (int num : nums) {
            // Factorization
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    dsu.union(num, i);
                    dsu.union(num, num / i);
                }
            }
        }

        // Count components
        Map<Integer, Integer> count = new HashMap<>();
        int maxSize = 0;

        for (int num : nums) {
            int root = dsu.find(num);
            count.put(root, count.getOrDefault(root, 0) + 1);
            maxSize = Math.max(maxSize, count.get(root));
        }

        return maxSize;
    }
}

class DSU {
    int[] parent;

    public DSU(int size) {
        parent = new int[size];
        for (int i = 0; i < size; i++) {
            parent[i] = i;
        }
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa != pb) {
            parent[pa] = pb;
        }
    }
}
