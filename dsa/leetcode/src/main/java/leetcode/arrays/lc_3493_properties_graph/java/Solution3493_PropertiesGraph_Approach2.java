package leetcode.arrays.lc_3493_properties_graph.java;

// Problem: Properties Graph
// Approach 2/3: ✅ Do as they say ✅
// Source: https://leetcode.com/problems/properties-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3493 - Properties Graph (Medium)
 *
 * You are given a 2D integer array properties having dimensions n x m and an integer k.
 *
 * Define a function intersect(a, b) that returns the number of distinct integers common to both arrays a and b.
 *
 * Construct an undirected graph where each index i corresponds to properties[i]. There is an edge between
 * node i and node j if and only if intersect(properties[i], properties[j]) >= k, where i and j are in the
 * range [0, n - 1] and i != j.
 *
 * Return the number of connected components in the resulting graph.
 *
 * Example 1:
 *
 * Input: properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * The graph formed has 3 connected components:
 *
 * Example 2:
 *
 * Input: properties = [[1,2,3],[2,3,4],[4,3,5]], k = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * The graph formed has 1 connected component:
 *
 * Example 3:
 *
 * Input: properties = [[1,1],[1,1]], k = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * intersect(properties[0], properties[1]) = 1, which is less than k. This means there is no edge between
 * properties[0] and properties[1] in the graph.
 *
 * Constraints:
 *
 * - 1 <= n == properties.length <= 100
 *
 * - 1 <= m == properties[i].length <= 100
 *
 * - 1 <= properties[i][j] <= 100
 *
 * - 1 <= k <= m
 */
public class Solution3493_PropertiesGraph_Approach2 {
    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build the graph
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                int intersectionCount = intersect(properties[i], properties[j]);
                if(intersectionCount >= k) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        // Count connected components
        int componentCount = 0;
        boolean[] vis = new boolean[n];
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                bfs(i, adj, vis);
                componentCount++;
            }
        }
        return componentCount;
    }

    // BFS to traverse all nodes in a connected component
    public void bfs(int node, List<List<Integer>> adj, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        vis[node] = true;

        while(!q.isEmpty()) {
            int curNode = q.remove();
            for(int neighbour : adj.get(curNode)) {
                if(!vis[neighbour]) {
                    q.add(neighbour);
                    vis[neighbour] = true;
                }
            }
        }
    }

    // Count distinct common elements between two arrays
    public int intersect(int[] a, int[] b) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        for(int num : a) set1.add(num);
        for(int num : b) set2.add(num);
        set1.retainAll(set2); 
        return set1.size();
    }
}
