package leetcode.dp.lc_3363_find_the_maximum_number_of_fruits_collected.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1}.
 * Problem: Find the Maximum Number of Fruits Collected - https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1Test {

    private final Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1 solution = new Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  fruits = [[1,2,3,4],[5,6,8,7],[9,10,11,12],[13,14,15,16]]
        // Output: 100
        int[][] fruits = new int[][]{{1, 2, 3, 4}, {5, 6, 8, 7}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int expected = 100;

        int actual = solution.maxCollectedFruits(fruits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  fruits = [[1,1],[1,1]]
        // Output: 4
        int[][] fruits = new int[][]{{1, 1}, {1, 1}};
        int expected = 4;

        int actual = solution.maxCollectedFruits(fruits);

        assertEquals(expected, actual);
    }
}
