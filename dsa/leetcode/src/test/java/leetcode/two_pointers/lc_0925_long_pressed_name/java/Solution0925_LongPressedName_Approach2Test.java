package leetcode.two_pointers.lc_0925_long_pressed_name.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0925_LongPressedName_Approach2}.
 * Problem: Long Pressed Name - https://leetcode.com/problems/long-pressed-name/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0925_LongPressedName_Approach2Test {

    private final Solution0925_LongPressedName_Approach2 solution = new Solution0925_LongPressedName_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  name = "alex", typed = "aaleex"
        // Output: true
        String name = "alex";
        String typed = "aaleex";
        boolean expected = true;

        boolean actual = solution.isLongPressedName(name, typed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  name = "saeed", typed = "ssaaedd"
        // Output: false
        String name = "saeed";
        String typed = "ssaaedd";
        boolean expected = false;

        boolean actual = solution.isLongPressedName(name, typed);

        assertEquals(expected, actual);
    }
}
