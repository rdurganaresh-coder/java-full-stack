package leetcode.trees.lc_2286_booking_concert_tickets_in_groups.java;

// Problem: Booking Concert Tickets in Groups
// Approach 2/2: BookMyShow | Segment Tree | Optimized Gather & Scatter | Java
// Source: https://leetcode.com/problems/booking-concert-tickets-in-groups/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2286 - Booking Concert Tickets in Groups (Hard)
 *
 * A concert hall has n rows numbered from 0 to n - 1, each with m seats, numbered from 0 to m - 1. You need
 * to design a ticketing system that can allocate seats in the following cases:
 *
 * - If a group of k spectators can sit together in a row.
 *
 * - If every member of a group of k spectators can get a seat. They may or may not sit together.
 *
 * Note that the spectators are very picky. Hence:
 *
 * - They will book seats only if each member of their group can get a seat with row number less than or
 * equal to maxRow. maxRow can vary from group to group.
 *
 * - In case there are multiple rows to choose from, the row with the smallest number is chosen. If there
 * are multiple seats to choose in the same row, the seat with the smallest number is chosen.
 *
 * Implement the BookMyShow class:
 *
 * - BookMyShow(int n, int m) Initializes the object with n as number of rows and m as number of seats per row.
 *
 * - int[] gather(int k, int maxRow) Returns an array of length 2 denoting the row and seat number
 * (respectively) of the first seat being allocated to the k members of the group, who must sit together. In
 * other words, it returns the smallest possible r and c such that all [c, c + k - 1] seats are valid and
 * empty in row r, and r <= maxRow. Returns [] in case it is not possible to allocate seats to the group.
 *
 * - boolean scatter(int k, int maxRow) Returns true if all k members of the group can be allocated seats in
 * rows 0 to maxRow, who may or may not sit together. If the seats can be allocated, it allocates k seats to
 * the group with the smallest row numbers, and the smallest possible seat numbers in each row. Otherwise,
 * returns false.
 *
 * Example 1:
 *
 * Input
 * ["BookMyShow", "gather", "gather", "scatter", "scatter"]
 * [[2, 5], [4, 0], [2, 0], [5, 1], [5, 1]]
 * Output
 * [null, [0, 0], [], true, false]
 *
 * Explanation
 * BookMyShow bms = new BookMyShow(2, 5); // There are 2 rows with 5 seats each
 * bms.gather(4, 0); // return [0, 0]
 *                   // The group books seats [0, 3] of row 0.
 * bms.gather(2, 0); // return []
 *                   // There is only 1 seat left in row 0,
 *                   // so it is not possible to book 2 consecutive seats.
 * bms.scatter(5, 1); // return True
 *                    // The group books seat 4 of row 0 and seats [0, 3] of row 1.
 * bms.scatter(5, 1); // return False
 *                    // There is only one seat left in the hall.
 *
 * Constraints:
 *
 * - 1 <= n <= 5 * 10^4
 *
 * - 1 <= m, k <= 10^9
 *
 * - 0 <= maxRow <= n - 1
 *
 * - At most 5 * 10^4 calls in total will be made to gather and scatter.
 */
public class Solution2286_BookingConcertTicketsInGroups_Approach2 {
    class BookMyShow {
    
        private final int n;
        private final long m;
    
        // maxTree[node] = maximum remaining seats in this range
        // sumTree[node] = total remaining seats in this range
        private final long[] maxTree;
        private final long[] sumTree;
    
        // First row that is not completely full
        private int firstRow = 0;
    
        public BookMyShow(int n, int m) {
            this.n = n;
            this.m = m;
    
            maxTree = new long[4 * n];
            sumTree = new long[4 * n];
    
            build(1, 0, n - 1);
        }
    
        private void build(int node, int l, int r) {
    
            if (l == r) {
                maxTree[node] = m;
                sumTree[node] = m;
                return;
            }
    
            int mid = l + (r - l) / 2;
    
            build(node * 2, l, mid);
            build(node * 2 + 1, mid + 1, r);
    
            pull(node);
        }
    
        private void pull(int node) {
            maxTree[node] =
                    Math.max(maxTree[node * 2],
                             maxTree[node * 2 + 1]);
    
            sumTree[node] =
                    sumTree[node * 2] +
                    sumTree[node * 2 + 1];
        }
    
        // Update one row
        private void update(int node, int l, int r,
                            int index, long value) {
    
            if (l == r) {
                maxTree[node] = value;
                sumTree[node] = value;
                return;
            }
    
            int mid = l + (r - l) / 2;
    
            if (index <= mid) {
                update(node * 2, l, mid, index, value);
            } else {
                update(node * 2 + 1, mid + 1, r, index, value);
            }
    
            pull(node);
        }
    
        // Find the first row <= maxRow
        // having at least k available seats
        private int findFirst(int node, int l, int r,
                              int maxRow, long k) {
    
            if (l > maxRow || maxTree[node] < k) {
                return -1;
            }
    
            if (l == r) {
                return l;
            }
    
            int mid = l + (r - l) / 2;
    
            // Search left side first
            int result = findFirst(
                    node * 2,
                    l,
                    mid,
                    maxRow,
                    k
            );
    
            if (result != -1) {
                return result;
            }
    
            return findFirst(
                    node * 2 + 1,
                    mid + 1,
                    r,
                    maxRow,
                    k
            );
        }
    
        // Query total seats in [ql, qr]
        private long querySum(int node, int l, int r,
                              int ql, int qr) {
    
            if (qr < l || r < ql) {
                return 0;
            }
    
            if (ql <= l && r <= qr) {
                return sumTree[node];
            }
    
            int mid = l + (r - l) / 2;
    
            return querySum(
                        node * 2,
                        l,
                        mid,
                        ql,
                        qr
                    )
                    +
                    querySum(
                        node * 2 + 1,
                        mid + 1,
                        r,
                        ql,
                        qr
                    );
        }
    
        public int[] gather(int k, int maxRow) {
    
            int row = findFirst(
                    1,
                    0,
                    n - 1,
                    maxRow,
                    k
            );
    
            if (row == -1) {
                return new int[0];
            }
    
            /*
             * Seats in every row are always occupied
             * from left to right.
             *
             * Therefore:
             *
             * starting seat = m - remaining seats
             */
            long remaining = getRemaining(
                    1,
                    0,
                    n - 1,
                    row
            );
    
            int startSeat = (int)(m - remaining);
    
            remaining -= k;
    
            update(
                    1,
                    0,
                    n - 1,
                    row,
                    remaining
            );
    
            if (row == firstRow && remaining == 0) {
                moveFirstRow();
            }
    
            return new int[]{
                    row,
                    startSeat
            };
        }
    
        public boolean scatter(int k, int maxRow) {
    
            // Check total available seats
            long available = querySum(
                    1,
                    0,
                    n - 1,
                    firstRow,
                    maxRow
            );
    
            if (available < k) {
                return false;
            }
    
            /*
             * Allocate from the smallest row number.
             */
            while (k > 0) {
    
                long remaining = getRemaining(
                        1,
                        0,
                        n - 1,
                        firstRow
                );
    
                long take = Math.min(
                        remaining,
                        (long) k
                );
    
                remaining -= take;
                k -= take;
    
                update(
                        1,
                        0,
                        n - 1,
                        firstRow,
                        remaining
                );
    
                if (remaining == 0) {
                    firstRow++;
                }
            }
    
            return true;
        }
    
        // Get remaining seats in one row
        private long getRemaining(int node, int l, int r,
                                  int index) {
    
            if (l == r) {
                return sumTree[node];
            }
    
            int mid = l + (r - l) / 2;
    
            if (index <= mid) {
                return getRemaining(
                        node * 2,
                        l,
                        mid,
                        index
                );
            }
    
            return getRemaining(
                    node * 2 + 1,
                    mid + 1,
                    r,
                    index
            );
        }
    
        private void moveFirstRow() {
            while (firstRow < n) {
    
                long seats = getRemaining(
                        1,
                        0,
                        n - 1,
                        firstRow
                );
    
                if (seats > 0) {
                    break;
                }
    
                firstRow++;
            }
        }
    }
}
