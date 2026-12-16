package leetcode.arrays.lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero.java;

// Problem: Reorder Routes to Make All Paths Lead to the City Zero
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1466 - Reorder Routes to Make All Paths Lead to the City Zero (Medium)
 *
 * There are n cities numbered from 0 to n - 1 and n - 1 roads such that there is only one way to travel
 * between two different cities (this network form a tree). Last year, The ministry of transport decided to
 * orient the roads in one direction because they are too narrow.
 *
 * Roads are represented by connections where connections[i] = [a_i, b_i] represents a road from city a_i to
 * city b_i.
 *
 * This year, there will be a big event in the capital (city 0), and many people want to travel to this city.
 *
 * Your task consists of reorienting some roads such that each city can visit the city 0. Return the minimum
 * number of edges changed.
 *
 * It's guaranteed that each city can reach city 0 after reorder.
 *
 * Example 1:
 *
 * Input: n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
 * Output: 3
 * Explanation: Change the direction of edges show in red such that each node can reach the node 0 (capital).
 *
 * Example 2:
 *
 * Input: n = 5, connections = [[1,0],[1,2],[3,2],[3,4]]
 * Output: 2
 * Explanation: Change the direction of edges show in red such that each node can reach the node 0 (capital).
 *
 * Example 3:
 *
 * Input: n = 3, connections = [[1,0],[2,0]]
 * Output: 0
 *
 * Constraints:
 *
 * - 2 <= n <= 5 * 10^4
 *
 * - connections.length == n - 1
 *
 * - connections[i].length == 2
 *
 * - 0 <= a_i, b_i <= n - 1
 *
 * - a_i != b_i
 */
public class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach3 {
    int res = 0;
    HashMap<Integer, List<Integer>> graph = new HashMap<>();
    HashSet<String> oldEdges = new HashSet<>();

    public int minReorder(int n, int[][] connections) {
        HashSet<Integer> visited = new HashSet<>();
        for (int[] edges : connections){
            int a = edges[0], b = edges[1];
            String s = a + "->" + b;
            oldEdges.add(s);
            graph.computeIfAbsent(a, val -> new ArrayList<>()).add(b);
            graph.computeIfAbsent(b, val -> new ArrayList<>()).add(a);
        }
        dfs(0, -1, visited);
        return res-1;
    }

    private void dfs(int curr, int parent, HashSet<Integer> visited) {
        if (visited.contains(curr))
            return;
        visited.add(curr);
        String s = curr + "->" + parent;
        if (!oldEdges.contains(s))
            res++;
        for (int child : graph.get(curr)){
            dfs(child, curr, visited);
        }
    }
}
