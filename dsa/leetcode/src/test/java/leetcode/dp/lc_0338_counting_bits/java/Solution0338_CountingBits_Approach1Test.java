package leetcode.dp.lc_0338_counting_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0338_CountingBits_Approach1}.
 * Problem: Counting Bits - https://leetcode.com/problems/counting-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0338_CountingBits_Approach1Test {

    private final Solution0338_CountingBits_Approach1 solution = new Solution0338_CountingBits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: [0,1,1]
        int n = 2;
        int[] expected = new int[]{0, 1, 1};

        int[] actual = solution.countBits(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: [0,1,1,2,1,2]
        int n = 5;
        int[] expected = new int[]{0, 1, 1, 2, 1, 2};

        int[] actual = solution.countBits(n);

        assertArrayEquals(expected, actual);
    }
}
