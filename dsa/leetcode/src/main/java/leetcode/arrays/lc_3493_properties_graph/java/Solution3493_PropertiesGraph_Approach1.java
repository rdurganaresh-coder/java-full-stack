package leetcode.arrays.lc_3493_properties_graph.java;

// Problem: Properties Graph
// Approach 1/3: [C++ & Java] DSU || Simple and easy to understand solution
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
public class Solution3493_PropertiesGraph_Approach1 {
    boolean isConnected(Map<Integer, Set<Integer>> map, int k, int i, int j){
        for(Integer t: map.get(i)) k -= (map.get(j).contains(t))?1:0;
        return (k <= 0);
    }
    
    int find(int node, int[] par){ System.out.println(node + " " + par[node]);
        return par[node] = ((par[node] == node)?node: find(par[node], par));
    }
    
    int add(int a, int b, int[] par){
        int pa = find(a, par), pb = find(b, par);
        par[pb] = pa;
        return (pa != pb)?1:0;    // return 1 if bothe are in different group before ese return 0
    }
    
    int numberOfComponents(int[][] p, int k) {
        int count = p.length;
        int[] par = new int[p.length];
        for(int i = 0; i < par.length; ++i) par[i] = i;
        Map<Integer, Set<Integer>> map = new HashMap<>();
        for(int i = 0; i < p.length; ++i){           // create the lookup map 
            for(int j = 0; j < p[i].length; ++j) map.computeIfAbsent(i, key -> new HashSet<>()).add(p[i][j]);
        }
        for(int i = 0; i < p.length; ++i){           
            for(int j = i+1; j < p.length; ++j){System.out.println(i + " " + j);
                if(isConnected(map, k, i, j)) count -= add(i, j, par);  // check connected or not, if connected then add them and if we are merging two disconnected group then reduce the total count by 1
            }
        }
        return count;
    }
}
