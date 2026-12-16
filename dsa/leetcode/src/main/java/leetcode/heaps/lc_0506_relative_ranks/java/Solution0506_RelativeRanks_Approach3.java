package leetcode.heaps.lc_0506_relative_ranks.java;

// Problem: Relative Ranks
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/relative-ranks/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #506 - Relative Ranks (Easy)
 *
 * You are given an integer array score of size n, where score[i] is the score of the i^th athlete in a
 * competition. All the scores are guaranteed to be unique.
 *
 * The athletes are placed based on their scores, where the 1^st place athlete has the highest score, the
 * 2^nd place athlete has the 2^nd highest score, and so on. The placement of each athlete determines their
 * rank:
 *
 * - The 1^st place athlete's rank is "Gold Medal".
 *
 * - The 2^nd place athlete's rank is "Silver Medal".
 *
 * - The 3^rd place athlete's rank is "Bronze Medal".
 *
 * - For the 4^th place to the n^th place athlete, their rank is their placement number (i.e., the x^th
 * place athlete's rank is "x").
 *
 * Return an array answer of size n where answer[i] is the rank of the i^th athlete.
 *
 * Example 1:
 *
 * Input: score = [5,4,3,2,1]
 * Output: ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
 * Explanation: The placements are [1^st, 2^nd, 3^rd, 4^th, 5^th].
 *
 * Example 2:
 *
 * Input: score = [10,3,8,9,4]
 * Output: ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
 * Explanation: The placements are [1^st, 5^th, 3^rd, 2^nd, 4^th].
 *
 * Constraints:
 *
 * - n == score.length
 *
 * - 1 <= n <= 10^4
 *
 * - 0 <= score[i] <= 10^6
 *
 * - All the values in score are unique.
 */
public class Solution0506_RelativeRanks_Approach3 {
    private int findMax(int[] score) {
        int maxScore = 0;
        for (int s : score) {
            if (s > maxScore) {
                maxScore = s;
            }
        }
        return maxScore;
    }

    public String[] findRelativeRanks(int[] score) {
        int N = score.length;

        // Add the original index of each score to the array
        // Where the score is the key
        int M = findMax(score);
        int[] scoreToIndex = new int[M + 1];
        for (int i = 0; i < N; i++) {
            scoreToIndex[score[i]] = i + 1;
        }

        final String[] MEDALS = {"Gold Medal", "Silver Medal", "Bronze Medal"};

        // Assign ranks to athletes
        String[] rank = new String[N];
        int place = 1;
        for (int i = M; i >= 0; i--) {
            if (scoreToIndex[i] != 0) {
                int originalIndex = scoreToIndex[i] - 1;
                if (place < 4) {
                    rank[originalIndex] = MEDALS[place - 1];
                } else {
                    rank[originalIndex] = String.valueOf(place);
                }
                place++;
            }
        }
        return rank;
    }
}
