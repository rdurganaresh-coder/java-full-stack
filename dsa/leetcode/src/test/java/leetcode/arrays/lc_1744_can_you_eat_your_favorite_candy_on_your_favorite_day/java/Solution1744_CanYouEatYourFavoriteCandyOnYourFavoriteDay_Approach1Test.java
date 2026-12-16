package leetcode.arrays.lc_1744_can_you_eat_your_favorite_candy_on_your_favorite_day.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1}.
 * Problem: Can You Eat Your Favorite Candy on Your Favorite Day? - https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1Test {

    private final Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1 solution = new Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candiesCount = [7,4,5,3,8], queries = [[0,2,2],[4,2,4],[2,13,1000000000]]
        // Output: [true,false,true]
        int[] candiesCount = new int[]{7, 4, 5, 3, 8};
        int[][] queries = new int[][]{{0, 2, 2}, {4, 2, 4}, {2, 13, 1000000000}};
        boolean[] expected = new boolean[]{true, false, true};

        boolean[] actual = solution.canEat(candiesCount, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candiesCount = [5,2,6,4,1], queries = [[3,1,2],[4,10,3],[3,10,100],[4,100,30],[1,3,1]]
        // Output: [false,true,true,false,false]
        int[] candiesCount = new int[]{5, 2, 6, 4, 1};
        int[][] queries = new int[][]{{3, 1, 2}, {4, 10, 3}, {3, 10, 100}, {4, 100, 30}, {1, 3, 1}};
        boolean[] expected = new boolean[]{false, true, true, false, false};

        boolean[] actual = solution.canEat(candiesCount, queries);

        assertArrayEquals(expected, actual);
    }
}
