package leetcode.trees.lc_2286_booking_concert_tickets_in_groups.java;

// Problem: Booking Concert Tickets in Groups
// Approach 1/2: Segment Tree solution - logn for scatter and gather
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
public class Solution2286_BookingConcertTicketsInGroups_Approach1 {
    class BookMyShow {
        private final SNode root;
        private final int seatsPerRow;
    
        public BookMyShow(int n, int m) {
            this.root = new SNode(0, n, m, null);
            this.seatsPerRow = m;
        }
    
        public int[] gather(int k, int maxRow) {
            SNode node = root.leftmost(k);
            if (node == null || node.left > maxRow) {
                return new int[]{};
            }
            int freeSeats = node.max;
            node.updateAndPropagate(freeSeats - k);
            return new int[]{node.left, seatsPerRow - freeSeats};
        }
    
        public boolean scatter(int k, int maxRow) {
            long free = root.freeSeats(maxRow);
            if (free < k) {
                return false;
            }
            while (k > 0) {
                SNode n = root.leftmost(1);
                long toSubtract = Math.min(k, n.sum);
                k -= toSubtract;
                n.updateAndPropagate((int) (n.sum - toSubtract));
            }
            return true;
        }
    
    
        static class SNode {
            int left;
            int right;
            SNode lNode;
            SNode rNode;
            SNode parent;
            int max;
            long sum;
    
            public SNode(int left, int right, int free, SNode parent) {
                this.left = left;
                this.right = right;
                this.max = free;
    
                this.parent = parent;
                if (left != right) {
                    int mid = (left + right) / 2;
                    this.lNode = new SNode(left, mid, free, this);
                    this.rNode = new SNode(mid + 1, right, free, this);
                    this.sum = this.lNode.sum + this.rNode.sum;
                } else {
                    this.sum = free;
                }
            }
    
            SNode leftmost(int minFree) {
                if (max < minFree) return null;
                if (left == right) return this;
    
                if (lNode.max >= minFree) return lNode.leftmost(minFree);
                else return rNode.leftmost(minFree);
            }
    
            long freeSeats(int limit) {
                if (right <= limit) return this.sum;
                int mid = (left + right) / 2;
                if (mid >= limit) return lNode.freeSeats(limit);
                else return lNode.freeSeats(limit) + rNode.freeSeats(limit);
            }
    
            void updateAndPropagate(int free) {
                this.max = free;
                this.sum = free;
    
                SNode node = this.parent;
                while (node != null) {
                    node.max = Math.max(node.lNode.max, node.rNode.max);
                    node.sum = node.lNode.sum + node.rNode.sum;
                    node = node.parent;
                }
            }
        }
    }
}
