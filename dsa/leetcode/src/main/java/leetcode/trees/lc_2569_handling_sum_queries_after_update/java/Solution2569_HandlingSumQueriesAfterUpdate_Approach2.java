package leetcode.trees.lc_2569_handling_sum_queries_after_update.java;

// Problem: Handling Sum Queries After Update
// Approach 2/2: Segment Tree and Lazy Propagation!
// Source: https://leetcode.com/problems/handling-sum-queries-after-update/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2569 - Handling Sum Queries After Update (Hard)
 *
 * You are given two 0-indexed arrays nums1 and nums2 and a 2D array queries of queries. There are three
 * types of queries:
 *
 * - For a query of type 1, queries[i] = [1, l, r]. Flip the values from 0 to 1 and from 1 to 0 in nums1
 * from index l to index r. Both l and r are 0-indexed.
 *
 * - For a query of type 2, queries[i] = [2, p, 0]. For every index 0 <= i < n, set nums2[i] = nums2[i] +
 * nums1[i] * p.
 *
 * - For a query of type 3, queries[i] = [3, 0, 0]. Find the sum of the elements in nums2.
 *
 * Return an array containing all the answers to the third type queries.
 *
 * Example 1:
 *
 * Input: nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
 * Output: [3]
 * Explanation: After the first query nums1 becomes [1,1,1]. After the second query, nums2 becomes [1,1,1],
 * so the answer to the third query is 3. Thus, [3] is returned.
 *
 * Example 2:
 *
 * Input: nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
 * Output: [5]
 * Explanation: After the first query, nums2 remains [5], so the answer to the second query is 5. Thus, [5]
 * is returned.
 *
 * Constraints:
 *
 * - 1 <= nums1.length,nums2.length <= 10^5
 *
 * - nums1.length = nums2.length
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i].length = 3
 *
 * - 0 <= l <= r <= nums1.length - 1
 *
 * - 0 <= p <= 10^6
 *
 * - 0 <= nums1[i] <= 1
 *
 * - 0 <= nums2[i] <= 10^9
 */
public class Solution2569_HandlingSumQueriesAfterUpdate_Approach2 {
    private class SegmentTree {
        private int[] tree;
        private boolean[] lazy;
        private int n;

        SegmentTree(int[] arr) {
            this.n = arr.length;
            this.tree = new int[4 * n];
            this.lazy = new boolean[4 * n];

            build(arr, 0, 0, n - 1);
        }

        public void flip(int l, int r) {
            flip(0, 0, n - 1, l, r);
        }

        public int getOneCount() {
            return tree[0];
        }

        private void build(int[] arr, int node, int start, int end) {
            if (start == end) {
                tree[node] = arr[start];
                return;
            }

            int mid = start + (end - start) / 2;

            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }

        private void flip(int node, int start, int end, int l, int r) {
            if (lazy[node]) {
                tree[node] = (end - start + 1) - tree[node];

                if (start != end) {
                    lazy[2 * node + 1] = !lazy[2 * node + 1];
                    lazy[2 * node + 2] = !lazy[2 * node + 2];
                }

                lazy[node] = false;
            }

            if (r < start || end < l)
                return;

            if (l <= start && end <= r) {
                tree[node] = (end - start + 1) - tree[node];

                if (start != end) {
                    lazy[2 * node + 1] = !lazy[2 * node + 1];
                    lazy[2 * node + 2] = !lazy[2 * node + 2];
                }

                return;
            }

            int mid = start + (end - start) / 2;

            flip(2 * node + 1, start, mid, l, r);
            flip(2 * node + 2, mid + 1, end, l, r);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        SegmentTree st = new SegmentTree(nums1);
        List<Long> result = new ArrayList<>();

        long sum = 0L;
        for (int num : nums2)
            sum += (long) num;

        for (int[] query : queries) {
            if (query[0] == 1)
                st.flip(query[1], query[2]);

            else if (query[0] == 2)
                sum += (long) st.getOneCount() * query[1];

            else
                result.add(sum);
        }

        long[] answer = new long[result.size()];
        for (int i = 0; i < result.size(); i++)
            answer[i] = result.get(i);

        return answer;
    }
}
