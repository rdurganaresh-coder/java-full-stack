package leetcode.arrays.lc_2924_find_champion_ii.java;

// Problem: Find Champion II
// Approach 2/2: 🏆✅ **Clean & Simple – In-degree Based Solution**
// Source: https://leetcode.com/problems/find-champion-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2924 - Find Champion II (Medium)
 *
 * There are n teams numbered from 0 to n - 1 in a tournament; each team is also a node in a DAG.
 *
 * You are given the integer n and a 0-indexed 2D integer array edges of length m representing the DAG,
 * where edges[i] = [u_i, v_i] indicates that there is a directed edge from team u_i to team v_i in the
 * graph.
 *
 * A directed edge from a to b in the graph means that team a is stronger than team b and team b is weaker
 * than team a.
 *
 * Team a will be the champion of the tournament if there is no team b that is stronger than team a.
 *
 * Return the team that will be the champion of the tournament if there is a unique champion, otherwise,
 * return -1.
 *
 * Notes
 *
 * - A cycle is a series of nodes a_1, a_2, ..., a_n, a_n+1 such that node a_1 is the same node as node
 * a_n+1, the nodes a_1, a_2, ..., a_n are distinct, and there is a directed edge from the node a_i to node
 * a_i+1 for every i in the range [1, n].
 *
 * - A DAG is a directed graph that does not have any cycle.
 *
 * Example 1:
 *
 * Input: n = 3, edges = [[0,1],[1,2]]
 * Output: 0
 * Explanation: Team 1 is weaker than team 0. Team 2 is weaker than team 1. So the champion is team 0.
 *
 * Example 2:
 *
 * Input: n = 4, edges = [[0,2],[1,3],[1,2]]
 * Output: -1
 * Explanation: Team 2 is weaker than team 0 and team 1. Team 3 is weaker than team 1. But team 1 and team 0
 * are not weaker than any other teams. So the answer is -1.
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - m == edges.length
 *
 * - 0 <= m <= n * (n - 1) / 2
 *
 * - edges[i].length == 2
 *
 * - 0 <= edge[i][j] <= n - 1
 *
 * - edges[i][0] != edges[i][1]
 *
 * - The input is generated such that if team a is stronger than team b, team b is not stronger than team a.
 *
 * - The input is generated such that if team a is stronger than team b and team b is stronger than team c,
 * then team a is stronger than team c.
 */
public class Solution2924_FindChampionIi_Approach2 {
    public int findChampion(int n, int[][] edges) {
        // Step 1: Create an array to track the in-degree (number of defeats) for each player
        int[] degree = new int[n];
        
        // Step 2: Process the edges to count the number of defeats (incoming edges) for each player
        for (int[] edge : edges) {
            // 'from' represents the player who defeated someone, and 'to' is the player who was defeated
            int from = edge[0];
            int to = edge[1];
            
            // Increase the in-degree of the player who was defeated (to)
            degree[to]++;
        }
        
        // Step 3: Now, we need to check who has zero in-degrees (i.e., who was never defeated)
        int count = 0;  // To count how many players have zero defeats (zero in-degree)
        int first = -1; // To store the first player with zero defeats (if any)
        
        for (int i = 0; i < n; i++) {
            // If degree[i] == 0, it means this player was never defeated (zero in-degree)
            if (degree[i] == 0) {
                count++; // Increase the count of players with zero defeats
                if (first == -1) {
                    // If it's the first player with zero defeats, store their index
                    first = i;
                }
            }
        }
        
        // Step 4: Return the champion if exactly one player has zero defeats, else return -1
        // If count is 1, then 'first' holds the index of the champion (undefeated player)
        return count == 1 ? first : -1;
    }
}
