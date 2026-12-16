package leetcode.heaps.lc_1962_remove_stones_to_minimize_the_total.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1962_RemoveStonesToMinimizeTheTotal}.
 * Problem: Remove Stones to Minimize the Total - https://leetcode.com/problems/remove-stones-to-minimize-the-total/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1962_RemoveStonesToMinimizeTheTotalTest {

    private final Solution1962_RemoveStonesToMinimizeTheTotal solution = new Solution1962_RemoveStonesToMinimizeTheTotal();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [5,4,9], k = 2
        // Output: 12
        int[] piles = new int[]{5, 4, 9};
        int k = 2;
        int expected = 12;

        int actual = solution.minStoneSum(piles, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [4,3,6,7], k = 3
        // Output: 12
        int[] piles = new int[]{4, 3, 6, 7};
        int k = 3;
        int expected = 12;

        int actual = solution.minStoneSum(piles, k);

        assertEquals(expected, actual);
    }
}
