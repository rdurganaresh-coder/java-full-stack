package leetcode.graphs.lc_2097_valid_arrangement_of_pairs.java;

// Problem: Valid Arrangement of Pairs
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/valid-arrangement-of-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2097 - Valid Arrangement of Pairs (Hard)
 *
 * You are given a 0-indexed 2D integer array pairs where pairs[i] = [start_i, end_i]. An arrangement of
 * pairs is valid if for every index i where 1 <= i < pairs.length, we have end_i-1 == start_i.
 *
 * Return any valid arrangement of pairs.
 *
 * Note: The inputs will be generated such that there exists a valid arrangement of pairs.
 *
 * Example 1:
 *
 * Input: pairs = [[5,1],[4,5],[11,9],[9,4]]
 * Output: [[11,9],[9,4],[4,5],[5,1]]
 * Explanation:
 * This is a valid arrangement since end_i-1 always equals start_i.
 * end_0 = 9 == 9 = start_1
 * end_1 = 4 == 4 = start_2
 * end_2 = 5 == 5 = start_3
 *
 * Example 2:
 *
 * Input: pairs = [[1,3],[3,2],[2,1]]
 * Output: [[1,3],[3,2],[2,1]]
 * Explanation:
 * This is a valid arrangement since end_i-1 always equals start_i.
 * end_0 = 3 == 3 = start_1
 * end_1 = 2 == 2 = start_2
 * The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.
 *
 * Example 3:
 *
 * Input: pairs = [[1,2],[1,3],[2,1]]
 * Output: [[1,2],[2,1],[1,3]]
 * Explanation:
 * This is a valid arrangement since end_i-1 always equals start_i.
 * end_0 = 2 == 2 = start_1
 * end_1 = 1 == 1 = start_2
 *
 * Constraints:
 *
 * - 1 <= pairs.length <= 10^5
 *
 * - pairs[i].length == 2
 *
 * - 0 <= start_i, end_i <= 10^9
 *
 * - start_i != end_i
 *
 * - No two pairs are exactly the same.
 *
 * - There exists a valid arrangement of pairs.
 */
public class Solution2097_ValidArrangementOfPairs_Approach2 {

    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, LinkedList<Integer>> adjacencyMatrix = new HashMap<>();
        HashMap<Integer, Integer> inDegree = new HashMap<>(), outDegree =
            new HashMap<>();

        // Build the adjacency list and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            adjacencyMatrix.putIfAbsent(start, new LinkedList<>());
            adjacencyMatrix.get(start).add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Find the start node (outDegree == inDegree + 1)
        int startNode = -1;
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) == inDegree.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        // If no such node exists, start from the first pair's first element
        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        Stack<Integer> nodeStack = new Stack<>();
        nodeStack.push(startNode);

        // Iterative DFS using stack
        while (!nodeStack.empty()) {
            int node = nodeStack.peek();
            if (
                adjacencyMatrix.getOrDefault(node, new LinkedList<>()).size() >
                0
            ) {
                // Visit the next node
                int nextNode = adjacencyMatrix.get(node).removeFirst();
                nodeStack.push(nextNode);
            } else {
                // No more neighbors to visit, add node to result
                result.add(node);
                nodeStack.pop();
            }
        }

        // Reverse the result since we collected nodes in reverse order
        Collections.reverse(result);

        // Construct the result pairs
        int[][] pairedResult = new int[result.size() - 1][2];
        for (int i = 1; i < result.size(); ++i) {
            pairedResult[i - 1][0] = result.get(i - 1);
            pairedResult[i - 1][1] = result.get(i);
        }

        return pairedResult;
    }
}
