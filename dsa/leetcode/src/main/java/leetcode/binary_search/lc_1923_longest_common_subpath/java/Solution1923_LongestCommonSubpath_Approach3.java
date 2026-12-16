package leetcode.binary_search.lc_1923_longest_common_subpath.java;

// Problem: Longest Common Subpath
// Approach 3/3: JAVA
// Source: https://leetcode.com/problems/longest-common-subpath/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1923 - Longest Common Subpath (Hard)
 *
 * There is a country of n cities numbered from 0 to n - 1. In this country, there is a road connecting
 * every pair of cities.
 *
 * There are m friends numbered from 0 to m - 1 who are traveling through the country. Each one of them will
 * take a path consisting of some cities. Each path is represented by an integer array that contains the
 * visited cities in order. The path may contain a city more than once, but the same city will not be listed
 * consecutively.
 *
 * Given an integer n and a 2D integer array paths where paths[i] is an integer array representing the path
 * of the i^th friend, return the length of the longest common subpath that is shared by every friend's
 * path, or 0 if there is no common subpath at all.
 *
 * A subpath of a path is a contiguous sequence of cities within that path.
 *
 * Example 1:
 *
 * Input: n = 5, paths = [[0,1,2,3,4],
 *                        [2,3,4],
 *                        [4,0,1,2,3]]
 * Output: 2
 * Explanation: The longest common subpath is [2,3].
 *
 * Example 2:
 *
 * Input: n = 3, paths = [[0],[1],[2]]
 * Output: 0
 * Explanation: There is no common subpath shared by the three paths.
 *
 * Example 3:
 *
 * Input: n = 5, paths = [[0,1,2,3,4],
 *                        [4,3,2,1,0]]
 * Output: 1
 * Explanation: The possible longest common subpaths are [0], [1], [2], [3], and [4]. All have a length of 1.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - m == paths.length
 *
 * - 2 <= m <= 10^5
 *
 * - sum(paths[i].length) <= 10^5
 *
 * - 0 <= paths[i][j] < n
 *
 * - The same city is not listed multiple times consecutively in paths[i].
 */
public class Solution1923_LongestCommonSubpath_Approach3 {
    private static final long MOD = (long) 1e11 + 3;
    private static final long BASE = 100003;
    private long[] power;

    public int longestCommonSubpath(int n, int[][] paths) {
        // Find the minimum length among all paths
        int minLen = Integer.MAX_VALUE;
        for (int[] path : paths) {
            minLen = Math.min(minLen, path.length);
        }

        // Precompute powers of BASE up to minLen
        power = new long[minLen + 1];
        power[0] = 1;
        for (int i = 1; i <= minLen; i++) {
            power[i] = mulmod(power[i - 1], BASE, MOD);
        }

        // Binary search for the maximum common subpath length
        int left = 0, right = minLen;
        int result = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (hasCommonSubpath(paths, mid)) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    private boolean hasCommonSubpath(int[][] paths, int len) {
        if (len == 0) return true;

        // Map to store hash frequencies
        Map<Long, Integer> hashFreq = new HashMap<>();

        for (int[] path : paths) {
            if (path.length < len) return false;

            // Compute rolling hash for all subpaths of length `len`
            Set<Long> seenHashes = new HashSet<>();
            long hash = 0;

            // Compute initial hash
            for (int i = 0; i < len; i++) {
                hash = (hash + mulmod(power[len - i], path[i] + 1, MOD)) % MOD;
            }
            seenHashes.add(hash);

            // Slide window to compute subsequent hashes
            for (int i = len; i < path.length; i++) {
                hash = (hash - mulmod(power[len], path[i - len] + 1, MOD) + MOD) % MOD;
                hash = mulmod(hash, BASE, MOD);
                hash = (hash + mulmod(power[1], path[i] + 1, MOD)) % MOD;
                seenHashes.add(hash);
            }

            // Update hash frequencies
            for (long h : seenHashes) {
                hashFreq.put(h, hashFreq.getOrDefault(h, 0) + 1);
                if (hashFreq.get(h) == paths.length) {
                    return true;
                }
            }
        }
        return false;
    }

    private long mulmod(long a, long b, long mod) {
        return ((a % mod) * (b % mod)) % mod;
    }
}
