package leetcode.binary_search.lc_1782_count_pairs_of_nodes.java;

// Problem: Count Pairs Of Nodes
// Approach 1/3: Java Solution | Sorting | O(Q * (n + E))
// Source: https://leetcode.com/problems/count-pairs-of-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1782 - Count Pairs Of Nodes (Hard)
 *
 * You are given an undirected graph defined by an integer n, the number of nodes, and a 2D integer array
 * edges, the edges in the graph, where edges[i] = [u_i, v_i] indicates that there is an undirected edge
 * between u_i and v_i. You are also given an integer array queries.
 *
 * Let incident(a, b) be defined as the number of edges that are connected to either node a or b.
 *
 * The answer to the j^th query is the number of pairs of nodes (a, b) that satisfy both of the following
 * conditions:
 *
 * - a < b
 *
 * - incident(a, b) > queries[j]
 *
 * Return an array answers such that answers.length == queries.length and answers[j] is the answer of the
 * j^th query.
 *
 * Note that there can be multiple edges between the same two nodes.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
 * Output: [6,5]
 * Explanation: The calculations for incident(a, b) are shown in the table above.
 * The answers for each of the queries are as follows:
 * - answers[0] = 6. All the pairs have an incident(a, b) value greater than 2.
 * - answers[1] = 5. All the pairs except (3, 4) have an incident(a, b) value greater than 3.
 *
 * Example 2:
 *
 * Input: n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
 * Output: [10,10,9,8,6]
 *
 * Constraints:
 *
 * - 2 <= n <= 2 * 10^4
 *
 * - 1 <= edges.length <= 10^5
 *
 * - 1 <= u_i, v_i <= n
 *
 * - u_i != v_i
 *
 * - 1 <= queries.length <= 20
 *
 * - 0 <= queries[j] < edges.length
 */
public class Solution1782_CountPairsOfNodes_Approach1 {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int count[] = new int[n + 1], sortedCount[] = new int[n + 1], result[] = new int[queries.length];
        HashMap<Integer, Integer> shared[] = new HashMap[n + 1];
        for(int edge[] : edges) {
            sortedCount[edge[0]] = count[edge[0]] = count[edge[0]] + 1;
            sortedCount[edge[1]] = count[edge[1]] = count[edge[1]] + 1;
            int n1 = Math.min(edge[0], edge[1]), n2 = Math.max(edge[0], edge[1]);
            shared[n1] = shared[n1] == null ? new HashMap() : shared[n1];
            shared[n1].put(n2, shared[n1].getOrDefault(n2, 0) + 1);
        }
        Arrays.sort(sortedCount);
        for(int q = 0; q < queries.length; q++) {
            for(int i = 1, j = n; i < j; ) {
                if(queries[q] < sortedCount[i] + sortedCount[j]) result[q] += (j--) - i;
                else i++;
            }
            for(int i = 1; i <= n; i++) {
                if(shared[i] != null) {
                    for(Map.Entry<Integer, Integer> entry : shared[i].entrySet()) {
                        int j = entry.getKey(), shCount = entry.getValue();
                        if(queries[q] < count[i] + count[j] && queries[q] + shCount >= count[i] + count[j]) result[q]--;
                    }
                }
            }
        }
        return result;
    }
}
