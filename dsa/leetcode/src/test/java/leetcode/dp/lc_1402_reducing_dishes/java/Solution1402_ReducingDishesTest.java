package leetcode.dp.lc_1402_reducing_dishes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1402_ReducingDishes}.
 * Problem: Reducing Dishes - https://leetcode.com/problems/reducing-dishes/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1402_ReducingDishesTest {

    private final Solution1402_ReducingDishes solution = new Solution1402_ReducingDishes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  satisfaction = [-1,-8,0,5,-9]
        // Output: 14
        int[] satisfaction = new int[]{-1, -8, 0, 5, -9};
        int expected = 14;

        int actual = solution.maxSatisfaction(satisfaction);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  satisfaction = [4,3,2]
        // Output: 20
        int[] satisfaction = new int[]{4, 3, 2};
        int expected = 20;

        int actual = solution.maxSatisfaction(satisfaction);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  satisfaction = [-1,-4,-5]
        // Output: 0
        int[] satisfaction = new int[]{-1, -4, -5};
        int expected = 0;

        int actual = solution.maxSatisfaction(satisfaction);

        assertEquals(expected, actual);
    }
}
