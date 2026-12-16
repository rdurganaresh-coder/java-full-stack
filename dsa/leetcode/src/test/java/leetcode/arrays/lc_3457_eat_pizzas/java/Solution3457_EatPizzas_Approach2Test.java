package leetcode.arrays.lc_3457_eat_pizzas.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3457_EatPizzas_Approach2}.
 * Problem: Eat Pizzas! - https://leetcode.com/problems/eat-pizzas/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3457_EatPizzas_Approach2Test {

    private final Solution3457_EatPizzas_Approach2 solution = new Solution3457_EatPizzas_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pizzas = [1,2,3,4,5,6,7,8]
        // Output: 14
        int[] pizzas = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        long expected = 14L;

        long actual = solution.maxWeight(pizzas);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pizzas = [2,1,1,1,1,1,1,1]
        // Output: 3
        int[] pizzas = new int[]{2, 1, 1, 1, 1, 1, 1, 1};
        long expected = 3L;

        long actual = solution.maxWeight(pizzas);

        assertEquals(expected, actual);
    }
}
