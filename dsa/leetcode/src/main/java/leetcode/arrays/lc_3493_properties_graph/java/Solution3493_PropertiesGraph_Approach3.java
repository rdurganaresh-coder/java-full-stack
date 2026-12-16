package leetcode.arrays.lc_3493_properties_graph.java;

// Problem: Properties Graph
// Approach 3/3: Easy & Detailed Explanation✅ | DSU | Union - Find | C++ | Java | Python | Js 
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
public class Solution3493_PropertiesGraph_Approach3 {
    // Arrays for storing parent references and rank in union-find
    int[] parent, rank;

    // Function to find the representative (root) of a set using path compression
    private int find(int i) {
        if (parent[i] != i) {  // If i is not its own parent
            parent[i] = find(parent[i]);  // Recursively find the root and apply path compression
        }
        return parent[i];  // Return the root of i
    }

    // Function to unite (merge) two sets using union by rank
    private void unite(int i, int k) {
        int a = find(i);  // Find root of i
        int b = find(k);  // Find root of k

        if (a != b) {  // If they belong to different sets, merge them
            if (rank[a] > rank[b]) {
                parent[b] = a;  // Attach the smaller tree (b) to the larger tree (a)
            } else if (rank[a] < rank[b]) {
                parent[a] = b;  // Attach the smaller tree (a) to the larger tree (b)
            } else {
                parent[b] = a;  // Merge b into a and increase rank of a
                rank[a]++;
            }
        }
    }

    // Function to count the number of connected components
    public int numberOfComponents(List<List<Integer>> p, int k) {
        int n = p.size();  // Number of nodes

        // Initialize union-find structure
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;  // Each node is its own parent initially
        }

        // Create an adjacency map to store element frequency for each node
        List<Map<Integer, Integer>> mp = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            mp.add(new HashMap<>());
            for (int num : p.get(i)) {
                mp.get(i).put(num, mp.get(i).getOrDefault(num, 0) + 1);
            }
        }

        // Compare each pair of nodes to check common elements
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int cmn = 0;  // Count of common elements between node i and node j
                
                // Check for common elements between node i and j
                for (int num : mp.get(i).keySet()) {
                    if (mp.get(j).containsKey(num)) {
                        cmn++;
                    }
                }

                // If the count of common elements is >= k, merge the sets
                if (cmn >= k) {
                    unite(i, j);
                }
            }
        }

        // Count the number of unique connected components
        Set<Integer> st = new HashSet<>();
        for (int i = 0; i < n; i++) {
            st.add(find(i));  // Insert unique root representatives into the set
        }

        return st.size();  // The number of unique roots gives the number of components
    }
}
