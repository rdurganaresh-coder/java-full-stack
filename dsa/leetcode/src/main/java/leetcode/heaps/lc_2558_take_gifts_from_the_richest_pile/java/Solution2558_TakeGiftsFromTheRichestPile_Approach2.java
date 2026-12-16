package leetcode.heaps.lc_2558_take_gifts_from_the_richest_pile.java;

// Problem: Take Gifts From the Richest Pile
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/take-gifts-from-the-richest-pile/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2558 - Take Gifts From the Richest Pile (Easy)
 *
 * You are given an integer array gifts denoting the number of gifts in various piles. Every second, you do
 * the following:
 *
 * - Choose the pile with the maximum number of gifts.
 *
 * - If there is more than one pile with the maximum number of gifts, choose any.
 *
 * - Reduce the number of gifts in the pile to the floor of the square root of the original number of gifts
 * in the pile.
 *
 * Return the number of gifts remaining after k seconds.
 *
 * Example 1:
 *
 * Input: gifts = [25,64,9,4,100], k = 4
 * Output: 29
 * Explanation:
 * The gifts are taken in the following way:
 * - In the first second, the last pile is chosen and 10 gifts are left behind.
 * - Then the second pile is chosen and 8 gifts are left behind.
 * - After that the first pile is chosen and 5 gifts are left behind.
 * - Finally, the last pile is chosen again and 3 gifts are left behind.
 * The final remaining gifts are [5,8,9,4,3], so the total number of gifts remaining is 29.
 *
 * Example 2:
 *
 * Input: gifts = [1,1,1,1], k = 4
 * Output: 4
 * Explanation:
 * In this case, regardless which pile you choose, you have to leave behind 1 gift in each pile.
 * That is, you can't take any pile with you.
 * So, the total gifts remaining are 4.
 *
 * Constraints:
 *
 * - 1 <= gifts.length <= 10^3
 *
 * - 1 <= gifts[i] <= 10^9
 *
 * - 1 <= k <= 10^3
 */
public class Solution2558_TakeGiftsFromTheRichestPile_Approach2 {

    public long pickGifts(int[] gifts, int k) {
        int n = gifts.length;

        // Create a list from the gifts array and sort it
        List<Integer> sortedGifts = new ArrayList<>();
        for (int gift : gifts) {
            sortedGifts.add(gift);
        }
        Collections.sort(sortedGifts);

        // Perform the operation k times
        for (int i = 0; i < k; i++) {
            // Get the largest element (last element in the sorted list)
            int maxElement = sortedGifts.get(n - 1);
            sortedGifts.remove(n - 1);

            // Calculate the square root of the max element
            int sqrtElement = (int) Math.floor(Math.sqrt(maxElement));

            // Find the index where the square root should be inserted
            int spotOfSqrt = Collections.binarySearch(sortedGifts, sqrtElement);

            // If the value isn't found, binarySearch returns a negative index
            if (spotOfSqrt < 0) {
                spotOfSqrt = -(spotOfSqrt + 1);
            }

            sortedGifts.add(spotOfSqrt, sqrtElement); // Insert the square root at the correct index
        }

        // Calculate the sum of the remaining gifts in the array
        long numberOfRemainingGifts = 0;
        for (int gift : sortedGifts) {
            numberOfRemainingGifts += gift;
        }

        return numberOfRemainingGifts;
    }
}
