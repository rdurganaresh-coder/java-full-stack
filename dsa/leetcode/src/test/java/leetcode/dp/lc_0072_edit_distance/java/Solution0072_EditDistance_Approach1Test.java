package leetcode.dp.lc_0072_edit_distance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0072_EditDistance_Approach1}.
 * Problem: Edit Distance - https://leetcode.com/problems/edit-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0072_EditDistance_Approach1Test {

    private final Solution0072_EditDistance_Approach1 solution = new Solution0072_EditDistance_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "horse", word2 = "ros"
        // Output: 3
        String word1 = "horse";
        String word2 = "ros";
        int expected = 3;

        int actual = solution.minDistance(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "intention", word2 = "execution"
        // Output: 5
        String word1 = "intention";
        String word2 = "execution";
        int expected = 5;

        int actual = solution.minDistance(word1, word2);

        assertEquals(expected, actual);
    }
}
