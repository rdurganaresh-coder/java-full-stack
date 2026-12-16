package leetcode.dp.lc_0650_2_keys_keyboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0650_Problem2KeysKeyboard_Approach2}.
 * Problem: 2 Keys Keyboard - https://leetcode.com/problems/2-keys-keyboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0650_Problem2KeysKeyboard_Approach2Test {

    private final Solution0650_Problem2KeysKeyboard_Approach2 solution = new Solution0650_Problem2KeysKeyboard_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.minSteps(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 0
        int n = 1;
        int expected = 0;

        int actual = solution.minSteps(n);

        assertEquals(expected, actual);
    }
}
