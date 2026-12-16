package leetcode.arrays.lc_1010_pairs_of_songs_with_total_durations_divisible_by_60.java;

// Problem: Pairs of Songs With Total Durations Divisible by 60
// Approach 1/1: 1 ms Beats 97.68% || with INDIAN tAdka || [CPP/JAVA/PY]  --code || Pure Intution
// Source: https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1010 - Pairs of Songs With Total Durations Divisible by 60 (Medium)
 *
 * You are given a list of songs where the i^th song has a duration of time[i] seconds.
 *
 * Return the number of pairs of songs for which their total duration in seconds is divisible by 60.
 * Formally, we want the number of indices i, j such that i < j with (time[i] + time[j]) % 60 == 0.
 *
 * Example 1:
 *
 * Input: time = [30,20,150,100,40]
 * Output: 3
 * Explanation: Three pairs have a total duration divisible by 60:
 * (time[0] = 30, time[2] = 150): total duration 180
 * (time[1] = 20, time[3] = 100): total duration 120
 * (time[1] = 20, time[4] = 40): total duration 60
 *
 * Example 2:
 *
 * Input: time = [60,60,60]
 * Output: 3
 * Explanation: All three pairs have a total duration of 120, which is divisible by 60.
 *
 * Constraints:
 *
 * - 1 <= time.length <= 6 * 10^4
 *
 * - 1 <= time[i] <= 500
 */
public class Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60 {
    public int numPairsDivisibleBy60(int[] time) {
        int[] remainders = new int[60];
        for (int t : time) {
            remainders[t % 60]++;
        }

        long count = 0;

        // Case 1: Songs with remainder 0
        count += (long)remainders[0] * (remainders[0] - 1) / 2;

        // Case 2: Songs with remainder 30
        count += (long)remainders[30] * (remainders[30] - 1) / 2;

        // Case 3: Complementary pairs (i and 60 - i)
        for (int i = 1; i < 30; i++) {
            count += (long)remainders[i] * remainders[60 - i];
        }

        return (int)count;
    }
}
