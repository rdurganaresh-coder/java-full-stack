package leetcode.math_bits.lc_1386_cinema_seat_allocation.java;

// Problem: Cinema Seat Allocation
// Approach 2/3: ✅Key Observation + Greedy | Step-by-Step Intuition + O(m log m)✨
// Source: https://leetcode.com/problems/cinema-seat-allocation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1386 - Cinema Seat Allocation (Medium)
 *
 * A cinema has n rows of seats, numbered from 1 to n. Each row has 10 seats, numbered from 1 to 10.
 *
 * You are given a 2D integer array reservedSeats, where reservedSeats[i] = [row_i, seat_i] means that seat
 * seat_i in row row_i is already reserved.
 *
 * A four-person group must be assigned to four seats in the same row. The group can be seated in one of the
 * following seat blocks:
 *
 * - seats 2, 3, 4, 5
 *
 * - seats 4, 5, 6, 7
 *
 * - seats 6, 7, 8, 9
 *
 * A block can be used only if none of its seats are reserved. Each seat can be assigned to at most one group.
 *
 * Return an integer denoting the maximum number of four-person groups that can be assigned.
 *
 * Example 1:
 *
 * Input: n = 3, reservedSeats = [[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]
 * Output: 4
 * Explanation: The figure above shows an optimal allocation of four groups. Seats marked in blue are
 * already reserved, and each set of four contiguous seats marked in orange is assigned to one group.
 *
 * Example 2:
 *
 * Input: n = 2, reservedSeats = [[2,1],[1,8],[2,6]]
 * Output: 2
 *
 * Example 3:
 *
 * Input: n = 4, reservedSeats = [[4,3],[1,4],[4,6],[1,7]]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 *
 * - 1 <= reservedSeats.length <= min(10 * n, 10^4)
 *
 * - reservedSeats[i] == [row_i, seat_i]
 *
 * - 1 <= row_i <= n
 *
 * - 1 <= seat_i <= 10
 *
 * - All reservedSeats[i] are distinct.
 */
public class Solution1386_CinemaSeatAllocation_Approach2 {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        int l = 0, r = 0, prev = 0;
        int sz = reservedSeats.length;

        Arrays.sort(reservedSeats, (a, b) -> a[0] - b[0]);

        boolean[] isReserved = new boolean[11];
        int ans = 0;

        while (r < sz) {

            // Count rows with no reservations
            ans += 2 * (reservedSeats[r][0] - prev - 1);

            prev = reservedSeats[r][0];

            // Mark all reserved seats in the current row
            while (r < sz && reservedSeats[l][0] == reservedSeats[r][0]) {
                isReserved[reservedSeats[r][1]] = true;
                r++;
            }

            // Check the three possible groups
            boolean twoToFive = check(isReserved, 2, 5);
            boolean fourToSeven = check(isReserved, 4, 7);
            boolean sixToNine = check(isReserved, 6, 9);

            // Two non-overlapping groups
            if (twoToFive && sixToNine) {
                ans += 2;
            }
            // At least one group is available
            else if (twoToFive || fourToSeven || sixToNine) {
                ans++;
            }

            l = r;

            // Reset for the next row
            Arrays.fill(isReserved, false);
        }

        // Remaining rows are completely empty
        ans += 2 * (n - prev);

        return ans;
    }

    public boolean check(boolean[] b, int l, int r) {
        for (int i = l; i <= r; i++) {
            if (b[i]) {
                return false;
            }
        }
        return true;
    }
}
