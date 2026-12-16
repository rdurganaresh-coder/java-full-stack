package leetcode.math_bits.lc_0781_rabbits_in_forest.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0781_RabbitsInForest_Approach3}.
 * Problem: Rabbits in Forest - https://leetcode.com/problems/rabbits-in-forest/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0781_RabbitsInForest_Approach3Test {

    private final Solution0781_RabbitsInForest_Approach3 solution = new Solution0781_RabbitsInForest_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  answers = [1,1,2]
        // Output: 5
        int[] answers = new int[]{1, 1, 2};
        int expected = 5;

        int actual = solution.numRabbits(answers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  answers = [10,10,10]
        // Output: 11
        int[] answers = new int[]{10, 10, 10};
        int expected = 11;

        int actual = solution.numRabbits(answers);

        assertEquals(expected, actual);
    }
}
