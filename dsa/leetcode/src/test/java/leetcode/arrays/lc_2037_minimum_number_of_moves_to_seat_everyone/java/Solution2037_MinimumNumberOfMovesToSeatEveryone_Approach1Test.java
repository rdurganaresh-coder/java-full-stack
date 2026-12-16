package leetcode.arrays.lc_2037_minimum_number_of_moves_to_seat_everyone.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1}.
 * Problem: Minimum Number of Moves to Seat Everyone - https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1Test {

    private final Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1 solution = new Solution2037_MinimumNumberOfMovesToSeatEveryone_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  seats = [3,1,5], students = [2,7,4]
        // Output: 4
        int[] seats = new int[]{3, 1, 5};
        int[] students = new int[]{2, 7, 4};
        int expected = 4;

        int actual = solution.minMovesToSeat(seats, students);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  seats = [4,1,5,9], students = [1,3,2,6]
        // Output: 7
        int[] seats = new int[]{4, 1, 5, 9};
        int[] students = new int[]{1, 3, 2, 6};
        int expected = 7;

        int actual = solution.minMovesToSeat(seats, students);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  seats = [2,2,6,6], students = [1,3,2,6]
        // Output: 4
        int[] seats = new int[]{2, 2, 6, 6};
        int[] students = new int[]{1, 3, 2, 6};
        int expected = 4;

        int actual = solution.minMovesToSeat(seats, students);

        assertEquals(expected, actual);
    }
}
