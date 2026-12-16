package leetcode.trees.lc_3501_maximize_active_section_with_trade_ii.java;

// Problem: Maximize Active Section with Trade II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximize-active-section-with-trade-ii/

import java.util.*;

class SegmentTree {

    private int n;
    private int[] arr;
    private int[] seg;

    private void build(int p, int l, int r) {
        if (l == r) {
            seg[p] = arr[l];
            return;
        }

        int mid = (l + r) >> 1;
        build(p << 1, l, mid);
        build((p << 1) | 1, mid + 1, r);
        seg[p] = Math.max(seg[p << 1], seg[(p << 1) | 1]);
    }

    private int _query(int p, int l, int r, int L, int R) {
        if (L <= l && r <= R) {
            return seg[p];
        }

        int mid = (l + r) >> 1;
        int res = 0;
        if (L <= mid) {
            res = Math.max(res, _query(p << 1, l, mid, L, R));
        }
        if (R > mid) {
            res = Math.max(res, _query((p << 1) | 1, mid + 1, r, L, R));
        }

        return res;
    }

    public SegmentTree(int[] arr) {
        this.arr = arr;
        this.n = arr.length;
        this.seg = new int[n << 2];
        build(1, 0, n - 1);
    }

    public int query(int L, int R) {
        if (L > R) {
            return 0;
        }

        return _query(1, 0, n - 1, L, R);
    }
}

/**
 * [PROBLEM STATEMENT]
 * #3501 - Maximize Active Section with Trade II (Hard)
 *
 * You are given a binary string s of length n, where:
 *
 * - '1' represents an active section.
 *
 * - '0' represents an inactive section.
 *
 * You can perform at most one trade to maximize the number of active sections in s. In a trade, you:
 *
 * - Convert a contiguous block of '1's that is surrounded by '0's to all '0's.
 *
 * - Afterward, convert a contiguous block of '0's that is surrounded by '1's to all '1's.
 *
 * Additionally, you are given a 2D array queries, where queries[i] = [l_i, r_i] represents a substring
 * s[l_i...r_i].
 *
 * For each query, determine the maximum possible number of active sections in s after making the optimal
 * trade on the substring s[l_i...r_i].
 *
 * Return an array answer, where answer[i] is the result for queries[i].
 *
 * Note
 *
 * - For each query, treat s[l_i...r_i] as if it is augmented with a '1' at both ends, forming t = '1' +
 * s[l_i...r_i] + '1'. The augmented '1's do not contribute to the final count.
 *
 * - The queries are independent of each other.
 *
 * Example 1:
 *
 * Input: s = "01", queries = [[0,1]]
 *
 * Output: [1]
 *
 * Explanation:
 *
 * Because there is no block of '1's surrounded by '0's, no valid trade is possible. The maximum number of
 * active sections is 1.
 *
 * Example 2:
 *
 * Input: s = "0100", queries = [[0,3],[0,2],[1,3],[2,3]]
 *
 * Output: [4,3,1,1]
 *
 * Explanation:
 *
 * -
 *
 * Query [0, 3] -> Substring "0100" -> Augmented to "101001"
 *
 * 	Choose "0100", convert "0100" -> "0000" -> "1111".
 *
 * 	The final string without augmentation is "1111". The maximum number of active sections is 4.
 *
 * -
 *
 * Query [0, 2] -> Substring "010" -> Augmented to "10101"
 *
 * 	Choose "010", convert "010" -> "000" -> "111".
 *
 * 	The final string without augmentation is "1110". The maximum number of active sections is 3.
 *
 * -
 *
 * Query [1, 3] -> Substring "100" -> Augmented to "11001"
 *
 *         Because there is no block of '1's surrounded by '0's, no valid trade is possible. The maximum
 * number of active sections is 1.
 *
 * -
 *
 * Query [2, 3] -> Substring "00" -> Augmented to "1001"
 *
 *         Because there is no block of '1's surrounded by '0's, no valid trade is possible. The maximum
 * number of active sections is 1.
 *
 * Example 3:
 *
 * Input: s = "1000100", queries = [[1,5],[0,6],[0,4]]
 *
 * Output: [6,7,2]
 *
 * Explanation:
 *
 * -
 *
 * Query [1, 5] -> Substring "00010" -> Augmented to "1000101"
 *
 * 	Choose "00010", convert "00010" -> "00000" -> "11111".
 *
 * 	The final string without augmentation is "1111110". The maximum number of active sections is 6.
 *
 * -
 *
 * Query [0, 6] -> Substring "1000100" -> Augmented to "110001001"
 *
 * 	Choose "000100", convert "000100" -> "000000" -> "111111".
 *
 * 	The final string without augmentation is "1111111". The maximum number of active sections is 7.
 *
 * -
 *
 * Query [0, 4] -> Substring "10001" -> Augmented to "1100011"
 *
 *         Because there is no block of '1's surrounded by '0's, no valid trade is possible. The maximum
 * number of active sections is 2.
 *
 * Example 4:
 *
 * Input: s = "01010", queries = [[0,3],[1,4],[1,3]]
 *
 * Output: [4,4,2]
 *
 * Explanation:
 *
 * -
 *
 * Query [0, 3] -> Substring "0101" -> Augmented to "101011"
 *
 * 	Choose "010", convert "010" -> "000" -> "111".
 *
 * 	The final string without augmentation is "11110". The maximum number of active sections is 4.
 *
 * -
 *
 * Query [1, 4] -> Substring "1010" -> Augmented to "110101"
 *
 * 	Choose "010", convert "010" -> "000" -> "111".
 *
 * 	The final string without augmentation is "01111". The maximum number of active sections is 4.
 *
 * -
 *
 * Query [1, 3] -> Substring "101" -> Augmented to "11011"
 *
 *         Because there is no block of '1's surrounded by '0's, no valid trade is possible. The maximum
 * number of active sections is 2.
 *
 * Constraints:
 *
 * - 1 <= n == s.length <= 10^5
 *
 * - 1 <= queries.length <= 10^5
 *
 * - s[i] is either '0' or '1'.
 *
 * - queries[i] = [l_i, r_i]
 *
 * - 0 <= l_i <= r_i < n
 */
public class Solution3501_MaximizeActiveSectionWithTradeIi_Approach1 {

    public List<Integer> maxActiveSectionsAfterTrade(
        String s,
        int[][] queries
    ) {
        int n = s.length();
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') {
                cnt1++;
            }
        }

        List<Integer> zeroBlocks = new ArrayList<>();
        List<Integer> blockLeft = new ArrayList<>();
        List<Integer> blockRight = new ArrayList<>();

        int i = 0;
        while (i < n) {
            int st = i;
            while (i < n && s.charAt(i) == s.charAt(st)) {
                i += 1;
            }
            if (s.charAt(st) == '0') {
                zeroBlocks.add(i - st);
                blockLeft.add(st);
                blockRight.add(i - 1);
            }
        }

        int m = zeroBlocks.size();
        if (m < 2) {
            // continuous 0 blocks less than 2 segments, return the answer directly
            List<Integer> result = new ArrayList<>();
            for (int q = 0; q < queries.length; q++) {
                result.add(cnt1);
            }
            return result;
        }

        int[] tmpSum = new int[m - 1];
        for (int k = 0; k < m - 1; k++) {
            tmpSum[k] = zeroBlocks.get(k) + zeroBlocks.get(k + 1);
        }
        SegmentTree seg = new SegmentTree(tmpSum);
        List<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int l = q[0],
                r = q[1];
            int idx = lowerBound(blockRight, l);
            int jdx = upperBound(blockLeft, r) - 1;

            // at most 1 continuous block of 0s within the substring
            if (idx > m - 1 || jdx < 0 || idx >= jdx) {
                ans.add(cnt1);
                continue;
            }
            int firstLen =
                blockRight.get(idx) - Math.max(blockLeft.get(idx), l) + 1; // actual length of the first consecutive block of 0s in the substring
            int lastLen =
                Math.min(blockRight.get(jdx), r) - blockLeft.get(jdx) + 1; // actual length of the last consecutive block of 0s in the substring
            // exactly 2 consecutive 0 blocks within the substring
            if (idx + 1 == jdx) {
                int bestGain = firstLen + lastLen;
                ans.add(cnt1 + bestGain);
                continue;
            }

            int val1 = firstLen + zeroBlocks.get(idx + 1);
            int val2 = zeroBlocks.get(jdx - 1) + lastLen;
            int val3 = seg.query(idx + 1, jdx - 2);
            int bestGain = Math.max(Math.max(val1, val2), val3);
            ans.add(cnt1 + bestGain);
        }

        return ans;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int upperBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
