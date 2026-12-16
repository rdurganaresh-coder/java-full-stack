package leetcode.math_bits.lc_3426_manhattan_distances_of_all_arrangements_of_pieces.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3426_ManhattanDistancesOfAllArrangementsOfPieces}.
 * Problem: Manhattan Distances of All Arrangements of Pieces - https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3426_ManhattanDistancesOfAllArrangementsOfPiecesTest {

    private final Solution3426_ManhattanDistancesOfAllArrangementsOfPieces solution = new Solution3426_ManhattanDistancesOfAllArrangementsOfPieces();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 2, n = 2, k = 2
        // Output: 8
        int m = 2;
        int n = 2;
        int k = 2;
        int expected = 8;

        int actual = solution.distanceSum(m, n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 1, n = 4, k = 3
        // Output: 20
        int m = 1;
        int n = 4;
        int k = 3;
        int expected = 20;

        int actual = solution.distanceSum(m, n, k);

        assertEquals(expected, actual);
    }
}
