package leetcode.arrays.lc_3015_count_the_number_of_houses_at_a_certain_distance_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1}.
 * Problem: Count the Number of Houses at a Certain Distance I - https://leetcode.com/problems/count-the-number-of-houses-at-a-certain-distance-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1Test {

    private final Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1 solution = new Solution3015_CountTheNumberOfHousesAtACertainDistanceI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, x = 1, y = 3
        // Output: [6,0,0]
        int n = 3;
        int x = 1;
        int y = 3;
        int[] expected = new int[]{6, 0, 0};

        int[] actual = solution.countOfPairs(n, x, y);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, x = 2, y = 4
        // Output: [10,8,2,0,0]
        int n = 5;
        int x = 2;
        int y = 4;
        int[] expected = new int[]{10, 8, 2, 0, 0};

        int[] actual = solution.countOfPairs(n, x, y);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, x = 1, y = 1
        // Output: [6,4,2,0]
        int n = 4;
        int x = 1;
        int y = 1;
        int[] expected = new int[]{6, 4, 2, 0};

        int[] actual = solution.countOfPairs(n, x, y);

        assertArrayEquals(expected, actual);
    }
}
