package leetcode.math_bits.lc_1860_incremental_memory_leak.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1860_IncrementalMemoryLeak}.
 * Problem: Incremental Memory Leak - https://leetcode.com/problems/incremental-memory-leak/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1860_IncrementalMemoryLeakTest {

    private final Solution1860_IncrementalMemoryLeak solution = new Solution1860_IncrementalMemoryLeak();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  memory1 = 2, memory2 = 2
        // Output: [3,1,0]
        int m1 = 2;
        int m2 = 2;
        int[] expected = new int[]{3, 1, 0};

        int[] actual = solution.memLeak(m1, m2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  memory1 = 8, memory2 = 11
        // Output: [6,0,4]
        int m1 = 8;
        int m2 = 11;
        int[] expected = new int[]{6, 0, 4};

        int[] actual = solution.memLeak(m1, m2);

        assertArrayEquals(expected, actual);
    }
}
