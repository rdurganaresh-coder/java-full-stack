package leetcode.math_bits.lc_1399_count_largest_group.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1399_CountLargestGroup_Approach2}.
 * Problem: Count Largest Group - https://leetcode.com/problems/count-largest-group/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1399_CountLargestGroup_Approach2Test {

    private final Solution1399_CountLargestGroup_Approach2 solution = new Solution1399_CountLargestGroup_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 13
        // Output: 4
        int n = 13;
        int expected = 4;

        int actual = solution.countLargestGroup(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 2
        int n = 2;
        int expected = 2;

        int actual = solution.countLargestGroup(n);

        assertEquals(expected, actual);
    }
}
