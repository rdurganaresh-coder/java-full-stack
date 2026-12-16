package leetcode.heaps.lc_1054_distant_barcodes.java;

// Problem: Distant Barcodes
// Approach 1/2: 34 ms Beats 52.84% || with INDIAN tAdka || [CPP / Java / py]  -code
// Source: https://leetcode.com/problems/distant-barcodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1054 - Distant Barcodes (Medium)
 *
 * In a warehouse, there is a row of barcodes, where the i^th barcode is barcodes[i].
 *
 * Rearrange the barcodes so that no two adjacent barcodes are equal. You may return any answer, and it is
 * guaranteed an answer exists.
 *
 * Example 1:
 *
 * Input: barcodes = [1,1,1,2,2,2]
 * Output: [2,1,2,1,2,1]
 *
 * Example 2:
 *
 * Input: barcodes = [1,1,1,1,2,2,3,3]
 * Output: [1,3,1,3,1,2,1,2]
 *
 * Constraints:
 *
 * - 1 <= barcodes.length <= 10000
 *
 * - 1 <= barcodes[i] <= 10000
 */
public class Solution1054_DistantBarcodes_Approach1 {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int code : barcodes) {
            freq.put(code, freq.getOrDefault(code, 0) + 1);
        }

        // Max-heap based on frequency
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            pq.add(new int[]{entry.getValue(), entry.getKey()});
        }

        int n = barcodes.length;
        int[] res = new int[n];
        int i = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int count = curr[0], val = curr[1];
            while (count-- > 0) {
                if (i >= n) i = 1;
                res[i] = val;
                i += 2;
            }
        }

        return res;
    }
}
