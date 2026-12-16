package leetcode.dp.lc_2320_count_number_of_ways_to_place_houses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2320_CountNumberOfWaysToPlaceHouses}.
 * Problem: Count Number of Ways to Place Houses - https://leetcode.com/problems/count-number-of-ways-to-place-houses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2320_CountNumberOfWaysToPlaceHousesTest {

    private final Solution2320_CountNumberOfWaysToPlaceHouses solution = new Solution2320_CountNumberOfWaysToPlaceHouses();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 4
        int n = 1;
        int expected = 4;

        int actual = solution.countHousePlacements(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 9
        int n = 2;
        int expected = 9;

        int actual = solution.countHousePlacements(n);

        assertEquals(expected, actual);
    }
}
