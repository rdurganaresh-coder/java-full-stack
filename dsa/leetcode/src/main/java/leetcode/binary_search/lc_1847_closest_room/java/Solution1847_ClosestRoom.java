package leetcode.binary_search.lc_1847_closest_room.java;

// Problem: Closest Room
// Approach 1/1: It's the First Time that I Reorder Queries :)
// Source: https://leetcode.com/problems/closest-room/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1847 - Closest Room (Hard)
 *
 * There is a hotel with n rooms. The rooms are represented by a 2D integer array rooms where rooms[i] =
 * [roomId_i, size_i] denotes that there is a room with room number roomId_i and size equal to size_i. Each
 * roomId_i is guaranteed to be unique.
 *
 * You are also given k queries in a 2D array queries where queries[j] = [preferred_j, minSize_j]. The
 * answer to the j^th query is the room number id of a room such that:
 *
 * - The room has a size of at least minSize_j, and
 *
 * - abs(id - preferred_j) is minimized, where abs(x) is the absolute value of x.
 *
 * If there is a tie in the absolute difference, then use the room with the smallest such id. If there is no
 * such room, the answer is -1.
 *
 * Return an array answer of length k where answer[j] contains the answer to the j^th query.
 *
 * Example 1:
 *
 * Input: rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]]
 * Output: [3,-1,3]
 * Explanation: The answers to the queries are as follows:
 * Query = [3,1]: Room number 3 is the closest as abs(3 - 3) = 0, and its size of 2 is at least 1. The
 * answer is 3.
 * Query = [3,3]: There are no rooms with a size of at least 3, so the answer is -1.
 * Query = [5,2]: Room number 3 is the closest as abs(3 - 5) = 2, and its size of 2 is at least 2. The
 * answer is 3.
 *
 * Example 2:
 *
 * Input: rooms = [[1,4],[2,3],[3,5],[4,1],[5,2]], queries = [[2,3],[2,4],[2,5]]
 * Output: [2,1,3]
 * Explanation: The answers to the queries are as follows:
 * Query = [2,3]: Room number 2 is the closest as abs(2 - 2) = 0, and its size of 3 is at least 3. The
 * answer is 2.
 * Query = [2,4]: Room numbers 1 and 3 both have sizes of at least 4. The answer is 1 since it is smaller.
 * Query = [2,5]: Room number 3 is the only room with a size of at least 5. The answer is 3.
 *
 * Constraints:
 *
 * - n == rooms.length
 *
 * - 1 <= n <= 10^5
 *
 * - k == queries.length
 *
 * - 1 <= k <= 10^4
 *
 * - 1 <= roomId_i, preferred_j <= 10^7
 *
 * - 1 <= size_i, minSize_j <= 10^7
 */
public class Solution1847_ClosestRoom {
    public int[] closestRoom(int[][] rooms, int[][] queries) {
        int len = rooms.length, q = queries.length;
        // sort by size asc
        Arrays.sort(rooms, (A, B) -> A[1] - B[1]);


        // extend queries
        int[][] items = new int[q][4];
        for (int i = 0; i < q; i++) {
            int[] item = items[i];
            // original index before sorting, used to restore for final result
            item[2] = i;
            item[0] = queries[i][0]; // preferred
            item[1] = queries[i][1]; // minSize
            // item[3]: outcome
        }
        // sort queries by minSize desc
        Arrays.sort(items, (A, B) -> B[1] - A[1]);


        // sf: index in rooms so far, in desc order
        // maxAvail: max size of rooms
        int sf = len - 1, maxAvail = rooms[len - 1][1];
        TreeSet<Integer> list = new TreeSet<Integer>();
        for (int[] item: items) {
            int preferred = item[0], minSize = item[1];
            int outcome = -1;
            if (minSize <= maxAvail) {
                for (; sf > -1 && rooms[sf][1] >= minSize; sf--) {
                    int roomId = rooms[sf][0];
                    list.add(roomId);
                }

                if (list.size() > 0) {
                    Integer outcomeL = list.floor(preferred);
                    if (outcomeL == null)   outcomeL = Integer.MIN_VALUE;
                    Integer outcomeR = list.ceiling(preferred);
                    if (outcomeR == null)   outcomeR = Integer.MAX_VALUE;

                    // use long to avoid overflow
                    long Preferred = (long)preferred;
                    long distL = Preferred - outcomeL, distR = outcomeR - Preferred;
                    if (distL <= distR)
                        outcome = outcomeL;
                    else
                        outcome = outcomeR;
                }
            }

            // save outcome to extract later
            item[3] = outcome;
        }


        // restore queries to obtain final result
        Arrays.sort(items, (A, B) -> A[2] - B[2]);
        int[] result = new int[q];
        for (int i = 0; i < q; i++)
            result[i] = items[i][3]; // extract outcome


        return result;
    }
}
