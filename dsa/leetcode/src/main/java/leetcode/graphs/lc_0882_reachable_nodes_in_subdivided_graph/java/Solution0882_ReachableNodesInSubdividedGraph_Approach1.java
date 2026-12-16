package leetcode.graphs.lc_0882_reachable_nodes_in_subdivided_graph.java;

// Problem: Reachable Nodes In Subdivided Graph
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #882 - Reachable Nodes In Subdivided Graph (Hard)
 *
 * You are given an undirected graph (the "original graph") with n nodes labeled from 0 to n - 1. You decide
 * to subdivide each edge in the graph into a chain of nodes, with the number of new nodes varying between
 * each edge.
 *
 * The graph is given as a 2D array of edges where edges[i] = [u_i, v_i, cnt_i] indicates that there is an
 * edge between nodes u_i and v_i in the original graph, and cnt_i is the total number of new nodes that you
 * will subdivide the edge into. Note that cnt_i == 0 means you will not subdivide the edge.
 *
 * To subdivide the edge [u_i, v_i], replace it with (cnt_i + 1) new edges and cnt_i new nodes. The new
 * nodes are x_1, x_2, ..., x_cnti, and the new edges are [u_i, x_1], [x_1, x_2], [x_2, x_3], ...,
 * [x_cnti-1, x_cnti], [x_cnti, v_i].
 *
 * In this new graph, you want to know how many nodes are reachable from the node 0, where a node is
 * reachable if the distance is maxMoves or less.
 *
 * Given the original graph and maxMoves, return the number of nodes that are reachable from node 0 in the
 * new graph.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
 * Output: 13
 * Explanation: The edge subdivisions are shown in the image above.
 * The nodes that are reachable are highlighted in yellow.
 *
 * Example 2:
 *
 * Input: edges = [[0,1,4],[1,2,6],[0,2,8],[1,3,1]], maxMoves = 10, n = 4
 * Output: 23
 *
 * Example 3:
 *
 * Input: edges = [[1,2,4],[1,4,5],[1,3,1],[2,3,4],[3,4,5]], maxMoves = 17, n = 5
 * Output: 1
 * Explanation: Node 0 is disconnected from the rest of the graph, so only node 0 is reachable.
 *
 * Constraints:
 *
 * - 0 <= edges.length <= min(n * (n - 1) / 2, 10^4)
 *
 * - edges[i].length == 3
 *
 * - 0 <= u_i < v_i < n
 *
 * - There are no multiple edges in the graph.
 *
 * - 0 <= cnt_i <= 10^4
 *
 * - 0 <= maxMoves <= 10^9
 *
 * - 1 <= n <= 3000
 */
public class Solution0882_ReachableNodesInSubdividedGraph_Approach1 {
    public int reachableNodes(int[][] edges, int M, int N) {
        Map<Integer, Map<Integer, Integer>> graph = new HashMap();
        for (int[] edge: edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph.computeIfAbsent(u, x->new HashMap()).put(v, w);
            graph.computeIfAbsent(v, x->new HashMap()).put(u, w);
        }

        PriorityQueue<ANode> pq = new PriorityQueue<ANode>(
            (a, b) -> Integer.compare(a.dist, b.dist));
        pq.offer(new ANode(0, 0));

        Map<Integer, Integer> dist = new HashMap();
        dist.put(0, 0);
        Map<Integer, Integer> used = new HashMap();
        int ans = 0;

        while (!pq.isEmpty()) {
            ANode anode = pq.poll();
            int node = anode.node;
            int d = anode.dist;

            if (d > dist.getOrDefault(node, 0)) continue;
            // Each node is only visited once.  We've reached
            // a node in our original graph.
            ans++;

            if (!graph.containsKey(node)) continue;
            for (int nei: graph.get(node).keySet()) {
                // M - d is how much further we can walk from this node;
                // weight is how many new nodes there are on this edge.
                // v is the maximum utilization of this edge.
                int weight = graph.get(node).get(nei);
                int v = Math.min(weight, M - d);
                used.put(N * node + nei, v);

                // d2 is the total distance to reach 'nei' (neighbor) node
                // in the original graph.
                int d2 = d + weight + 1;
                if (d2 < dist.getOrDefault(nei, M+1)) {
                    pq.offer(new ANode(nei, d2));
                    dist.put(nei, d2);
                }
            }
        }

        // At the end, each edge (u, v, w) can be used with a maximum
        // of w new nodes: a max of used[u, v] nodes from one side,
        // and used[v, u] nodes from the other.
        // [We use the encoding (u, v) = u * N + v.]
        for (int[] edge: edges) {
            ans += Math.min(edge[2], used.getOrDefault(edge[0] * N + edge[1], 0) +
                                     used.getOrDefault(edge[1] * N + edge[0], 0) );
        }

        return ans;
    }
}

class ANode {
    int node, dist;
    ANode(int n, int d) {
        node = n;
        dist = d;
    }
}
