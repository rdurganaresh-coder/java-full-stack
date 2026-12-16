package leetcode.dp.lc_1981_minimize_the_difference_between_target_and_chosen_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements}.
 * Problem: Minimize the Difference Between Target and Chosen Elements - https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElementsTest {

    private final Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements solution = new Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,2,3],[4,5,6],[7,8,9]], target = 13
        // Output: 0
        int[][] mat = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int target = 13;
        int expected = 0;

        int actual = solution.minimizeTheDifference(mat, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1],[2],[3]], target = 100
        // Output: 94
        int[][] mat = new int[][]{{1}, {2}, {3}};
        int target = 100;
        int expected = 94;

        int actual = solution.minimizeTheDifference(mat, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[1,2,9,8,7]], target = 6
        // Output: 1
        int[][] mat = new int[][]{{1, 2, 9, 8, 7}};
        int target = 6;
        int expected = 1;

        int actual = solution.minimizeTheDifference(mat, target);

        assertEquals(expected, actual);
    }
}
