package leetcode.arrays.lc_1129_shortest_path_with_alternating_colors.java;

// Problem: Shortest Path with Alternating Colors
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/shortest-path-with-alternating-colors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1129 - Shortest Path with Alternating Colors (Medium)
 *
 * You are given an integer n, the number of nodes in a directed graph where the nodes are labeled from 0 to
 * n - 1. Each edge is red or blue in this graph, and there could be self-edges and parallel edges.
 *
 * You are given two arrays redEdges and blueEdges where:
 *
 * - redEdges[i] = [a_i, b_i] indicates that there is a directed red edge from node a_i to node b_i in the
 * graph, and
 *
 * - blueEdges[j] = [u_j, v_j] indicates that there is a directed blue edge from node u_j to node v_j in the
 * graph.
 *
 * Return an array answer of length n, where each answer[x] is the length of the shortest path from node 0
 * to node x such that the edge colors alternate along the path, or -1 if such a path does not exist.
 *
 * Example 1:
 *
 * Input: n = 3, redEdges = [[0,1],[1,2]], blueEdges = []
 * Output: [0,1,-1]
 *
 * Example 2:
 *
 * Input: n = 3, redEdges = [[0,1]], blueEdges = [[2,1]]
 * Output: [0,1,-1]
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - 0 <= redEdges.length, blueEdges.length <= 400
 *
 * - redEdges[i].length == blueEdges[j].length == 2
 *
 * - 0 <= a_i, b_i, u_j, v_j < n
 */
public class Solution1129_ShortestPathWithAlternatingColors {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        Map<Integer, List<Integer>> red = new HashMap<>();
        Map<Integer, List<Integer>> blue = new HashMap<>();
        for (int i = 0; i < n; i++) {
            red.put(i, new ArrayList<>());
            blue.put(i, new ArrayList<>());
        }
        for (int[] redEdge : redEdges) {
            red.get(redEdge[0]).add(redEdge[1]);
        }
        for (int[] blueEdge : blueEdges) {
            blue.get(blueEdge[0]).add(blueEdge[1]);
        }
        int[] answer = new int[n];
        Arrays.fill(answer, -1);

        ArrayDeque<ColorStep> deque = new ArrayDeque<>();
        boolean[][] visit = new boolean[n][2];
        deque.addLast(new ColorStep(0, 0, -1));
        while (!deque.isEmpty()) {
            ColorStep step = deque.pollFirst();
            if (answer[step.node] == -1) {
                answer[step.node] = step.length;
            }
            if (step.prevEdgeColor != 0) {
                for (int nei : red.get(step.node)) {
                    if (!visit[nei][0]) {
                        visit[nei][0] = true;
                        deque.addLast(new ColorStep(nei, step.length + 1, 0));
                    }
                }
            }
            if (step.prevEdgeColor != 1) {
                for (int nei : blue.get(step.node)) {
                    if (!visit[nei][1]) {
                        visit[nei][1] = true;
                        deque.addLast(new ColorStep(nei, step.length + 1, 1));
                    }
                }
            }
        }
        return answer;
    }

    public class ColorStep {
        int node;
        int length;
        int prevEdgeColor; // 0 is for Red, 1 is for Blue

        public ColorStep(int node, int length, int prevEdgeColor) {
            this.node = node;
            this.length = length;
            this.prevEdgeColor = prevEdgeColor;
        }
    }
}
