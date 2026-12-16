package leetcode.trees.lc_3501_maximize_active_section_with_trade_ii.java;

// Problem: Maximize Active Section with Trade II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/maximize-active-section-with-trade-ii/

import java.util.*;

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
public class Solution3501_MaximizeActiveSectionWithTradeIi_Approach3 {

    public List<Integer> maxActiveSectionsAfterTrade(
        String s,
        int[][] queries
    ) {
        int n = s.length(),
            m = queries.length;
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') cnt1++;
        }
        // left[i]: represents the length of the continuous block ending at position i, which is the same as s[i]
        int[] left = new int[n];
        // right[i]: represents the length of the continuous block starting at position i with the same value as s[i]
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] =
                i > 0 && s.charAt(i - 1) == s.charAt(i) ? left[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            right[i] =
                i < n - 1 && s.charAt(i + 1) == s.charAt(i)
                    ? right[i + 1] + 1
                    : 1;
        }

        List<Integer> ans = new ArrayList<>(Collections.nCopies(m, -1));
        int block_size = (int) Math.sqrt(n);
        // query with length greater than block length
        List<int[]> longQueries = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int l = queries[i][0],
                r = queries[i][1];
            if (r - l + 1 > block_size) {
                longQueries.add(new int[] { l / block_size, l, r, i });
            } else {
                // queries shorter than block length, brute-force calculation
                ans.set(i, cnt1 + bruteForce(s, l, r));
            }
        }

        // sort by the ID of the block where the left endpoint is located as the first keyword, and by the right endpoint as the second keyword
        longQueries.sort((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[2], b[2]);
        });

        Deque<Integer> subZeroBlocks = new ArrayDeque<>();
        int L = 0,
            R = 0,
            bestGain = 0;

        for (int i = 0; i < longQueries.size(); i++) {
            int[] q = longQueries.get(i);
            int bid = q[0],
                l = q[1],
                r = q[2],
                qid = q[3];

            if (i == 0 || bid > longQueries.get(i - 1)[0]) {
                // traverse to a new block, perform initialization operations
                L = (bid + 1) * block_size - 1; // L is initialized to the right endpoint of the block
                R = (bid + 1) * block_size; // R is initialized to the left endpoint of the next block
                subZeroBlocks.clear();
                bestGain = 0;
            }

            while (R <= r) {
                int sz = Math.min(r - R + 1, right[R]);
                if (s.charAt(R) == '0') {
                    if (!subZeroBlocks.isEmpty() && s.charAt(R - 1) == '0') {
                        subZeroBlocks.offerLast(subZeroBlocks.pollLast() + sz);
                    } else {
                        subZeroBlocks.offerLast(sz);
                    }
                    if (subZeroBlocks.size() >= 2) {
                        int last = subZeroBlocks.pollLast();
                        int secondLast = subZeroBlocks.peekLast();
                        subZeroBlocks.offerLast(last);
                        bestGain = Math.max(last + secondLast, bestGain);
                    }
                }
                R += sz;
            }

            // before moving the left endpoint L, backup the value of bestGain
            int tmp_bestGain = bestGain;
            // value of the first element of subZeroBlocks before moving the left endpoint
            int tmp_firstValue = subZeroBlocks.isEmpty()
                ? -1
                : subZeroBlocks.peekFirst();
            // the number of digits added from the left during the process of recording the movement of the left endpoint L
            int cnt = 0;

            while (L >= l) {
                int sz = Math.min(L - l + 1, left[L]);
                if (s.charAt(L) == '0') {
                    if (!subZeroBlocks.isEmpty() && s.charAt(L + 1) == '0') {
                        subZeroBlocks.offerFirst(
                            subZeroBlocks.pollFirst() + sz
                        );
                    } else {
                        subZeroBlocks.offerFirst(sz);
                        cnt++;
                    }
                    if (subZeroBlocks.size() >= 2) {
                        int first = subZeroBlocks.peekFirst();
                        subZeroBlocks.pollFirst();
                        int second = subZeroBlocks.peekFirst();
                        subZeroBlocks.offerFirst(first);
                        bestGain = Math.max(first + second, bestGain);
                    }
                }
                L -= sz;
            }

            // answering inquiries
            ans.set(qid, bestGain + cnt1);
            // restore left endpoint L
            L = (bid + 1) * block_size - 1;
            // restore bestGain
            bestGain = tmp_bestGain;
            // restore subZeroBlocks
            for (int j = 0; j < cnt; j++) {
                subZeroBlocks.pollFirst();
            }
            if (tmp_firstValue != -1) {
                subZeroBlocks.pollFirst();
                subZeroBlocks.offerFirst(tmp_firstValue);
            }
        }
        return ans;
    }

    private int bruteForce(String s, int l, int r) {
        int i = l;
        int best = 0;
        int prev = Integer.MIN_VALUE;

        while (i <= r) {
            int start = i;
            while (i <= r && s.charAt(i) == s.charAt(start)) {
                i++;
            }
            if (s.charAt(start) == '0') {
                int cur = i - start;
                if (prev != Integer.MIN_VALUE && prev + cur > best) {
                    best = prev + cur;
                }
                prev = cur;
            }
        }
        return best;
    }
}
