package leetcode.arrays.lc_0765_couples_holding_hands.java;

// Problem: Couples Holding Hands
// Approach 1/3:  💑 Easy Explanation using Arrays & Cyclic sort🎯| Java, JavaScript, C++, Python🔥| no Graph & DSU❌
// Source: https://leetcode.com/problems/couples-holding-hands/

import java.util.*;

// Java
/**
 * [PROBLEM STATEMENT]
 * #765 - Couples Holding Hands (Hard)
 *
 * There are n couples sitting in 2n seats arranged in a row and want to hold hands.
 *
 * The people and seats are represented by an integer array row where row[i] is the ID of the person sitting
 * in the i^th seat. The couples are numbered in order, the first couple being (0, 1), the second couple
 * being (2, 3), and so on with the last couple being (2n - 2, 2n - 1).
 *
 * Return the minimum number of swaps so that every couple is sitting side by side. A swap consists of
 * choosing any two people, then they stand up and switch seats.
 *
 * Example 1:
 *
 * Input: row = [0,2,1,3]
 * Output: 1
 * Explanation: We only need to swap the second (row[1]) and third (row[2]) person.
 *
 * Example 2:
 *
 * Input: row = [3,2,0,1]
 * Output: 0
 * Explanation: All couples are already seated side by side.
 *
 * Constraints:
 *
 * - 2n == row.length
 *
 * - 2 <= n <= 30
 *
 * - 0 <= row[i] < 2n
 *
 * - All the elements of row are unique.
 */
public class Solution0765_CouplesHoldingHands_Approach1 {
    public int minSwapsCouples(int[] row) {
        int swaps = 0;
        int n = row.length;
        int[] position = new int[n];

        // Map each person to their seat index
        for (int i = 0; i < n; i++) {
            position[row[i]] = i;
        }

        // Process pairs of seats
        for (int i = 0; i < n; i += 2) {
            int first = row[i];
            int second = row[i + 1];
            int expectedSecond = first ^ 1; // Partner of first person

            if (second != expectedSecond) {
                swaps++;
                int partnerIndex = position[expectedSecond];

                // Swap second person with the correct partner
                swap(row, i + 1, partnerIndex);

                // Update position map after swap
                position[second] = partnerIndex;
                position[expectedSecond] = i + 1;
            }
        }
        return swaps;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
