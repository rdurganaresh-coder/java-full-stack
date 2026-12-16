package leetcode.trees.lc_2581_count_number_of_possible_root_nodes.java;

// Problem: Count Number of Possible Root Nodes
// Approach 1/3: Rerooting with DP: bottomUpDFS + topDownDFS
// Source: https://leetcode.com/problems/count-number-of-possible-root-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2581 - Count Number of Possible Root Nodes (Hard)
 *
 * Alice has an undirected tree with n nodes labeled from 0 to n - 1. The tree is represented as a 2D
 * integer array edges of length n - 1 where edges[i] = [a_i, b_i] indicates that there is an edge between
 * nodes a_i and b_i in the tree.
 *
 * Alice wants Bob to find the root of the tree. She allows Bob to make several guesses about her tree. In
 * one guess, he does the following:
 *
 * - Chooses two distinct integers u and v such that there exists an edge [u, v] in the tree.
 *
 * - He tells Alice that u is the parent of v in the tree.
 *
 * Bob's guesses are represented by a 2D integer array guesses where guesses[j] = [u_j, v_j] indicates Bob
 * guessed u_j to be the parent of v_j.
 *
 * Alice being lazy, does not reply to each of Bob's guesses, but just says that at least k of his guesses
 * are true.
 *
 * Given the 2D integer arrays edges, guesses and the integer k, return the number of possible nodes that
 * can be the root of Alice's tree. If there is no such tree, return 0.
 *
 * Example 1:
 *
 * Input: edges = [[0,1],[1,2],[1,3],[4,2]], guesses = [[1,3],[0,1],[1,0],[2,4]], k = 3
 * Output: 3
 * Explanation:
 * Root = 0, correct guesses = [1,3], [0,1], [2,4]
 * Root = 1, correct guesses = [1,3], [1,0], [2,4]
 * Root = 2, correct guesses = [1,3], [1,0], [2,4]
 * Root = 3, correct guesses = [1,0], [2,4]
 * Root = 4, correct guesses = [1,3], [1,0]
 * Considering 0, 1, or 2 as root node leads to 3 correct guesses.
 *
 * Example 2:
 *
 * Input: edges = [[0,1],[1,2],[2,3],[3,4]], guesses = [[1,0],[3,4],[2,1],[3,2]], k = 1
 * Output: 5
 * Explanation:
 * Root = 0, correct guesses = [3,4]
 * Root = 1, correct guesses = [1,0], [3,4]
 * Root = 2, correct guesses = [1,0], [2,1], [3,4]
 * Root = 3, correct guesses = [1,0], [2,1], [3,2], [3,4]
 * Root = 4, correct guesses = [1,0], [2,1], [3,2]
 * Considering any node as root will give at least 1 correct guess.
 *
 * Constraints:
 *
 * - edges.length == n - 1
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= guesses.length <= 10^5
 *
 * - 0 <= a_i, b_i, u_j, v_j <= n - 1
 *
 * - a_i != b_i
 *
 * - u_j != v_j
 *
 * - edges represents a valid tree.
 *
 * - guesses[j] is an edge of the tree.
 *
 * - guesses is unique.
 *
 * - 0 <= k <= guesses.length
 */
public class Solution2581_CountNumberOfPossibleRootNodes_Approach1 {
    public int rootCount(int[][] edges, int[][] guesses, int k) {
        Set<Long> guessSet = encode(guesses);
        List<List<Integer>> graph = buildGraph(edges); // adj list

        int[] result = new int[]{0};
        int rootCount = bottomUpDFS(0, -1, graph, guessSet); // count[root]
        topDownDFS(0, -1, graph, guessSet, rootCount, k, result);
        return result[0];
    }

    private void topDownDFS(
        int curr, int prev,
        List<List<Integer>> graph, Set<Long> guessSet,
        int currCount, int k, int[] result
    ) {
        // update result
        if (currCount >= k) result[0]++;

        for (int nei: graph.get(curr)) {
            if (nei == prev) continue;
            
            long oldEdge = (long)curr * 100001 + nei; // [curr -> child]
            long newEdge = (long)nei * 100001 + curr; // [curr <- child]
            
            int childCount = (
                currCount 
                - (guessSet.contains(oldEdge) ? 1 : 0)
                + (guessSet.contains(newEdge) ? 1 : 0)
            );

            topDownDFS(nei, curr, graph, guessSet, childCount, k, result);
        }
    }

    private int bottomUpDFS(
        int curr, int prev, 
        List<List<Integer>> graph, Set<Long> guessSet
    ) {
        int currCount = 0;

        for (int nei: graph.get(curr)) {
            if (nei == prev) continue;
            int childCount = bottomUpDFS(nei, curr, graph, guessSet);
            long edge = (long)curr * 100001 + nei; // [curr -> child]
            currCount += guessSet.contains(edge) ? 1 : 0;
            currCount += childCount;
        }

        return currCount; // if node is leave, return 0
    }

    private List<List<Integer>> buildGraph(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < edges.length + 1; i++)
            graph.add(new ArrayList<>());

        for (int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return graph;
    }

    private Set<Long> encode(int[][] edges) {
        Set<Long> set = new HashSet<>();
        for (int[] edge: edges) {
            set.add((long)edge[0] * 100001 + edge[1]);
        }
        return set;
    }
}
