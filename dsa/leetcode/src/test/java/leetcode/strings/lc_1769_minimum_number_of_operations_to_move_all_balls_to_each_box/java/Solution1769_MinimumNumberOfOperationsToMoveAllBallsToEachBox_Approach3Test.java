package leetcode.strings.lc_1769_minimum_number_of_operations_to_move_all_balls_to_each_box.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3}.
 * Problem: Minimum Number of Operations to Move All Balls to Each Box - https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3Test {

    private final Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3 solution = new Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  boxes = "110"
        // Output: [1,1,3]
        String boxes = "110";
        int[] expected = new int[]{1, 1, 3};

        int[] actual = solution.minOperations(boxes);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  boxes = "001011"
        // Output: [11,8,5,4,3,4]
        String boxes = "001011";
        int[] expected = new int[]{11, 8, 5, 4, 3, 4};

        int[] actual = solution.minOperations(boxes);

        assertArrayEquals(expected, actual);
    }
}
