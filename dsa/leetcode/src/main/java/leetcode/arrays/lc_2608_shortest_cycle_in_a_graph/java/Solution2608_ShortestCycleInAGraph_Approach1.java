package leetcode.arrays.lc_2608_shortest_cycle_in_a_graph.java;

// Problem: Shortest Cycle in a Graph
// Approach 1/2: Most Optimal Approach using BFS!
// Source: https://leetcode.com/problems/shortest-cycle-in-a-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2608 - Shortest Cycle in a Graph (Hard)
 *
 * There is a bi-directional graph with n vertices, where each vertex is labeled from 0 to n - 1. The edges
 * in the graph are represented by a given 2D integer array edges, where edges[i] = [u_i, v_i] denotes an
 * edge between vertex u_i and vertex v_i. Every vertex pair is connected by at most one edge, and no vertex
 * has an edge to itself.
 *
 * Return the length of the shortest cycle in the graph. If no cycle exists, return -1.
 *
 * A cycle is a path that starts and ends at the same node, and each edge in the path is used only once.
 *
 * Example 1:
 *
 * Input: n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
 * Output: 3
 * Explanation: The cycle with the smallest length is : 0 -> 1 -> 2 -> 0
 *
 * Example 2:
 *
 * Input: n = 4, edges = [[0,1],[0,2]]
 * Output: -1
 * Explanation: There are no cycles in this graph.
 *
 * Constraints:
 *
 * - 2 <= n <= 1000
 *
 * - 1 <= edges.length <= 1000
 *
 * - edges[i].length == 2
 *
 * - 0 <= u_i, v_i < n
 *
 * - u_i != v_i
 *
 * - There are no repeated edges.
 */
public class Solution2608_ShortestCycleInAGraph_Approach1 {
    public int findShortestCycle(int n, int[][] edges) {

        // Represent edge -> graph
        ArrayList<Integer>[] graph = new ArrayList[n];
        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            graph[u].add(v);
            graph[v].add(u);
        }

        int shortest = Integer.MAX_VALUE; // ans
        for(int start=0; start<n; start++){
            int[] parent = new int[n]; // will store the parent for each nodes
            Arrays.fill(parent, -1); // initially
            int[] level = new int[n]; // will store the dist from parent node
            Arrays.fill(level, -1); // initially to mark as un-visited

            Queue<Integer> q = new LinkedList<>(); // for bfs
            q.offer(start); // start from this node
            level[start] = 0; // starting dist

            //BFS

            while(!q.isEmpty()){
                int curr = q.poll();
                for(int neighbour : graph[curr]){
                    if(level[neighbour]==-1){ // matlb abhi visited nahi h
                        level[neighbour] = level[curr] + 1; // increase dist
                        parent[neighbour] = curr; // assign parent
                        q.offer(neighbour); // add it to q for next processing
                    }else if(neighbour != parent[curr]){ // visited hai aur parent bhi nahi h, matlb back edge h (kisi ne visit kiya h pkka cycle h)
                    int currCycle = level[neighbour] + level[curr] + 1; // curr tak ka dist + curr se neighbour tak ka dist + 1 (for parent)
                        shortest = Math.min(shortest, currCycle); // update shortest
                    }
                }
            }
        }
        return shortest==Integer.MAX_VALUE? -1 : shortest;
    }
}
