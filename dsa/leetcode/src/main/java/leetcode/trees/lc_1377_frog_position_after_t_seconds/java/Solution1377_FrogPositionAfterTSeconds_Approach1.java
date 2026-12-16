package leetcode.trees.lc_1377_frog_position_after_t_seconds.java;

// Problem: Frog Position After T Seconds
// Approach 1/2: Java Efficient Solution | Easy to Understand | Beats 99.21%
// Source: https://leetcode.com/problems/frog-position-after-t-seconds/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1377 - Frog Position After T Seconds (Hard)
 *
 * Given an undirected tree consisting of n vertices numbered from 1 to n. A frog starts jumping from vertex
 * 1. In one second, the frog jumps from its current vertex to another unvisited vertex if they are directly
 * connected. The frog can not jump back to a visited vertex. In case the frog can jump to several vertices,
 * it jumps randomly to one of them with the same probability. Otherwise, when the frog can not jump to any
 * unvisited vertex, it jumps forever on the same vertex.
 *
 * The edges of the undirected tree are given in the array edges, where edges[i] = [a_i, b_i] means that
 * exists an edge connecting the vertices a_i and b_i.
 *
 * Return the probability that after t seconds the frog is on the vertex target. Answers within 10^-5 of the
 * actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 2, target = 4
 * Output: 0.16666666666666666
 * Explanation: The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3
 * probability to the vertex 2 after second 1 and then jumping with 1/2 probability to vertex 4 after second
 * 2. Thus the probability for the frog is on the vertex 4 after 2 seconds is 1/3 * 1/2 = 1/6 =
 * 0.16666666666666666.
 *
 * Example 2:
 *
 * Input: n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 1, target = 7
 * Output: 0.3333333333333333
 * Explanation: The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3 =
 * 0.3333333333333333 probability to the vertex 7 after second 1.
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 1 <= a_i, b_i <= n
 *
 * - 1 <= t <= 50
 *
 * - 1 <= target <= n
 */
public class Solution1377_FrogPositionAfterTSeconds_Approach1 {
    private double result = 0.0;    
    public double frogPosition(int n, int[][] edges, int t, int target) {
        List<Integer>[] graph= new ArrayList[n+1];
        for(int i=0;i<=n;i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] edge: edges){
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        boolean[] visited = new boolean[n+1];
        dfs(1, graph, t, 0, target, 1.0, visited);
        return result;
    }

    public void dfs(int node, List<Integer>[] graph, int t, int time, int target, double prob, boolean[] visited){
        //1. if time > t
        if(time > t) return;
        
        //2. visit the curr node
        visited[node] = true;

        //3. check the unVisited count
        int unVisitedCount = 0;
        for(int i: graph[node]){
            if(!visited[i]){
                unVisitedCount++;
            }
        }

        //4. check if curr node is target
        if(node == target){
            if(time == t || unVisitedCount == 0){
                result = prob;
            }
            return;
        }

        //5. check if unVisitedCount == 0 i.e no neighbor exists
        if(unVisitedCount == 0){
            return;
        }

        //6. now, explore the unVisited vertices
        for(int i: graph[node]){
            if(!visited[i]){
                dfs(i, graph, t, time+1, target, prob / unVisitedCount, visited);
            }
        }
    }
}
