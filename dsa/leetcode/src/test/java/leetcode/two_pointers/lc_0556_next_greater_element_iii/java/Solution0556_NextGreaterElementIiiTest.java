package leetcode.two_pointers.lc_0556_next_greater_element_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0556_NextGreaterElementIii}.
 * Problem: Next Greater Element III - https://leetcode.com/problems/next-greater-element-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0556_NextGreaterElementIiiTest {

    private final Solution0556_NextGreaterElementIii solution = new Solution0556_NextGreaterElementIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12
        // Output: 21
        int n = 12;
        int expected = 21;

        int actual = solution.nextGreaterElement(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 21
        // Output: -1
        int n = 21;
        int expected = -1;

        int actual = solution.nextGreaterElement(n);

        assertEquals(expected, actual);
    }
}
