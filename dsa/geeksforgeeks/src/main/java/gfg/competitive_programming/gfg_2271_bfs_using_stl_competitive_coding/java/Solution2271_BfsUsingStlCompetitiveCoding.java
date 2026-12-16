package gfg.competitive_programming.gfg_2271_bfs_using_stl_competitive_coding.java;

// Problem: Bfs Using Stl Competitive Coding
// Source: https://www.geeksforgeeks.org/bfs-using-stl-competitive-coding/

import java.util.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * A STL based simple implementation of BFS using queue and vector in STL. The adjacency list is
 * represented using vectors of vector.
 * In BFS, we start with a node.
 * Create a queue and enqueue source into it. Mark source as visited.
 * While queue is not empty, do followingDequeue a vertex from queue. Let this  be f.Print fEnqueue all
 * not yet visited adjacent of f and mark them visited.
 * Below is an example BFS starting from source vertex 1. Note that there can be multiple BFSs possible
 * for a graph (even from a particular vertex).
 * For more details of BFS, refer this post . The code here is simplified such that it could be used in
 * competitive coding.
 * Implementation:
 * Input:8 100 10 20 30 41 52 53 64 65 76 7Output:0 1 2 3 4 5 6 7
 * Time Complexity: O(V+E) - we traverse all vertices at least once and check every edge.Auxiliary
 * Space: O(V) - for using a queue to store vertices.
 */
public class Solution2271_BfsUsingStlCompetitiveCoding {
    static void bfs(Map<Integer, List<Integer> > graph,
                    int root)
    {
        // Set to keep track of visited vertices
        boolean[] visited = new boolean[graph.size()];
        // Queue for BFS traversal
        Queue<Integer> queue = new ArrayDeque<>();

        // Enqueue the root vertex
        queue.add(root);
        // Mark root as visited
        visited[root] = true;

        // BFS traversal
        while (!queue.isEmpty()) {
            // Dequeue a vertex from the queue
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            // Visit all adjacent vertices of the dequeued
            // vertex
            for (int neighbour : graph.getOrDefault(
                     vertex, new ArrayList<>())) {
                // If neighbour has not been visited, mark
                // it as visited and enqueue it
                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
            }
        }
    }

    public static void main(String[] args)
    {
        // Create a map to use as an adjacency list
        Map<Integer, List<Integer> > graph
            = new HashMap<>();

        // Define the edges
        int[][] edges
            = { { 0, 1 }, { 0, 2 }, { 0, 3 }, { 0, 4 },
                { 1, 5 }, { 2, 5 }, { 3, 6 }, { 4, 6 },
                { 5, 7 }, { 6, 7 } };

        // Create the graph
        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            graph.computeIfAbsent(a, k -> new ArrayList<>())
                .add(b);
            graph.computeIfAbsent(b, k -> new ArrayList<>())
                .add(a);
        }

        // Perform BFS starting from vertex 0
        System.out.println("BFS starting from vertex 0:");
        bfs(graph, 0);
    }
}
