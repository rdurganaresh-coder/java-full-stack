package leetcode.graphs.lc_2097_valid_arrangement_of_pairs.java;

// Problem: Valid Arrangement of Pairs
// Approach 3/3: Stitch Directed Edges via Hierholzer’s Trail 🧵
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
public class Solution2097_ValidArrangementOfPairs_Approach3 {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] edge : pairs) {
            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] result = new int[pairs.length][2];
        int write_idx = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        int prev_node = -1;
        boolean has_prev = false;

        while (!st.isEmpty()) {
            int curr = st.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pop();
                st.push(next);
            } else {
                st.pop();
                if (has_prev) {
                    result[write_idx--] = new int[]{curr, prev_node};
                }
                prev_node = curr;
                has_prev = true;
            }
        }

        return result;
    }
}
