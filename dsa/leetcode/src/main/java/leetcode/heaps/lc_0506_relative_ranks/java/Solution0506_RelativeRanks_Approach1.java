package leetcode.heaps.lc_0506_relative_ranks.java;

// Problem: Relative Ranks
// Approach 1/3: Official Editorial #1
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
public class Solution0506_RelativeRanks_Approach1 {
    public String[] findRelativeRanks(int[] score) {
        int N = score.length;
        int[] scoreCopy = new int[N];
        System.arraycopy(score, 0, scoreCopy, 0, N);
       
        // Save the index of each athlete
        Map<Integer, Integer> scoreToIndex = new HashMap<>();
        for (int i = 0; i < N; i++) {
            scoreToIndex.put(scoreCopy[i], i);
        }
        
        // Sort scoreCopy in ascending order
        Arrays.sort(scoreCopy);

        // Assign ranks to athletes
        // Traverse scoreCopy in reverse
        String[] rank = new String[N]; 
        for (int i = 0; i < N; i++) {
            if (i == 0) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Gold Medal";
            } else if (i == 1) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Silver Medal";
            } else if (i == 2) {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = "Bronze Medal";
            } else {
                rank[scoreToIndex.get(scoreCopy[N - i - 1])] = Integer.toString(i + 1);
            }
        }
        
        return rank;
    }
}
