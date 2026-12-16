package leetcode.trees.lc_3161_block_placement_queries.java;

// Problem: Block Placement Queries
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/block-placement-queries/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3161 - Block Placement Queries (Hard)
 *
 * There exists an infinite number line, with its origin at 0 and extending towards the positive x-axis.
 *
 * You are given a 2D array queries, which contains two types of queries:
 *
 * - For a query of type 1, queries[i] = [1, x]. Build an obstacle at distance x from the origin. It is
 * guaranteed that there is no obstacle at distance x when the query is asked.
 *
 * - For a query of type 2, queries[i] = [2, x, sz]. Check if it is possible to place a block of size sz
 * anywhere in the range [0, x] on the line, such that the block entirely lies in the range [0, x]. A block
 * cannot be placed if it intersects with any obstacle, but it may touch it. Note that you do not actually
 * place the block. Queries are separate.
 *
 * Return a boolean array results, where results[i] is true if you can place the block specified in the i^th
 * query of type 2, and false otherwise.
 *
 * Example 1:
 *
 * Input: queries = [[1,2],[2,3,3],[2,3,1],[2,2,2]]
 *
 * Output: [false,true,true]
 *
 * Explanation:
 *
 * For query 0, place an obstacle at x = 2. A block of size at most 2 can be placed before x = 3.
 *
 * Example 2:
 *
 * Input: queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]
 *
 * Output: [true,true,false]
 *
 * Explanation:
 *
 * - Place an obstacle at x = 7 for query 0. A block of size at most 7 can be placed before x = 7.
 *
 * - Place an obstacle at x = 2 for query 2. Now, a block of size at most 5 can be placed before x = 7, and
 * a block of size at most 2 before x = 2.
 *
 * Constraints:
 *
 * - 1 <= queries.length <= 15 * 10^4
 *
 * - 2 <= queries[i].length <= 3
 *
 * - 1 <= queries[i][0] <= 2
 *
 * - 1 <= x, sz <= min(5 * 10^4, 3 * queries.length)
 *
 * - The input is generated such that for queries of type 1, no obstacle exists at distance x when the query
 * is asked.
 *
 * - The input is generated such that there is at least one query of type 2.
 */
public class Solution3161_BlockPlacementQueries_Approach2 {

    private int[] bt;

    private void update(int x, int v) {
        for (; x < bt.length; x += x & -x) {
            bt[x] = Math.max(bt[x], v);
        }
    }

    private int query(int x) {
        int res = 0;
        for (; x > 0; x -= x & -x) {
            res = Math.max(res, bt[x]);
        }
        return res;
    }

    public List<Boolean> getResults(int[][] queries) {
        int mx = 50000;

        TreeSet<Integer> st = new TreeSet<>();
        st.add(0);
        st.add(mx);

        for (int[] q : queries) {
            if (q[0] == 1) {
                st.add(q[1]);
            }
        }

        bt = new int[mx + 1];

        int pre = 0;
        for (int x : st) {
            if (x == 0) continue;
            update(x, x - pre);
            pre = x;
        }

        List<Boolean> ans = new ArrayList<>();
        for (int i = queries.length - 1; i >= 0; i--) {
            int[] q = queries[i];
            if (q[0] == 2) {
                int x = q[1];
                int sz = q[2];
                int preVal = Optional.ofNullable(st.floor(x)).orElse(0);
                int maxSpace = query(preVal);
                maxSpace = Math.max(maxSpace, x - preVal);
                ans.add(maxSpace >= sz);
            } else {
                int x = q[1];
                int preVal = Optional.ofNullable(st.lower(x)).orElse(0);
                int nxt = Optional.ofNullable(st.higher(x)).orElse(mx);
                update(nxt, nxt - preVal);
                st.remove(x);
            }
        }

        Collections.reverse(ans);
        return ans;
    }
}
