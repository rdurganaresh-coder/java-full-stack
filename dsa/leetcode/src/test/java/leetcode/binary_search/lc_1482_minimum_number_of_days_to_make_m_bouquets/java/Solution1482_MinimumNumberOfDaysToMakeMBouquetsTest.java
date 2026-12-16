package leetcode.binary_search.lc_1482_minimum_number_of_days_to_make_m_bouquets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1482_MinimumNumberOfDaysToMakeMBouquets}.
 * Problem: Minimum Number of Days to Make m Bouquets - https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1482_MinimumNumberOfDaysToMakeMBouquetsTest {

    private final Solution1482_MinimumNumberOfDaysToMakeMBouquets solution = new Solution1482_MinimumNumberOfDaysToMakeMBouquets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bloomDay = [1,10,3,10,2], m = 3, k = 1
        // Output: 3
        int[] bloomDay = new int[]{1, 10, 3, 10, 2};
        int m = 3;
        int k = 1;
        int expected = 3;

        int actual = solution.minDays(bloomDay, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bloomDay = [1,10,3,10,2], m = 3, k = 2
        // Output: -1
        int[] bloomDay = new int[]{1, 10, 3, 10, 2};
        int m = 3;
        int k = 2;
        int expected = -1;

        int actual = solution.minDays(bloomDay, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  bloomDay = [7,7,7,7,12,7,7], m = 2, k = 3
        // Output: 12
        int[] bloomDay = new int[]{7, 7, 7, 7, 12, 7, 7};
        int m = 2;
        int k = 3;
        int expected = 12;

        int actual = solution.minDays(bloomDay, m, k);

        assertEquals(expected, actual);
    }
}
