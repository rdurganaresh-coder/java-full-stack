package leetcode.two_pointers.lc_0904_fruit_into_baskets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0904_FruitIntoBaskets_Approach2}.
 * Problem: Fruit Into Baskets - https://leetcode.com/problems/fruit-into-baskets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0904_FruitIntoBaskets_Approach2Test {

    private final Solution0904_FruitIntoBaskets_Approach2 solution = new Solution0904_FruitIntoBaskets_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  fruits = [1,2,1]
        // Output: 3
        int[] fruits = new int[]{1, 2, 1};
        int expected = 3;

        int actual = solution.totalFruit(fruits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  fruits = [0,1,2,2]
        // Output: 3
        int[] fruits = new int[]{0, 1, 2, 2};
        int expected = 3;

        int actual = solution.totalFruit(fruits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  fruits = [1,2,3,2,2]
        // Output: 4
        int[] fruits = new int[]{1, 2, 3, 2, 2};
        int expected = 4;

        int actual = solution.totalFruit(fruits);

        assertEquals(expected, actual);
    }
}
