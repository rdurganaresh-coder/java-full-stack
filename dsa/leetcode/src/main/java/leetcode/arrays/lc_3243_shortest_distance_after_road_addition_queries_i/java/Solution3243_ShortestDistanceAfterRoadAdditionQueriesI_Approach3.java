package leetcode.arrays.lc_3243_shortest_distance_after_road_addition_queries_i.java;

// Problem: Shortest Distance After Road Addition Queries I
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3243 - Shortest Distance After Road Addition Queries I (Medium)
 *
 * You are given an integer n and a 2D integer array queries.
 *
 * There are n cities numbered from 0 to n - 1. Initially, there is a unidirectional road from city i to
 * city i + 1 for all 0 <= i < n - 1.
 *
 * queries[i] = [u_i, v_i] represents the addition of a new unidirectional road from city u_i to city v_i.
 * After each query, you need to find the length of the shortest path from city 0 to city n - 1.
 *
 * Return an array answer where for each i in the range [0, queries.length - 1], answer[i] is the length of
 * the shortest path from city 0 to city n - 1 after processing the first i + 1 queries.
 *
 * Example 1:
 *
 * Input: n = 5, queries = [[2,4],[0,2],[0,4]]
 *
 * Output: [3,2,1]
 *
 * Explanation:
 *
 * After the addition of the road from 2 to 4, the length of the shortest path from 0 to 4 is 3.
 *
 * After the addition of the road from 0 to 2, the length of the shortest path from 0 to 4 is 2.
 *
 * After the addition of the road from 0 to 4, the length of the shortest path from 0 to 4 is 1.
 *
 * Example 2:
 *
 * Input: n = 4, queries = [[0,3],[0,2]]
 *
 * Output: [1,1]
 *
 * Explanation:
 *
 * After the addition of the road from 0 to 3, the length of the shortest path from 0 to 3 is 1.
 *
 * After the addition of the road from 0 to 2, the length of the shortest path remains 1.
 *
 * Constraints:
 *
 * - 3 <= n <= 500
 *
 * - 1 <= queries.length <= 500
 *
 * - queries[i].length == 2
 *
 * - 0 <= queries[i][0] < queries[i][1] < n
 *
 * - 1 < queries[i][1] - queries[i][0]
 *
 * - There are no repeated roads among the queries.
 */
public class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3 {

    // Function to find the minimum distance from node 0 to node n-1
    public int findMinDistance(List<List<Integer>> adjList, int n) {
        int[] dp = new int[n];
        dp[n - 1] = 0; // Base case: distance to destination (n-1) is 0

        // Iterate from the second last node down to the first node
        for (int currentNode = n - 2; currentNode >= 0; currentNode--) {
            int minDistance = n;
            // Explore neighbors to find the minimum distance
            for (int neighbor : adjList.get(currentNode)) {
                minDistance = Math.min(minDistance, dp[neighbor] + 1);
            }
            dp[currentNode] = minDistance; // Store the calculated distance for the current node
        }
        return dp[0];
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        List<Integer> answer = new ArrayList<>();
        List<List<Integer>> adjList = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        // Initialize edges between consecutive nodes
        for (int i = 0; i < n - 1; i++) {
            adjList.get(i).add(i + 1);
        }

        // Process each query to add new edges
        for (int[] road : queries) {
            int u = road[0];
            int v = road[1];
            adjList.get(u).add(v); // Add the directed edge from u to v

            // Calculate the minimum distance after adding the new edge
            answer.add(findMinDistance(adjList, n));
        }

        // Convert List<Integer> to int[] before returning
        int[] result = new int[answer.size()];
        for (int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i);
        }

        return result; // Return the results for each query
    }
}
