package leetcode.arrays.lc_2493_divide_nodes_into_the_maximum_number_of_groups.java;

// Problem: Divide Nodes Into the Maximum Number of Groups
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/divide-nodes-into-the-maximum-number-of-groups/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2493 - Divide Nodes Into the Maximum Number of Groups (Hard)
 *
 * You are given a positive integer n representing the number of nodes in an undirected graph. The nodes are
 * labeled from 1 to n.
 *
 * You are also given a 2D integer array edges, where edges[i] = [a_i, b_i] indicates that there is a
 * bidirectional edge between nodes a_i and b_i. Notice that the given graph may be disconnected.
 *
 * Divide the nodes of the graph into m groups (1-indexed) such that:
 *
 * - Each node in the graph belongs to exactly one group.
 *
 * - For every pair of nodes in the graph that are connected by an edge [a_i, b_i], if a_i belongs to the
 * group with index x, and b_i belongs to the group with index y, then |y - x| = 1.
 *
 * Return the maximum number of groups (i.e., maximum m) into which you can divide the nodes. Return -1 if
 * it is impossible to group the nodes with the given conditions.
 *
 * Example 1:
 *
 * Input: n = 6, edges = [[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]
 * Output: 4
 * Explanation: As shown in the image we:
 * - Add node 5 to the first group.
 * - Add node 1 to the second group.
 * - Add nodes 2 and 4 to the third group.
 * - Add nodes 3 and 6 to the fourth group.
 * We can see that every edge is satisfied.
 * It can be shown that that if we create a fifth group and move any node from the third or fourth group to
 * it, at least on of the edges will not be satisfied.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[1,2],[2,3],[3,1]]
 * Output: -1
 * Explanation: If we add node 1 to the first group, node 2 to the second group, and node 3 to the third
 * group to satisfy the first two edges, we can see that the third edge will not be satisfied.
 * It can be shown that no grouping is possible.
 *
 * Constraints:
 *
 * - 1 <= n <= 500
 *
 * - 1 <= edges.length <= 10^4
 *
 * - edges[i].length == 2
 *
 * - 1 <= a_i, b_i <= n
 *
 * - a_i != b_i
 *
 * - There is at most one edge between any pair of vertices.
 */
public class Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach1 {

    // Main function to calculate the maximum number of magnificent sets
    public int magnificentSets(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<
            ArrayList<Integer>
        >(n);
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<Integer>());
        }
        for (int[] edge : edges) {
            // Transition to 0-index
            adjList.get(edge[0] - 1).add(edge[1] - 1);
            adjList.get(edge[1] - 1).add(edge[0] - 1);
        }

        int[] colors = new int[n];
        Arrays.fill(colors, -1);
        for (int node = 0; node < n; node++) {
            if (colors[node] != -1) continue;
            // Start coloring from uncolored nodes
            colors[node] = 0;
            // If the graph is not bipartite, return -1
            if (!isBipartite(adjList, node, colors)) return -1;
        }

        // Calculate the longest shortest path for each node
        int[] distances = new int[n];
        for (int node = 0; node < n; node++) {
            distances[node] = getLongestShortestPath(adjList, node, n);
        }

        // Calculate the total maximum number of groups across all components
        int maxNumberOfGroups = 0;
        boolean[] visited = new boolean[n];
        for (int node = 0; node < n; node++) {
            if (visited[node]) continue;
            // Add the number of groups for this component to the total
            maxNumberOfGroups += getNumberOfGroupsForComponent(
                adjList,
                node,
                distances,
                visited
            );
        }

        return maxNumberOfGroups;
    }

    // Checks if the graph is bipartite starting from the given node
    private boolean isBipartite(
        ArrayList<ArrayList<Integer>> adjList,
        int node,
        int[] colors
    ) {
        for (int neighbor : adjList.get(node)) {
            // If a neighbor has the same color as the current node, the graph is not bipartite
            if (colors[neighbor] == colors[node]) return false;

            // If the neighbor is already colored, skip it
            if (colors[neighbor] != -1) continue;

            // Assign the opposite color to the neighbor
            colors[neighbor] = (colors[node] + 1) % 2;

            // Recursively check bipartiteness for the neighbor; return false if it fails
            if (!isBipartite(adjList, neighbor, colors)) return false;
        }
        // If all neighbors are properly colored, return true
        return true;
    }

    // Computes the longest shortest path (height) in the graph starting from the source node
    private int getLongestShortestPath(
        ArrayList<ArrayList<Integer>> adjList,
        int srcNode,
        int n
    ) {
        // Initialize a queue for BFS and a visited array
        Queue<Integer> nodesQueue = new LinkedList<Integer>();
        boolean[] visited = new boolean[n];

        nodesQueue.add(srcNode);
        visited[srcNode] = true;
        int distance = 0;

        // Perform BFS layer by layer
        while (!nodesQueue.isEmpty()) {
            // Process all nodes in the current layer
            int numOfNodesInLayer = nodesQueue.size();
            for (int i = 0; i < numOfNodesInLayer; i++) {
                int currentNode = nodesQueue.poll();

                // Visit all unvisited neighbors of the current node
                for (int neighbor : adjList.get(currentNode)) {
                    if (visited[neighbor]) continue;
                    visited[neighbor] = true;
                    nodesQueue.add(neighbor);
                }
            }
            // Increment the distance for each layer
            distance++;
        }
        // Return the total distance (longest shortest path)
        return distance;
    }

    // Calculates the maximum number of groups for a connected component
    private int getNumberOfGroupsForComponent(
        ArrayList<ArrayList<Integer>> adjList,
        int node,
        int[] distances,
        boolean[] visited
    ) {
        // Start with the distance of the current node as the maximum
        int maxNumberOfGroups = distances[node];
        visited[node] = true;

        // Recursively calculate the maximum for all unvisited neighbors
        for (int neighbor : adjList.get(node)) {
            if (visited[neighbor]) continue;
            maxNumberOfGroups = Math.max(
                maxNumberOfGroups,
                getNumberOfGroupsForComponent(
                    adjList,
                    neighbor,
                    distances,
                    visited
                )
            );
        }
        return maxNumberOfGroups;
    }
}
