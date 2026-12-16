package leetcode.arrays.lc_1128_number_of_equivalent_domino_pairs.java;

// Problem: Number of Equivalent Domino Pairs
// Approach 3/3: [Java/Python 3] O(n) code with brief explanation and analysis.
// Source: https://leetcode.com/problems/number-of-equivalent-domino-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1128 - Number of Equivalent Domino Pairs (Easy)
 *
 * Given a list of dominoes, dominoes[i] = [a, b] is equivalent to dominoes[j] = [c, d] if and only if
 * either (a == c and b == d), or (a == d and b == c) - that is, one domino can be rotated to be equal to
 * another domino.
 *
 * Return the number of pairs (i, j) for which 0 <= i < j < dominoes.length, and dominoes[i] is equivalent
 * to dominoes[j].
 *
 * Example 1:
 *
 * Input: dominoes = [[1,2],[2,1],[3,4],[5,6]]
 * Output: 1
 *
 * Example 2:
 *
 * Input: dominoes = [[1,2],[1,2],[1,1],[1,2],[2,2]]
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= dominoes.length <= 4 * 10^4
 *
 * - dominoes[i].length == 2
 *
 * - 1 <= dominoes[i][j] <= 9
 */
public class Solution1128_NumberOfEquivalentDominoPairs_Approach3 {
    public int numEquivDominoPairs(int[][] dominoes) {
            int cnt = 0;
            Map<Integer, Integer> map = new HashMap<>();
            for (int[] a : dominoes) {
                int max = Math.max(a[0], a[1]), min = Math.min(a[0], a[1]);
                int key = min * 10 + max;
                int pairs = map.getOrDefault(key, 0); // the number of dominoes already in the map is the number of the newly found pairs.
                cnt += pairs;
                map.put(key, 1 + pairs);                     
            }
            return cnt;
        }
}
