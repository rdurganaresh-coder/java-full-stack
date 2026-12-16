package leetcode.dp.lc_1444_number_of_ways_of_cutting_a_pizza.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1444_NumberOfWaysOfCuttingAPizza}.
 * Problem: Number of Ways of Cutting a Pizza - https://leetcode.com/problems/number-of-ways-of-cutting-a-pizza/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1444_NumberOfWaysOfCuttingAPizzaTest {

    private final Solution1444_NumberOfWaysOfCuttingAPizza solution = new Solution1444_NumberOfWaysOfCuttingAPizza();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pizza = ["A..","AAA","..."], k = 3
        // Output: 3
        String[] pizza = new String[]{"A..", "AAA", "..."};
        int k = 3;
        int expected = 3;

        int actual = solution.ways(pizza, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pizza = ["A..","AA.","..."], k = 3
        // Output: 1
        String[] pizza = new String[]{"A..", "AA.", "..."};
        int k = 3;
        int expected = 1;

        int actual = solution.ways(pizza, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  pizza = ["A..","A..","..."], k = 1
        // Output: 1
        String[] pizza = new String[]{"A..", "A..", "..."};
        int k = 1;
        int expected = 1;

        int actual = solution.ways(pizza, k);

        assertEquals(expected, actual);
    }
}
