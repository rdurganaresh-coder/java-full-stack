package leetcode.math_bits.lc_1386_cinema_seat_allocation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1386_CinemaSeatAllocation_Approach2}.
 * Problem: Cinema Seat Allocation - https://leetcode.com/problems/cinema-seat-allocation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1386_CinemaSeatAllocation_Approach2Test {

    private final Solution1386_CinemaSeatAllocation_Approach2 solution = new Solution1386_CinemaSeatAllocation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, reservedSeats = [[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]
        // Output: 4
        int n = 3;
        int[][] reservedSeats = new int[][]{{1, 2}, {1, 3}, {1, 8}, {2, 6}, {3, 1}, {3, 10}};
        int expected = 4;

        int actual = solution.maxNumberOfFamilies(n, reservedSeats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, reservedSeats = [[2,1],[1,8],[2,6]]
        // Output: 2
        int n = 2;
        int[][] reservedSeats = new int[][]{{2, 1}, {1, 8}, {2, 6}};
        int expected = 2;

        int actual = solution.maxNumberOfFamilies(n, reservedSeats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, reservedSeats = [[4,3],[1,4],[4,6],[1,7]]
        // Output: 4
        int n = 4;
        int[][] reservedSeats = new int[][]{{4, 3}, {1, 4}, {4, 6}, {1, 7}};
        int expected = 4;

        int actual = solution.maxNumberOfFamilies(n, reservedSeats);

        assertEquals(expected, actual);
    }
}
