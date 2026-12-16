package leetcode.arrays.lc_3017_count_the_number_of_houses_at_a_certain_distance_ii.java;

// Problem: Count the Number of Houses at a Certain Distance II
// Approach 1/1: ☕ Java solution
// Source: https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3017 - Count the Number of Houses at a Certain Distance II (Hard)
 *
 * You are given three positive integers n, x, and y.
 *
 * In a city, there exist houses numbered 1 to n connected by n streets. There is a street connecting the
 * house numbered i with the house numbered i + 1 for all 1 <= i <= n - 1 . An additional street connects
 * the house numbered x with the house numbered y.
 *
 * For each k, such that 1 <= k <= n, you need to find the number of pairs of houses (house_1, house_2) such
 * that the minimum number of streets that need to be traveled to reach house_2 from house_1 is k.
 *
 * Return a 1-indexed array result of length n where result[k] represents the total number of pairs of
 * houses such that the minimum streets required to reach one house from the other is k.
 *
 * Note that x and y can be equal.
 *
 * Example 1:
 *
 * Input: n = 3, x = 1, y = 3
 * Output: [6,0,0]
 * Explanation: Let's look at each pair of houses:
 * - For the pair (1, 2), we can go from house 1 to house 2 directly.
 * - For the pair (2, 1), we can go from house 2 to house 1 directly.
 * - For the pair (1, 3), we can go from house 1 to house 3 directly.
 * - For the pair (3, 1), we can go from house 3 to house 1 directly.
 * - For the pair (2, 3), we can go from house 2 to house 3 directly.
 * - For the pair (3, 2), we can go from house 3 to house 2 directly.
 *
 * Example 2:
 *
 * Input: n = 5, x = 2, y = 4
 * Output: [10,8,2,0,0]
 * Explanation: For each distance k the pairs are:
 * - For k == 1, the pairs are (1, 2), (2, 1), (2, 3), (3, 2), (2, 4), (4, 2), (3, 4), (4, 3), (4, 5), and
 * (5, 4).
 * - For k == 2, the pairs are (1, 3), (3, 1), (1, 4), (4, 1), (2, 5), (5, 2), (3, 5), and (5, 3).
 * - For k == 3, the pairs are (1, 5), and (5, 1).
 * - For k == 4 and k == 5, there are no pairs.
 *
 * Example 3:
 *
 * Input: n = 4, x = 1, y = 1
 * Output: [6,4,2,0]
 * Explanation: For each distance k the pairs are:
 * - For k == 1, the pairs are (1, 2), (2, 1), (2, 3), (3, 2), (3, 4), and (4, 3).
 * - For k == 2, the pairs are (1, 3), (3, 1), (2, 4), and (4, 2).
 * - For k == 3, the pairs are (1, 4), and (4, 1).
 * - For k == 4, there are no pairs.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= x, y <= n
 */
public class Solution3017_CountTheNumberOfHousesAtACertainDistanceIi {
    public long[] countOfPairs(int n, int x, int y) {
        long[] result = new long[n];
        boolean isLineOnly = false;

        if (x > y) {
            int temp = x;
            x = y;
            y = temp;
        }

        int circleLength = 0;
        int lineLength = 0;

        if (x != y && y - x > 1) {
            int a = x;
            int b = n - y + 1;
            lineLength = a + b;
        } else {
            isLineOnly = true;
            lineLength = n;
        }

        for (int d = 1; d <= lineLength; d++) {
            result[d - 1] = (lineLength - d) * 2;
        }

        if (!isLineOnly) {
            for (int i = 1; i < x; i++) {
                result[x - i] -= 2;
            }
            result[0] -= 2;
            for (int i = y + 1; i <= n; i++) {
                result[i - y] -= 2;
            }
        }

        if (isLineOnly) {
            return result;
        }

        long[] circleDP = new long[n];
        long[] prefixSum = new long[n];

        if (x != y && y - x > 1) {
            int l = y - x + 1;
            circleLength = l;
            int half = (l - 1) / 2;

            for (int i = 0; i < half; i++) {
                circleDP[i] = l * 2;
                result[i] += circleDP[i];
            }

            if ((l - 1) % 2 == 1) {
                circleDP[half] += l;
                result[half] += l;
            }

            for (int i = 0; i <= half; i++) {
                circleDP[i] /= l;
            }

            long sum = 0;
            for (int i = 0; i < n; i++) {
                prefixSum[i] = circleDP[i] + sum;
                sum = prefixSum[i];
            }
        }

        if (x > 1) {
            int len = x - 1;
            for (int i = n - 1; i >= 0; i--) {
                int left = i - len;
                int right = i - 1;
                if (right < 0) break;
                result[i] += rangeSum(prefixSum, left, right) * 2;
            }
        }

        if (y < n) {
            int len = n - y;
            for (int i = n - 1; i >= 0; i--) {
                int left = i - len;
                int right = i - 1;
                if (right < 0) break;
                result[i] += rangeSum(prefixSum, left, right) * 2;
            }
        }

        return result;
    }

    private long rangeSum(long[] prefix, int l, int r) {
        long pre = l - 1 >= 0 ? prefix[l - 1] : 0;
        return prefix[r] - pre;
    }
}
