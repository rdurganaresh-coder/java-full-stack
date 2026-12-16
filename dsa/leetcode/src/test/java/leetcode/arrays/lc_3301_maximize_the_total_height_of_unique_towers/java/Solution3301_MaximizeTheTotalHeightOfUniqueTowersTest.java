package leetcode.arrays.lc_3301_maximize_the_total_height_of_unique_towers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3301_MaximizeTheTotalHeightOfUniqueTowers}.
 * Problem: Maximize the Total Height of Unique Towers - https://leetcode.com/problems/maximize-the-total-height-of-unique-towers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3301_MaximizeTheTotalHeightOfUniqueTowersTest {

    private final Solution3301_MaximizeTheTotalHeightOfUniqueTowers solution = new Solution3301_MaximizeTheTotalHeightOfUniqueTowers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  maximumHeight = [2,3,4,3]
        // Output: 10
        int[] maximumHeight = new int[]{2, 3, 4, 3};
        long expected = 10L;

        long actual = solution.maximumTotalSum(maximumHeight);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  maximumHeight = [15,10]
        // Output: 25
        int[] maximumHeight = new int[]{15, 10};
        long expected = 25L;

        long actual = solution.maximumTotalSum(maximumHeight);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  maximumHeight = [2,2,1]
        // Output: -1
        int[] maximumHeight = new int[]{2, 2, 1};
        long expected = -1L;

        long actual = solution.maximumTotalSum(maximumHeight);

        assertEquals(expected, actual);
    }
}
