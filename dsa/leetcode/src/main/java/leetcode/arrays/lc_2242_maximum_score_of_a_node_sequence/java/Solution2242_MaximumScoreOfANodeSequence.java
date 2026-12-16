package leetcode.arrays.lc_2242_maximum_score_of_a_node_sequence.java;

// Problem: Maximum Score of a Node Sequence
// Approach 1/1: Explained Java Solution
// Source: https://leetcode.com/problems/maximum-score-of-a-node-sequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2242 - Maximum Score of a Node Sequence (Hard)
 *
 * There is an undirected graph with n nodes, numbered from 0 to n - 1.
 *
 * You are given a 0-indexed integer array scores of length n where scores[i] denotes the score of node i.
 * You are also given a 2D integer array edges where edges[i] = [a_i, b_i] denotes that there exists an
 * undirected edge connecting nodes a_i and b_i.
 *
 * A node sequence is valid if it meets the following conditions:
 *
 * - There is an edge connecting every pair of adjacent nodes in the sequence.
 *
 * - No node appears more than once in the sequence.
 *
 * The score of a node sequence is defined as the sum of the scores of the nodes in the sequence.
 *
 * Return the maximum score of a valid node sequence with a length of 4. If no such sequence exists, return -1.
 *
 * Example 1:
 *
 * Input: scores = [5,2,9,8,4], edges = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
 * Output: 24
 * Explanation: The figure above shows the graph and the chosen node sequence [0,1,2,3].
 * The score of the node sequence is 5 + 2 + 9 + 8 = 24.
 * It can be shown that no other node sequence has a score of more than 24.
 * Note that the sequences [3,1,2,0] and [1,0,2,3] are also valid and have a score of 24.
 * The sequence [0,3,2,4] is not valid since no edge connects nodes 0 and 3.
 *
 * Example 2:
 *
 * Input: scores = [9,20,6,4,11,12], edges = [[0,3],[5,3],[2,4],[1,3]]
 * Output: -1
 * Explanation: The figure above shows the graph.
 * There are no valid node sequences of length 4, so we return -1.
 *
 * Constraints:
 *
 * - n == scores.length
 *
 * - 4 <= n <= 5 * 10^4
 *
 * - 1 <= scores[i] <= 10^8
 *
 * - 0 <= edges.length <= 5 * 10^4
 *
 * - edges[i].length == 2
 *
 * - 0 <= a_i, b_i <= n - 1
 *
 * - a_i != b_i
 *
 * - There are no duplicate edges.
 */
public class Solution2242_MaximumScoreOfANodeSequence {
    public int maximumScore(int[] scores, int[][] edges) {
        int n = scores.length;

        // For each node we hold the top 3 largest scoring neighbors, here we initialise them
        PriorityQueue<Integer>[] q = new PriorityQueue[n];
        for (int i = 0; i < n; i++) q[i] = new PriorityQueue<>((a,b) -> scores[a] - scores[b]);

        // Add the nodes to the respective heaps, removing the smallest element to maintain only
        // 3 elements

        for (int[] e : edges) {
            q[e[0]].offer(e[1]);
            q[e[1]].offer(e[0]);
            if (q[e[0]].size() > 3) q[e[0]].poll();
            if (q[e[1]].size() > 3) q[e[1]].poll();
        }

        int max = -1;
        // Think of every edge as a central part, then you'd take the max value from each side that is
        // not included already in the sequence. To ensure this you exclude elements in the heaps that
        // are equal (i != j) and exclude also the two nodes in the central part (the current edge).
        // The heap size 3 is NOT a magic number. E.g:
        /*
            - Take an edge 4 <-> 6
            - Imagine the biggest element connected to node 4 is node 5. Our sequence is 5 <-> 4 <-> 6
            - Now you must take the biggest element connected to 6, and must not be either 5 or 4 because
              they are already present. But you can imagine if those numbers are large and the graph is 
              dense, those two would push out of the heap other values. This is why the heap size must be
              3 (2 possibly duplicates + 1 largest. Less won't work, more is a waste of memory cause you
              take the max).
        */
        for (int[] edge : edges) { // for every edge (central part)
            for (int i : q[edge[0]]) { // heap of first node in the edge
                for (int j : q[edge[1]]) { // heap of second node in the edge
                    if (i != j && i != edge[1] && j != edge[0]) { // check distict values
                        // this is a valid sequence, store the max value
                        max = Math.max(max, scores[i] + scores[j] + scores[edge[0]] + scores[edge[1]]);
                    }
                }
            }
        }
        return max;
    }
}
