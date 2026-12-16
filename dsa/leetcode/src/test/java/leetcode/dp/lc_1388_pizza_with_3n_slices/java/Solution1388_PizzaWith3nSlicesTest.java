package leetcode.dp.lc_1388_pizza_with_3n_slices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1388_PizzaWith3nSlices}.
 * Problem: Pizza With 3n Slices - https://leetcode.com/problems/pizza-with-3n-slices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1388_PizzaWith3nSlicesTest {

    private final Solution1388_PizzaWith3nSlices solution = new Solution1388_PizzaWith3nSlices();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  slices = [1,2,3,4,5,6]
        // Output: 10
        int[] slices = new int[]{1, 2, 3, 4, 5, 6};
        int expected = 10;

        int actual = solution.maxSizeSlices(slices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  slices = [8,9,8,6,1,1]
        // Output: 16
        int[] slices = new int[]{8, 9, 8, 6, 1, 1};
        int expected = 16;

        int actual = solution.maxSizeSlices(slices);

        assertEquals(expected, actual);
    }
}
