package leetcode.two_pointers.lc_2516_take_k_of_each_character_from_left_and_right.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3}.
 * Problem: Take K of Each Character From Left and Right - https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3Test {

    private final Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3 solution = new Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabaaaacaabc", k = 2
        // Output: 8
        String s = "aabaaaacaabc";
        int k = 2;
        int expected = 8;

        int actual = solution.takeCharacters(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a", k = 1
        // Output: -1
        String s = "a";
        int k = 1;
        int expected = -1;

        int actual = solution.takeCharacters(s, k);

        assertEquals(expected, actual);
    }
}
