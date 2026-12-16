package leetcode.arrays.lc_1298_maximum_candies_you_can_get_from_boxes.java;

// Problem: Maximum Candies You Can Get from Boxes
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1298 - Maximum Candies You Can Get from Boxes (Hard)
 *
 * You have n boxes labeled from 0 to n - 1. You are given four arrays: status, candies, keys, and
 * containedBoxes where:
 *
 * - status[i] is 1 if the i^th box is open and 0 if the i^th box is closed,
 *
 * - candies[i] is the number of candies in the i^th box,
 *
 * - keys[i] is a list of the labels of the boxes you can open after opening the i^th box.
 *
 * - containedBoxes[i] is a list of the boxes you found inside the i^th box.
 *
 * You are given an integer array initialBoxes that contains the labels of the boxes you initially have. You
 * can take all the candies in any open box and you can use the keys in it to open new boxes and you also
 * can use the boxes you find in it.
 *
 * Return the maximum number of candies you can get following the rules above.
 *
 * Example 1:
 *
 * Input: status = [1,0,1,0], candies = [7,5,4,100], keys = [[],[],[1],[]], containedBoxes =
 * [[1,2],[3],[],[]], initialBoxes = [0]
 * Output: 16
 * Explanation: You will be initially given box 0. You will find 7 candies in it and boxes 1 and 2.
 * Box 1 is closed and you do not have a key for it so you will open box 2. You will find 4 candies and a
 * key to box 1 in box 2.
 * In box 1, you will find 5 candies and box 3 but you will not find a key to box 3 so box 3 will remain closed.
 * Total number of candies collected = 7 + 4 + 5 = 16 candy.
 *
 * Example 2:
 *
 * Input: status = [1,0,0,0,0,0], candies = [1,1,1,1,1,1], keys = [[1,2,3,4,5],[],[],[],[],[]],
 * containedBoxes = [[1,2,3,4,5],[],[],[],[],[]], initialBoxes = [0]
 * Output: 6
 * Explanation: You have initially box 0. Opening it you can find boxes 1,2,3,4 and 5 and their keys.
 * The total number of candies will be 6.
 *
 * Constraints:
 *
 * - n == status.length == candies.length == keys.length == containedBoxes.length
 *
 * - 1 <= n <= 1000
 *
 * - status[i] is either 0 or 1.
 *
 * - 1 <= candies[i] <= 1000
 *
 * - 0 <= keys[i].length <= n
 *
 * - 0 <= keys[i][j] < n
 *
 * - All values of keys[i] are unique.
 *
 * - 0 <= containedBoxes[i].length <= n
 *
 * - 0 <= containedBoxes[i][j] < n
 *
 * - All values of containedBoxes[i] are unique.
 *
 * - Each box is contained in one box at most.
 *
 * - 0 <= initialBoxes.length <= n
 *
 * - 0 <= initialBoxes[i] < n
 */
public class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1 {

    public int maxCandies(
        int[] status,
        int[] candies,
        int[][] keys,
        int[][] containedBoxes,
        int[] initialBoxes
    ) {
        int n = status.length;
        boolean[] canOpen = new boolean[n];
        boolean[] hasBox = new boolean[n];
        boolean[] used = new boolean[n];

        for (int i = 0; i < n; ++i) {
            canOpen[i] = (status[i] == 1);
        }

        Queue<Integer> q = new LinkedList<>();
        int ans = 0;
        for (int box : initialBoxes) {
            hasBox[box] = true;
            if (canOpen[box]) {
                q.offer(box);
                used[box] = true;
                ans += candies[box];
            }
        }

        while (!q.isEmpty()) {
            int bigBox = q.poll();
            for (int key : keys[bigBox]) {
                canOpen[key] = true;
                if (!used[key] && hasBox[key]) {
                    q.offer(key);
                    used[key] = true;
                    ans += candies[key];
                }
            }
            for (int box : containedBoxes[bigBox]) {
                hasBox[box] = true;
                if (!used[box] && canOpen[box]) {
                    q.offer(box);
                    used[box] = true;
                    ans += candies[box];
                }
            }
        }

        return ans;
    }
}
