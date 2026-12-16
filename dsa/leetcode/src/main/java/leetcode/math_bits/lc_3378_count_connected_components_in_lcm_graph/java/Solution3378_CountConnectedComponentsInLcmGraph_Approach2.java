package leetcode.math_bits.lc_3378_count_connected_components_in_lcm_graph.java;

// Problem: Count Connected Components in LCM Graph
// Approach 2/2:  union by multiples, handle co-prime for transitive multiples
// Source: https://leetcode.com/problems/count-connected-components-in-lcm-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3378 - Count Connected Components in LCM Graph (Hard)
 *
 * You are given an array of integers nums of size n and a positive integer threshold.
 *
 * There is a graph consisting of n nodes with the i^th node having a value of nums[i]. Two nodes i and j in
 * the graph are connected via an undirected edge if lcm(nums[i], nums[j]) <= threshold.
 *
 * Return the number of connected components in this graph.
 *
 * A connected component is a subgraph of a graph in which there exists a path between any two vertices, and
 * no vertex of the subgraph shares an edge with a vertex outside of the subgraph.
 *
 * The term lcm(a, b) denotes the least common multiple of a and b.
 *
 * Example 1:
 *
 * Input: nums = [2,4,8,3,9], threshold = 5
 *
 * Output: 4
 *
 * Explanation:
 *
 * The four connected components are (2, 4), (3), (8), (9).
 *
 * Example 2:
 *
 * Input: nums = [2,4,8,3,9,12], threshold = 10
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two connected components are (2, 3, 4, 8, 9), and (12).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - All elements of nums are unique.
 *
 * - 1 <= threshold <= 2 * 10^5
 */
public class Solution3378_CountConnectedComponentsInLcmGraph_Approach2 {
    /**
        undirected fuctional graph 

        build graph, run dsu to find no of components 
     */

    // union by multiples, handle co-prime for transitive multiples
    public int countComponents(int[] nums, int th) {
        int n = nums.length;
        int [] multiples = new int[th+1];
        Arrays.fill(multiples, -1);
        for (int i = 0; i < n; i++) if(nums[i] <= th) multiples[nums[i]] = i; 

        DUS dus = new DUS(n);

        for (int i = 0; i < n; i++) {
            int v = nums[i];
            for (int lcm = v; lcm <= th; lcm += v) {
                dus.union(i, multiples[lcm]);
                multiples[lcm] = i;
            }
        }
        
        return dus.cmpts;
    }
}
