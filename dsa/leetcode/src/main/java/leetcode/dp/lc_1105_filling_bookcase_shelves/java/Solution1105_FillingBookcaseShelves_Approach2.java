package leetcode.dp.lc_1105_filling_bookcase_shelves.java;

// Problem: Filling Bookcase Shelves
// Approach 2/3: Official Editorial #2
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
public class Solution1105_FillingBookcaseShelves_Approach2 {

    public int minHeightShelves(int[][] books, int shelfWidth) {
        // dp[i] = minimum height of bookcase containing all books up to and
        // excluding book i
        int[] dp = new int[books.length + 1];

        // base cases
        dp[0] = 0;
        dp[1] = books[0][1];

        for (int i = 2; i <= books.length; i++) {
            // new shelf built to hold current book
            int remainingShelfWidth = shelfWidth - books[i - 1][0];
            int maxHeight = books[i - 1][1];
            dp[i] = books[i - 1][1] + dp[i - 1];

            int j = i - 1;
            // calculate the height when previous books are added onto a new shelf
            while (j > 0 && remainingShelfWidth - books[j - 1][0] >= 0) {
                maxHeight = Math.max(maxHeight, books[j - 1][1]);
                remainingShelfWidth -= books[j - 1][0];
                dp[i] = Math.min(dp[i], maxHeight + dp[j - 1]);
                j--;
            }
        }

        return dp[books.length];
    }
}
