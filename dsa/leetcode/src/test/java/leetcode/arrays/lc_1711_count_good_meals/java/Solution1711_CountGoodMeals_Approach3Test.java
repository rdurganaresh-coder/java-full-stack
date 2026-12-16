package leetcode.arrays.lc_1711_count_good_meals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1711_CountGoodMeals_Approach3}.
 * Problem: Count Good Meals - https://leetcode.com/problems/count-good-meals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1711_CountGoodMeals_Approach3Test {

    private final Solution1711_CountGoodMeals_Approach3 solution = new Solution1711_CountGoodMeals_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  deliciousness = [1,3,5,7,9]
        // Output: 4
        int[] deliciousness = new int[]{1, 3, 5, 7, 9};
        int expected = 4;

        int actual = solution.countPairs(deliciousness);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  deliciousness = [1,1,1,3,3,3,7]
        // Output: 15
        int[] deliciousness = new int[]{1, 1, 1, 3, 3, 3, 7};
        int expected = 15;

        int actual = solution.countPairs(deliciousness);

        assertEquals(expected, actual);
    }
}
