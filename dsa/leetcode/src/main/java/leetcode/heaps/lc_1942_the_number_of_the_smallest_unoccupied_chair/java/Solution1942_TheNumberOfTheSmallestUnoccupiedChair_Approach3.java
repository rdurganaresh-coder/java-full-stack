package leetcode.heaps.lc_1942_the_number_of_the_smallest_unoccupied_chair.java;

// Problem: The Number of the Smallest Unoccupied Chair
// Approach 3/3: Official Editorial #3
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
public class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach3 {

    public int smallestChair(int[][] times, int targetFriend) {
        int targetArrival = times[targetFriend][0];
        Arrays.sort(times, (a, b) -> a[0] - b[0]);

        int nextChair = 0;
        PriorityQueue<int[]> leavingQueue = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );
        TreeSet<Integer> availableChairs = new TreeSet<>();

        for (int[] time : times) {
            int arrival = time[0];
            int leave = time[1];

            // Free up chairs based on current time
            while (
                !leavingQueue.isEmpty() && leavingQueue.peek()[0] <= arrival
            ) {
                availableChairs.add(leavingQueue.poll()[1]);
            }

            int currentChair;
            // Assign chair from available set or increment new chair
            if (!availableChairs.isEmpty()) {
                currentChair = availableChairs.first();
                availableChairs.remove(currentChair);
            } else {
                currentChair = nextChair++;
            }

            // Push current leave time and chair
            leavingQueue.offer(new int[] { leave, currentChair });

            // Check if it's the target friend
            if (arrival == targetArrival) return currentChair;
        }

        return 0;
    }
}
