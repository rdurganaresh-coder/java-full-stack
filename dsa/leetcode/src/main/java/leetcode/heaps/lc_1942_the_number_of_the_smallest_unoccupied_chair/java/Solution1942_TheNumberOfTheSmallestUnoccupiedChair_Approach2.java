package leetcode.heaps.lc_1942_the_number_of_the_smallest_unoccupied_chair.java;

// Problem: The Number of the Smallest Unoccupied Chair
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1942 - The Number of the Smallest Unoccupied Chair (Medium)
 *
 * There is a party where n friends numbered from 0 to n - 1 are attending. There is an infinite number of
 * chairs in this party that are numbered from 0 to infinity. When a friend arrives at the party, they sit
 * on the unoccupied chair with the smallest number.
 *
 * - For example, if chairs 0, 1, and 5 are occupied when a friend comes, they will sit on chair number 2.
 *
 * When a friend leaves the party, their chair becomes unoccupied at the moment they leave. If another
 * friend arrives at that same moment, they can sit in that chair.
 *
 * You are given a 0-indexed 2D integer array times where times[i] = [arrival_i, leaving_i], indicating the
 * arrival and leaving times of the i^th friend respectively, and an integer targetFriend. All arrival times
 * are distinct.
 *
 * Return the chair number that the friend numbered targetFriend will sit on.
 *
 * Example 1:
 *
 * Input: times = [[1,4],[2,3],[4,6]], targetFriend = 1
 * Output: 1
 * Explanation:
 * - Friend 0 arrives at time 1 and sits on chair 0.
 * - Friend 1 arrives at time 2 and sits on chair 1.
 * - Friend 1 leaves at time 3 and chair 1 becomes empty.
 * - Friend 0 leaves at time 4 and chair 0 becomes empty.
 * - Friend 2 arrives at time 4 and sits on chair 0.
 * Since friend 1 sat on chair 1, we return 1.
 *
 * Example 2:
 *
 * Input: times = [[3,10],[1,5],[2,6]], targetFriend = 0
 * Output: 2
 * Explanation:
 * - Friend 1 arrives at time 1 and sits on chair 0.
 * - Friend 2 arrives at time 2 and sits on chair 1.
 * - Friend 0 arrives at time 3 and sits on chair 2.
 * - Friend 1 leaves at time 5 and chair 0 becomes empty.
 * - Friend 2 leaves at time 6 and chair 1 becomes empty.
 * - Friend 0 leaves at time 10 and chair 2 becomes empty.
 * Since friend 0 sat on chair 2, we return 2.
 *
 * Constraints:
 *
 * - n == times.length
 *
 * - 2 <= n <= 10^4
 *
 * - times[i].length == 2
 *
 * - 1 <= arrival_i < leaving_i <= 10^5
 *
 * - 0 <= targetFriend <= n - 1
 *
 * - Each arrival_i time is distinct.
 */
public class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2 {

    public int smallestChair(int[][] times, int targetFriend) {
        List<int[]> events = new ArrayList<>(); // To store both arrival and leave events

        // Populate events with {arrival, friendIndex} and {leave, -friendIndex}
        for (int i = 0; i < times.length; i++) {
            events.add(new int[] { times[i][0], i }); // Friend arrives
            events.add(new int[] { times[i][1], ~i }); // Friend leaves
        }

        Collections.sort(events, (a, b) -> a[0] - b[0]); // Sort events by time

        PriorityQueue<Integer> availableChairs = new PriorityQueue<>(); // Min-heap for available chairs
        PriorityQueue<int[]> occupiedChairs = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        ); // Min-heap to track when chairs will be vacated

        for (int i = 0; i < times.length; i++) {
            availableChairs.add(i); // Initially all chairs are free
        }

        for (int[] event : events) {
            int time = event[0];
            int friendIndex = event[1];

            // Free up chairs when friends leave
            while (
                !occupiedChairs.isEmpty() && occupiedChairs.peek()[0] <= time
            ) {
                availableChairs.add(occupiedChairs.poll()[1]);
            }
            if (friendIndex >= 0) { // Friend arrives
                int chair = availableChairs.poll();
                if (friendIndex == targetFriend) {
                    return chair;
                }
                occupiedChairs.add(new int[] { times[friendIndex][1], chair }); // Mark when the chair will be vacated
            }
        }

        return -1; // Should never reach here
    }
}
