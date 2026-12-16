package leetcode.dp.lc_1320_minimum_distance_to_type_a_word_using_two_fingers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2}.
 * Problem: Minimum Distance to Type a Word Using Two Fingers - https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2Test {

    private final Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2 solution = new Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "CAKE"
        // Output: 3
        String word = "CAKE";
        int expected = 3;

        int actual = solution.minimumDistance(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "HAPPY"
        // Output: 6
        String word = "HAPPY";
        int expected = 6;

        int actual = solution.minimumDistance(word);

        assertEquals(expected, actual);
    }
}
