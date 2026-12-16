package leetcode.dp.lc_1105_filling_bookcase_shelves.java;

// Problem: Filling Bookcase Shelves
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/filling-bookcase-shelves/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1105 - Filling Bookcase Shelves (Medium)
 *
 * You are given an array books where books[i] = [thickness_i, height_i] indicates the thickness and height
 * of the i^th book. You are also given an integer shelfWidth.
 *
 * We want to place these books in order onto bookcase shelves that have a total width shelfWidth.
 *
 * We choose some of the books to place on this shelf such that the sum of their thickness is less than or
 * equal to shelfWidth, then build another level of the shelf of the bookcase so that the total height of
 * the bookcase has increased by the maximum height of the books we just put down. We repeat this process
 * until there are no more books to place.
 *
 * Note that at each step of the above process, the order of the books we place is the same order as the
 * given sequence of books.
 *
 * - For example, if we have an ordered list of 5 books, we might place the first and second book onto the
 * first shelf, the third book on the second shelf, and the fourth and fifth book on the last shelf.
 *
 * Return the minimum possible height that the total bookshelf can be after placing shelves in this manner.
 *
 * Example 1:
 *
 * Input: books = [[1,1],[2,3],[2,3],[1,1],[1,1],[1,1],[1,2]], shelfWidth = 4
 * Output: 6
 * Explanation:
 * The sum of the heights of the 3 shelves is 1 + 3 + 2 = 6.
 * Notice that book number 2 does not have to be on the first shelf.
 *
 * Example 2:
 *
 * Input: books = [[1,3],[2,4],[3,2]], shelfWidth = 6
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= books.length <= 1000
 *
 * - 1 <= thickness_i <= shelfWidth <= 1000
 *
 * - 1 <= height_i <= 1000
 */
public class Solution1105_FillingBookcaseShelves_Approach1 {

    public int minHeightShelves(int[][] books, int shelfWidth) {
        // Cache to store previous computations
        int[][] memo = new int[books.length][shelfWidth + 1];
        return dpHelper(books, shelfWidth, memo, 0, shelfWidth, 0);
    }

    private int dpHelper(
        int[][] books,
        int shelfWidth,
        int[][] memo,
        int i,
        int remainingShelfWidth,
        int maxHeight
    ) {
        // Return height of current shelf
        if (i == books.length) return maxHeight;
        // Return answer if already computed
        if (memo[i][remainingShelfWidth] != 0) {
            return memo[i][remainingShelfWidth];
        } else {
            int[] currentBook = books[i];
            // Calculate the height of the bookcase if we put the current book on the new shelf
            int option1Height =
                maxHeight +
                dpHelper(
                    books,
                    shelfWidth,
                    memo,
                    i + 1,
                    shelfWidth - currentBook[0],
                    currentBook[1]
                );
            int option2Height = Integer.MAX_VALUE;
            if (remainingShelfWidth >= currentBook[0]) {
                int maxHeightUpdated = Math.max(maxHeight, currentBook[1]);
                // Calculate height of the bookcase if we put the current book on the current shelf
                option2Height = dpHelper(
                    books,
                    shelfWidth,
                    memo,
                    i + 1,
                    remainingShelfWidth - currentBook[0],
                    maxHeightUpdated
                );
            }
            // Store the smaller result in cache
            memo[i][remainingShelfWidth] = Math.min(
                option1Height,
                option2Height
            );
            return memo[i][remainingShelfWidth];
        }
    }
}
